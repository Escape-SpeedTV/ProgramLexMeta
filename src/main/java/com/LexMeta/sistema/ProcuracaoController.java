package com.LexMeta.sistema;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

@Controller
public class ProcuracaoController {

    @Autowired
    private ProcuracaoRepository procuracaoRepository;

    @Autowired
    private ContratoRepository contratoRepository;

    @Autowired
    private PdfProcuracaoService pdfProcuracaoService;

    @GetMapping("/procuracao/nova")
    public String novaProcuracao(@RequestParam(required = false) Long contratoId, Model model) {
        Procuracao procuracao = new Procuracao();

        if (contratoId != null) {
            Contrato contrato = contratoRepository.findById(contratoId).orElse(null);
            if (contrato != null) {
                procuracao.setOutorganteNome(contrato.getNome());
                procuracao.setOutorganteNacionalidade(contrato.getNacionalidade());
                procuracao.setOutorganteProfissao(contrato.getProfissao());
                procuracao.setOutorganteEstadoCivil(contrato.getEstadoCivil());
                procuracao.setOutorganteCpf(contrato.getCpf());
                procuracao.setOutorganteRg(contrato.getRg());
                procuracao.setOutorganteOrgaoEmissor(contrato.getOrgaoEmissor());
            }
        }

        model.addAttribute("procuracao", procuracao);
        model.addAttribute("contratoId", contratoId);
        return "procuracao";
    }

    @PostMapping("/procuracao/salvar")
    public String salvarProcuracao(Procuracao procuracao, @RequestParam(value = "contratoId", required = false) Long contratoId) {
        procuracao.setDataProcuracao(LocalDate.now());
        procuracao.setDataHoraGeracao(LocalDateTime.now());

        Procuracao salva = procuracaoRepository.save(procuracao);
        return "redirect:/procuracao/pdf/" + salva.getId();
    }

    @GetMapping("/procuracao/pdf/{id}")
    public ResponseEntity<byte[]> baixarPdf(@PathVariable Long id) {
        Optional<Procuracao> opt = procuracaoRepository.findById(id);
        if (opt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Procuracao p = opt.get();
        byte[] pdf = pdfProcuracaoService.gerarPdf(p);

        String nomeArquivo = "procuracao_" + p.getOutorganteNome().replaceAll("[^a-zA-Z0-9]", "_") + ".pdf";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("inline", nomeArquivo);

        return new ResponseEntity<>(pdf, headers, HttpStatus.OK);
    }

    @GetMapping("/procuracoes")
    public String listarProcuracoes(Model model) {
        model.addAttribute("procuracoes", procuracaoRepository.findAll());
        return "lista-procuracoes";
    }

    @GetMapping("/procuracao/editar/{id}")
    public String editarProcuracao(@PathVariable Long id, Model model) {
        Optional<Procuracao> opt = procuracaoRepository.findById(id);
        if (opt.isEmpty()) {
            return "redirect:/procuracoes";
        }
        model.addAttribute("procuracao", opt.get());
        model.addAttribute("contratoId", null);
        return "procuracao";
    }

    @GetMapping("/procuracao/excluir/{id}")
    public String excluirProcuracao(@PathVariable Long id) {
        procuracaoRepository.deleteById(id);
        return "redirect:/procuracoes?sucesso=true";
    }

}