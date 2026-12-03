package com.LexMeta.sistema;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import org.xhtmlrenderer.pdf.ITextRenderer;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Base64;
import java.util.Locale;
import java.time.format.DateTimeFormatter;

@Service
public class PdfRelatorioService {
    private final TemplateEngine templateEngine;
    private final ConfiguracaoRepository configuracaoRepository;

    public PdfRelatorioService(TemplateEngine templateEngine, ConfiguracaoRepository configuracaoRepository) {
        this.templateEngine = templateEngine;
        this.configuracaoRepository = configuracaoRepository;
    }

    public byte[] gerarPdf(Relatorio relatorio){
        try{
            Context context = new Context(new Locale("pt", "BR"));
            context.setVariable("relatorio", relatorio);
            context.setVariable("processo", relatorio.getProcesso());

            String dataFormatada = relatorio.getDataGeracao() != null ? relatorio.getDataGeracao().format(DateTimeFormatter.ofPattern("dd/MM/yyyy 'às' HH:mm")) : "";
            context.setVariable("dataGeracao", dataFormatada);

            Configuracao config = configuracaoRepository.findAll().stream().findFirst().orElse(new Configuracao());
            String logoBase64 = "";

            if (config.getCaminhoLogo() != null && !config.getCaminhoLogo().isEmpty()) {
                try {
                    File arquivoLogo = new File(System.getProperty("user.dir"), config.getCaminhoLogo());
                    if (arquivoLogo.exists()) {
                        byte[] bytes = Files.readAllBytes(arquivoLogo.toPath());
                        String extensao = config.getCaminhoLogo().substring(config.getCaminhoLogo().lastIndexOf(".") + 1).toLowerCase();
                        String mime = extensao.equals("png") ? "image/png" : "image/jpeg";
                        logoBase64 = "data:" + mime + ";base64," + Base64.getEncoder().encodeToString(bytes);
                    }
                } catch (IOException e) {
                    System.out.println("Erro ao ler a imagem da logo: " + e.getMessage());
                }
            }
            context.setVariable("logoBase64", logoBase64);

            String html = templateEngine.process("pdf/relatorio-template", context);

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ITextRenderer renderer = new ITextRenderer();
            renderer.setDocumentFromString(html);
            renderer.layout();
            renderer.createPDF(baos);
            return baos.toByteArray();
        }catch (Exception e) {
            throw new IllegalStateException("Erro ao gerar o PDF do relatório", e);
        }
    }
}
