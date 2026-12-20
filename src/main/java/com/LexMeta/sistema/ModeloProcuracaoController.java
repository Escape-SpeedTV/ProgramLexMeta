package com.LexMeta.sistema;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Optional;

@Controller
public class ModeloProcuracaoController {

    @Autowired
    private ModeloProcuracaoRepository modeloProcuracaoRepository;

    @GetMapping("modelo-procuracao")
    public String editarModelo(Model model) {
        Optional<ModeloProcuracao> existente = modeloProcuracaoRepository.findAll().stream().findFirst();
        ModeloProcuracao modelo;

        if (existente.isPresent() && existente.get().getTexto() != null && !existente.get().getTexto().isEmpty()) {
            modelo = existente.get();
        } else {
            modelo = new ModeloProcuracao();
            try {
                ClassPathResource r = new ClassPathResource("templates/procuracao-template.html");
                if (r.exists()) {
                    try (InputStream in = r.getInputStream()) {
                        modelo.setTexto(new String(in.readAllBytes(), StandardCharsets.UTF_8));
                    }
                } else {
                    modelo.setTexto("<p>Modelo padrão não encontrado. Insira aqui o HTML da sua procuracao.</p>");
                }
            } catch (IOException e) {
                modelo.setTexto("<p>Erro ao carregar o modelo padrão.</p>");
            }
        }

        model.addAttribute("modelo", modelo);
        return "modelo-procuracao";
    }

    @PostMapping("/modelo-procuracao/salar")
    public String salvarModelo(ModeloProcuracao modeloAtualizado){
        Optional<ModeloProcuracao> existente = modeloProcuracaoRepository.findAll().stream().findFirst();

        if (existente.isPresent()) {
            ModeloProcuracao modelo = existente.get();
            modelo.setTexto(modeloAtualizado.getTexto());
            modeloProcuracaoRepository.save(modelo);
        } else {
            modeloProcuracaoRepository.save(modeloAtualizado);
        }
        return "redirect:/modelo-procuracao?sucesso=true";
    }
}
