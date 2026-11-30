package com.LexMeta.sistema;

import org.springframework.beans.factory.annotation.Autowired;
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

    @GetMapping("/relatorios/novo")
    public String mostrarFormulario(@RequestParam Long processoId, Model model){
        Processo processo = processoRepository.findById(processoId).orElse(null);
        if(processo == null){
            return "redirect:/processos";
        }

        List<Relatorio> relatorios = relatorioRepository.findByProcessoIdOrderByDataGeracaoDesc(processoId);
        Relatorio relatorio = relatorios.isEmpty() ? new Relatorio() : relatorios.get(0);
        model.addAttribute("processo", processo);
        model.addAttribute("relatorio", new Relatorio());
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

        if ("pdf".equals(acao)) {
            return "redirect:/relatorios/pdf/" + relatorioSalvo.getId();
        }

        return "redirect:/relatorios/novo?processoId=" + processoId + "&sucesso=true";
    }
}
