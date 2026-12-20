package com.LexMeta.sistema;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.web.util.HtmlUtils;
import org.xhtmlrenderer.pdf.ITextRenderer;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Optional;

@Service
public class PdfProcuracaoService {

    @Autowired
    private ModeloProcuracaoRepository modeloProcuracaoRepository;

    public byte[] gerarPdf(Procuracao p) {
        try {
            String html;
            Optional<ModeloProcuracao> modeloOpt = modeloProcuracaoRepository.findAll().stream().findFirst();
            if (modeloOpt.isPresent() && modeloOpt.get().getTexto() != null && !modeloOpt.get().getTexto().isEmpty()) {
                html = modeloOpt.get().getTexto();
            } else {
                html = lerTexto("templates/procuracao-template.html");
            }

            String dataExtenso = p.getDataProcuracao() != null
                    ? p.getDataProcuracao().format(DateTimeFormatter.ofPattern(
                    "dd 'de' MMMM 'de' yyyy", new Locale("pt", "BR")))
                    : "";

            html = sub(html, "outorganteNome", p.getOutorganteNome());
            html = sub(html, "outorganteNacionalidade", p.getOutorganteNacionalidade());
            html = sub(html, "outorganteProfissao", p.getOutorganteProfissao());
            html = sub(html, "outorganteEstadoCivil", p.getOutorganteEstadoCivil());
            html = sub(html, "outorganteCpf", p.getOutorganteCpf());
            html = sub(html, "outorganteRg", p.getOutorganteRg());
            html = sub(html, "outorganteOrgaoEmissor", p.getOutorganteOrgaoEmissor());
            html = sub(html, "outorganteEndereco", p.getOutorganteEndereco());
            html = sub(html, "outorganteCep", p.getOutorganteCep());
            html = sub(html, "outorgadoNome", p.getOutorgadoNome());
            html = sub(html, "outorgadoNacionalidade", p.getOutorgadoNacionalidade());
            html = sub(html, "outorgadoOab", p.getOutorgadoOab());
            html = sub(html, "outorgadoEmail", p.getOutorgadoEmail());
            html = sub(html, "outorgadoTelefone", p.getOutorgadoTelefone());
            html = sub(html, "poderes", p.getPoderes());

            html = sub(html, "numeroTermoReserva", p.getNumeroTermoReserva());
            html = sub(html, "numeroContrato", p.getNumeroContrato());

            html = sub(html, "local", p.getLocal());
            html = sub(html, "dataHora", dataExtenso);

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ITextRenderer renderer = new ITextRenderer();
            renderer.setDocumentFromString(html);
            renderer.layout();
            renderer.createPDF(baos);
            return baos.toByteArray();
        } catch (Exception e) {
            throw new IllegalStateException("Erro ao gerar o PDF da procuração", e);
        }
    }

    private String sub(String html, String chave, String valor) {
        return html.replace("{{" + chave + "}}", HtmlUtils.htmlEscape(valor != null ? valor : ""));
    }

    private String lerTexto(String caminhoClasspath) throws IOException {
        ClassPathResource r = new ClassPathResource(caminhoClasspath);
        if (!r.exists()) {
            throw new IllegalStateException("Arquivo não encontrado: " + caminhoClasspath);
        }
        try (InputStream in = r.getInputStream()) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}