package com.LexMeta.sistema;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "procuracoes")
public class Procuracao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String outorganteNome;
    private String outorganteNacionalidade;
    private String outorganteProfissao;
    private String outorganteEstadoCivil;
    private String outorganteCpf;
    private String outorganteRg;
    private String outorganteOrgaoEmissor;
    private String outorganteEndereco;
    private String outorganteCep;

    private String outorgadoNome;
    private String outorgadoNacionalidade;
    private String outorgadoOab;
    private String outorgadoEmail;
    private String outorgadoTelefone;

    @Column(length = 4000)
    private String poderes;

    private String numeroTermoReserva;
    private String numeroContrato;

    private String local;
    private LocalDate dataProcuracao;
    private LocalDateTime dataHoraGeracao;

    public Procuracao(){}

    public Long getId(){return id;}
    public void setId(Long id){this.id = id;}

    public String getOutorganteNome(){return outorganteNome;}
    public void setOutorganteNome(String outorganteNome){this.outorganteNome = outorganteNome;}

    public String getOutorganteNacionalidade(){return outorganteNacionalidade;}
    public void setOutorganteNacionalidade(String outorganteNacionalidade){this.outorganteNacionalidade = outorganteNacionalidade;}

    public String getOutorganteProfissao(){return outorganteProfissao;}
    public void setOutorganteProfissao(String outorganteProfissao){this.outorganteProfissao = outorganteProfissao;}

    public String getOutorganteEstadoCivil(){return outorganteEstadoCivil;}
    public void setOutorganteEstadoCivil(String outorganteEstadoCivil){this.outorganteEstadoCivil = outorganteEstadoCivil;}

    public String getOutorganteCpf() { return outorganteCpf; }
    public void setOutorganteCpf(String outorganteCpf) { this.outorganteCpf = outorganteCpf; }

    public String getOutorganteRg() { return outorganteRg; }
    public void setOutorganteRg(String outorganteRg) { this.outorganteRg = outorganteRg; }

    public String getOutorganteOrgaoEmissor() { return outorganteOrgaoEmissor; }
    public void setOutorganteOrgaoEmissor(String outorganteOrgaoEmissor) { this.outorganteOrgaoEmissor = outorganteOrgaoEmissor; }

    public String getOutorganteEndereco() { return outorganteEndereco; }
    public void setOutorganteEndereco(String outorganteEndereco) { this.outorganteEndereco = outorganteEndereco; }

    public String getOutorganteCep() { return outorganteCep; }
    public void setOutorganteCep(String outorganteCep) { this.outorganteCep = outorganteCep; }

    public String getOutorgadoNome() { return outorgadoNome; }
    public void setOutorgadoNome(String outorgadoNome) { this.outorgadoNome = outorgadoNome; }

    public String getOutorgadoNacionalidade() { return outorgadoNacionalidade; }
    public void setOutorgadoNacionalidade(String outorgadoNacionalidade) { this.outorgadoNacionalidade = outorgadoNacionalidade; }

    public String getOutorgadoOab() { return outorgadoOab; }
    public void setOutorgadoOab(String outorgadoOab) { this.outorgadoOab = outorgadoOab; }

    public String getOutorgadoEmail() { return outorgadoEmail; }
    public void setOutorgadoEmail(String outorgadoEmail) { this.outorgadoEmail = outorgadoEmail; }

    public String getOutorgadoTelefone() { return outorgadoTelefone; }
    public void setOutorgadoTelefone(String outorgadoTelefone) { this.outorgadoTelefone = outorgadoTelefone; }

    public String getPoderes() { return poderes; }
    public void setPoderes(String poderes) { this.poderes = poderes; }

    public String getNumeroTermoReserva() { return numeroTermoReserva; }
    public void setNumeroTermoReserva(String numeroTermoReserva) { this.numeroTermoReserva = numeroTermoReserva; }

    public String getNumeroContrato() { return numeroContrato; }
    public void setNumeroContrato(String numeroContrato) { this.numeroContrato = numeroContrato; }

    public String getLocal() { return local; }
    public void setLocal(String local) { this.local = local; }

    public LocalDate getDataProcuracao() { return dataProcuracao; }
    public void setDataProcuracao(LocalDate dataProcuracao) { this.dataProcuracao = dataProcuracao; }

    public LocalDateTime getDataHoraGeracao() { return dataHoraGeracao; }
    public void setDataHoraGeracao(LocalDateTime dataHoraGeracao) { this.dataHoraGeracao = dataHoraGeracao; }
}
