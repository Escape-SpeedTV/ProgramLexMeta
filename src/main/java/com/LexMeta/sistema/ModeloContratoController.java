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
public class ModeloContratoController {

    @Autowired
    private ModeloContratoRepository modeloContratoRepository;

    @GetMapping("/modelo-contrato")
    public String editarModelo(Model model) {
        Optional<ModeloContrato> existente = modeloContratoRepository.findAll().stream().findFirst();
        ModeloContrato modelo;

        if (existente.isPresent() && existente.get().getTexto() != null && !existente.get().getTexto().isEmpty()) {
            modelo = existente.get();
        } else {
            modelo = new ModeloContrato();
            try {
                ClassPathResource r = new ClassPathResource("templates/contrato-template.html");
                if (r.exists()) {
                    try (InputStream in = r.getInputStream()) {
                        modelo.setTexto(new String(in.readAllBytes(), StandardCharsets.UTF_8));
                    }
                } else {
                    modelo.setTexto("<p>Modelo padrão não encontrado. Insira aqui o HTML do seu contrato.</p>");
                }
            } catch (IOException e) {
                modelo.setTexto("<p>Erro ao carregar o modelo padrão.</p>");
            }
        }

        model.addAttribute("modelo", modelo);
        return "modelo-contrato";
    }

    @PostMapping("/modelo-contrato/salvar")
    public String salvarModelo(ModeloContrato modeloAtualizado) {
        Optional<ModeloContrato> existente = modeloContratoRepository.findAll().stream().findFirst();
        if (existente.isPresent()) {
            ModeloContrato modelo = existente.get();
            modelo.setTexto(modeloAtualizado.getTexto());
            modeloContratoRepository.save(modelo);
        } else {
            modeloContratoRepository.save(modeloAtualizado);
        }
        return "redirect:/modelo-contrato?sucesso=true";
    }
}