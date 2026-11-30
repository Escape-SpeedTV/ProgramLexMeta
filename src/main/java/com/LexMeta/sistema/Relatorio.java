package com.LexMeta.sistema;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "relatorios")
public class Relatorio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "processo_id", nullable = false)
    private Processo processo;

    @Column(length = 1000)
    private String resumoAtualizado;

    @Column(length = 1000)
    private String providenciasRealizadas;

    @Column(length = 1000)
    private String analiseJuridica;

    @Column(length = 1000)
    private String proximosPassos;

    @Column(length = 1000)
    private String consideracoesFinais;

    private LocalDateTime dataGeracao;

    public Relatorio(){}

    public Long getId(){return id;}
    public void setId(Long id){this.id = id;}

    public Processo getProcesso(){return processo;}
    public void setProcesso(Processo processo){this.processo = processo;}

    public String getResumoAtualizado() { return resumoAtualizado; }
    public void setResumoAtualizado(String resumoAtualizado) { this.resumoAtualizado = resumoAtualizado; }

    public String getProvidenciasRealizadas() { return providenciasRealizadas; }
    public void setProvidenciasRealizadas(String providenciasRealizadas) { this.providenciasRealizadas = providenciasRealizadas; }

    public String getAnaliseJuridica() { return analiseJuridica; }
    public void setAnaliseJuridica(String analiseJuridica) { this.analiseJuridica = analiseJuridica; }

    public String getProximosPassos() { return proximosPassos; }
    public void setProximosPassos(String proximosPassos) { this.proximosPassos = proximosPassos; }

    public String getConsideracoesFinais() { return consideracoesFinais; }
    public void setConsideracoesFinais(String consideracoesFinais) { this.consideracoesFinais = consideracoesFinais; }

    public LocalDateTime getDataGeracao() { return dataGeracao; }
    public void setDataGeracao(LocalDateTime dataGeracao) { this.dataGeracao = dataGeracao; }
}
