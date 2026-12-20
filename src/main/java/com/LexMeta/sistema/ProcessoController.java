package com.LexMeta.sistema;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.RequestParam;
import java.io.File;
import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class ProcessoController {

    @Autowired
    private ProcessoRepository processoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private DocumentoRepository documentoRepository;

    @Autowired
    private PdfService pdfService;

    @Autowired
    private ContratoRepository contratoRepository;

    @Autowired
    private ProcuracaoRepository procuracaoRepository;

    @GetMapping("/novo-processo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("processo", new Processo());
        model.addAttribute("contratos", contratoRepository.findContratosDisponiveis());
        model.addAttribute("procuracoes", procuracaoRepository.findProcuracoesDisponiveis());
        return "novo-processo";
    }

    @PostMapping("/novo-processo")
    public String salvarProcesso(Processo processo, @RequestParam(value = "arquivos", required = false)MultipartFile[] arquivos){
        try{
            processo.setDataDistribuicao(java.time.LocalDate.now());
            processo.setDataCadastro(java.time.LocalDate.now());
            processo.setDataAtualizacao(java.time.LocalDateTime.now());

            Processo processoSalvo = processoRepository.save(processo);

            if(arquivos != null && arquivos.length > 0){
                String pastaUpload = "uploads/";
                File pasta = new File(pastaUpload);
                if(!pasta.exists()) pasta.mkdirs();

                for(MultipartFile arquivo : arquivos){
                    if(!arquivo.isEmpty()){
                        String nomeOriginal = arquivo.getOriginalFilename();
                        String nomeUnico = System.currentTimeMillis() + "_" + nomeOriginal;
                        String caminhoCompleto = pastaUpload + nomeUnico;

                        arquivo.transferTo(new File(caminhoCompleto));

                        Documento doc = new Documento();
                        doc.setNomeArquivo(nomeOriginal);
                        doc.setCaminhoArquivo(caminhoCompleto);
                        doc.setTipo(detectarTipoDocumento(nomeOriginal));
                        doc.setTamanho(formatarTamanho(arquivo.getSize()));
                        doc.setDataEnvio(java.time.LocalDateTime.now().toString());
                        doc.setProcesso(processoSalvo);
                        documentoRepository.save(doc);
                    }
                }
            }
            return "redirect:/dashboardTelaInicial";
        }catch(Exception e){
            e.printStackTrace();
            return "redirect:/novo-processo?erro=true";
        }
    }

    private String detectarTipoDocumento(String nome){
        String n = nome.toLowerCase();
        if(n.contains("peti")) return "Petição";
        if(n.contains("comprovante")) return "Comprovante";
        if(n.contains("procura")) return "Procuração";
        if(n.contains("contrato")) return "Contrato";
        if(n.contains("termo")) return "Termo";
        return "Outro";
    }

    private String formatarTamanho(Long bytes){
        if (bytes < 1024) return bytes + " B";
        if (bytes < 1024 * 1024) return (bytes / 1024) + " KB";
        return (bytes / (1024 * 1024)) + " MB";
    }

    @GetMapping("/processos")
    public String listarProcessos(@RequestParam(value = "pagina", defaultValue = "1") int pagina, @RequestParam(value = "itensPorPagina", defaultValue = "7") int itensPorPagina, @RequestParam(value = "status", required = false) String status, @RequestParam(value = "responsavel", required = false) String responsavel, @RequestParam(value = "busca", required = false) String busca, @RequestParam(value = "assunto", required = false) String assunto, @RequestParam(value = "data", required = false) String dataFiltro, Model model){
        Page<Processo> paginaProcessos;
        PageRequest pageRequest = PageRequest.of(pagina - 1, itensPorPagina, Sort.by("dataAudiencia").descending());

        LocalDate dataInicio = null;
        LocalDate dataFim = null;

        if (dataFiltro != null && !dataFiltro.isEmpty()) {
            LocalDate hoje = LocalDate.now();
            switch (dataFiltro) {
                case "hoje":
                    dataInicio = hoje;
                    dataFim = hoje;
                    break;
                case "7dias":
                    dataInicio = hoje.minusDays(7);
                    dataFim = hoje;
                    break;
                case "30dias":
                    dataInicio = hoje.minusDays(30);
                    dataFim = hoje;
                    break;
                case "mes":
                    dataInicio = hoje.withDayOfMonth(1);
                    dataFim = hoje;
                    break;
                case "ano":
                    dataInicio = hoje.withDayOfYear(1);
                    dataFim = hoje;
                    break;
            }
        }

        if (busca != null && !busca.isEmpty()) {
            paginaProcessos = processoRepository.findByNumeroProcessoContainingIgnoreCaseOrClienteContainingIgnoreCase(
                    busca, busca, pageRequest
            );
        }

        else if (assunto != null && !assunto.isEmpty() && status != null && !status.isEmpty() && responsavel != null && !responsavel.isEmpty()) {
            paginaProcessos = processoRepository.findByAssuntoPrincipalAndStatusAndResponsavel(assunto, status, responsavel, pageRequest);
        }
        else if (assunto != null && !assunto.isEmpty() && status != null && !status.isEmpty()) {
            paginaProcessos = processoRepository.findByAssuntoPrincipalAndStatus(assunto, status, pageRequest);
        }
        else if (assunto != null && !assunto.isEmpty() && responsavel != null && !responsavel.isEmpty()) {
            paginaProcessos = processoRepository.findByAssuntoPrincipalAndResponsavel(assunto, responsavel, pageRequest);
        }
        else if (assunto != null && !assunto.isEmpty()) {
            paginaProcessos = processoRepository.findByAssuntoPrincipal(assunto, pageRequest);
        }
        else if (status != null && !status.isEmpty() && responsavel != null && !responsavel.isEmpty()) {
            paginaProcessos = processoRepository.findByStatusAndResponsavel(status, responsavel, pageRequest);
        }
        else if (status != null && !status.isEmpty()) {
            paginaProcessos = processoRepository.findByStatus(status, pageRequest);
        }
        else if (responsavel != null && !responsavel.isEmpty()) {
            paginaProcessos = processoRepository.findByResponsavel(responsavel, pageRequest);
        }
        else if (dataInicio != null && dataFim != null) {
            paginaProcessos = processoRepository.findByDataCadastroBetween(dataInicio, dataFim, pageRequest);
        }
        else {
            paginaProcessos = processoRepository.findAll(pageRequest);
        }

        long totalProcessos = processoRepository.count();
        long emAndamento = processoRepository.countByStatus("Em Andamento");
        long pendentes = processoRepository.countByStatus("Pendente");
        long concluidos = processoRepository.countByStatus("Concluído");

        List<Usuario> responsaveis = usuarioRepository.findAll();

        model.addAttribute("processos", paginaProcessos.getContent());
        model.addAttribute("paginaAtual", pagina);
        model.addAttribute("totalPaginas", paginaProcessos.getTotalPages());
        model.addAttribute("totalProcessos", paginaProcessos.getTotalElements());
        model.addAttribute("emAndamento", emAndamento);
        model.addAttribute("pendentes", pendentes);
        model.addAttribute("concluidos", concluidos);
        model.addAttribute("itensPorPagina", itensPorPagina);
        model.addAttribute("statusFiltro", status);
        model.addAttribute("responsavelFiltro", responsavel);
        model.addAttribute("buscaFiltro", busca);
        model.addAttribute("assuntoFiltro", assunto);
        model.addAttribute("responsaveis", responsaveis);

        return "processos";
    }

    @GetMapping("/processos/{id}")
    public String visualizarProcesso(@PathVariable Long id, Model model) {
        Processo processo = processoRepository.findById(id).orElse(null);
        if (processo == null) {
            return "redirect:/processos";
        }
        model.addAttribute("processo", processo);
        return "visualizar-processo";
    }

    @GetMapping("/processos/excluir/{id}")
    public String excluirProcesso(@PathVariable Long id){
        processoRepository.deleteById(id);
        return "redirect:/processos";
    }

    @GetMapping("/processos/editar/{id}")
    public String mostrarFormularioEdicao(@PathVariable Long id, Model model) {
        Processo processo = processoRepository.findById(id).orElse(null);
        if (processo == null) {
            return "redirect:/processos";
        }
        model.addAttribute("processo", processo);
        return "editar-processo";
    }

    @PostMapping("/processos/editar/{id}")
    public String salvarEdicao(@PathVariable Long id, Processo processoAtualizado) {
        Processo processo = processoRepository.findById(id).orElse(null);
        if (processo == null) {
            return "redirect:/processos";
        }

        processo.setNumeroProcesso(processoAtualizado.getNumeroProcesso());
        processo.setNumeroProcessoLivre(processoAtualizado.getNumeroProcessoLivre());
        processo.setAssuntoPrincipal(processoAtualizado.getAssuntoPrincipal());
        processo.setStatus(processoAtualizado.getStatus());
        processo.setPrioridade(processoAtualizado.getPrioridade());
        processo.setResponsavel(processoAtualizado.getResponsavel());
        processo.setDataDistribuicao(processoAtualizado.getDataDistribuicao());
        processo.setValorRecebido(processoAtualizado.getValorRecebido());
        processo.setDescricao(processoAtualizado.getDescricao());
        processo.setDataAudiencia(processoAtualizado.getDataAudiencia());
        processo.setDataAtualizacao(java.time.LocalDateTime.now());

        processoRepository.save(processo);
        return "redirect:/processos";
    }

    @PostMapping("/novo-processo/importar-pdf")
    @ResponseBody
    public Processo importarPdf(@RequestParam("arquivo") MultipartFile arquivo){
        try{
            File tempFile = File.createTempFile("import_", ".pdf");
            arquivo.transferTo(tempFile);
            Processo processo = pdfService.extrairDadosDoPdf(tempFile);
            tempFile.delete();
            return processo;
        }catch(Exception e){
            e.printStackTrace();
            return new Processo();
        }
    }
}
