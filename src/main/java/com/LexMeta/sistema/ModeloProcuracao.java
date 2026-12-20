package com.LexMeta.sistema;

import jakarta.persistence.*;

@Entity
@Table(name= "modelos_procurcao")
public class ModeloProcuracao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 10000)
    private String texto;

    public ModeloProcuracao() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }
}
