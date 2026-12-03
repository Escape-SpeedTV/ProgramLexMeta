package com.LexMeta.sistema;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Controller
public class RelatorioController {

    @Autowired
    private RelatorioRepository relatorioRepository;

    @Autowired
    private ProcessoRepository processoRepository;

    @Autowired
    private PdfRelatorioService pdfRelatorioService;

    @GetMapping("/relatorios/novo")
    public String mostrarFormulario(@RequestParam Long processoId, Model model){
        Processo processo = processoRepository.findById(processoId).orElse(null);
        if(processo == null){
            return "redirect:/processos";
        }

        List<Relatorio> relatorios = relatorioRepository.findByProcessoIdOrderByDataGeracaoDesc(processoId);
        System.out.println("--- DEBUG RELATORIO ---");
        System.out.println("ID do Processo recebido: " + processoId);
        System.out.println("Quantidade de relatórios achados no banco: " + relatorios.size());


        Relatorio relatorio = relatorios.isEmpty() ? new Relatorio() : relatorios.get(0);
        System.out.println("ID do Relatório que vai pro HTML: " + relatorio.getId());
        System.out.println("Resumo que vai pro HTML: " + relatorio.getResumoAtualizado());
        System.out.println("-----------------------");
        model.addAttribute("processo", processo);
        model.addAttribute("relatorio", relatorio);
        return "gerar-relatorio";
    }

    @PostMapping("/relatorios/salvar")
    public String salvarRelatorio(@RequestParam Long processoId, Relatorio relatorioForm, @RequestParam(value = "acao", defaultValue = "salvar") String acao) {
        Processo processo = processoRepository.findById(processoId).orElse(null);
        if (processo == null) {
            return "redirect:/processos";
        }
        Relatorio relatorioParaSalvar;

        if (relatorioForm.getId() != null) {
            relatorioParaSalvar = relatorioRepository.findById(relatorioForm.getId()).orElse(new Relatorio());
        } else {
            relatorioParaSalvar = new Relatorio();
        }

        relatorioParaSalvar.setProcesso(processo);
        relatorioParaSalvar.setResumoAtualizado(relatorioForm.getResumoAtualizado());
        relatorioParaSalvar.setProvidenciasRealizadas(relatorioForm.getProvidenciasRealizadas());
        relatorioParaSalvar.setAnaliseJuridica(relatorioForm.getAnaliseJuridica());
        relatorioParaSalvar.setProximosPassos(relatorioForm.getProximosPassos());
        relatorioParaSalvar.setConsideracoesFinais(relatorioForm.getConsideracoesFinais());
        relatorioParaSalvar.setDataGeracao(LocalDateTime.now());
        Relatorio relatorioSalvo = relatorioRepository.save(relatorioParaSalvar);

        processo.setDataAtualizacao(LocalDateTime.now());
        processoRepository.save(processo);

        if ("pdf".equals(acao)) {
            return "redirect:/relatorios/pdf/" + relatorioSalvo.getId();
        }

        return "redirect:/relatorios/novo?processoId=" + processoId + "&sucesso=true";
    }

    @GetMapping("/relatorios/pdf/{id}")
    public ResponseEntity<byte[]> baixarPdfRelatorio(@PathVariable Long id) {
        Relatorio relatorio = relatorioRepository.findById(id).orElse(null);
        if (relatorio == null) {
            return ResponseEntity.notFound().build();
        }

        byte[] pdf = pdfRelatorioService.gerarPdf(relatorio);
        String nomeArquivo = "relatorio_" + relatorio.getProcesso().getNumeroProcesso().replaceAll("[^a-zA-Z0-9]", "_") + ".pdf";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("inline", nomeArquivo);

        return new ResponseEntity<>(pdf, headers, HttpStatus.OK);
    }
}
