package com.LexMeta.sistema;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "processos")
public class Processo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="contrato_id")
    private Contrato contrato;

    @ManyToOne
    @JoinColumn(name = "procuracao_id")
    private Procuracao procuracao;

    @Column(nullable = false)
    private String numeroProcesso;
    private String numeroProcessoLivre;
    private String cliente;
    private String assuntoPrincipal;
    private String status;
    private String prioridade;
    private String responsavel;
    private LocalDate dataDistribuicao;
    private String valorRecebido;
    private LocalDate dataAudiencia;
    private LocalDate dataCadastro;
    private String jurisdicao;
    private String orgaoJulgador;
    private String cpf;
    private String advogado;
    private String oab;
    private String reu;
    private String cnpjReu;
    private LocalDateTime dataAtualizacao;

    @Column(length = 2000)
    private String descricao;

    @OneToMany(mappedBy = "processo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Documento> documentos = new ArrayList<>();


    public Processo(){
    }

    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id = id;
    }

    public String getNumeroProcesso(){
        return numeroProcesso;
    }
    public void setNumeroProcesso(String numeroProcesso){
        this.numeroProcesso = numeroProcesso;
    }

    public String getNumeroProcessoLivre(){
        return numeroProcessoLivre;
    }
    public void setNumeroProcessoLivre(String numeroProcessoLivre){
        this.numeroProcessoLivre = numeroProcessoLivre;
    }

    public String getCliente(){
        return cliente;
    }
    public void setCliente(String cliente){
        this.cliente = cliente;
    }

    public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status = status;
    }

    public String getPrioridade(){
        return prioridade;
    }
    public void setPrioridade(String prioridade){
        this.prioridade = prioridade;
    }

    public String getResponsavel(){
        return responsavel;
    }
    public void setResponsavel(String responsavel){
        this.responsavel = responsavel;
    }

    public LocalDate getDataDistribuicao(){
        return dataDistribuicao;
    }
    public void setDataDistribuicao(LocalDate dataDistribuicao){
        this.dataDistribuicao = dataDistribuicao;
    }

    public String getValorRecebido(){
        return valorRecebido;
    }
    public void setValorRecebido(String valorRecebido){
        this.valorRecebido = valorRecebido;
    }

    public LocalDate getDataAudiencia(){
        return dataAudiencia;
    }
    public void setDataAudiencia(LocalDate dataAudiencia){
        this.dataAudiencia = dataAudiencia;
    }

    public LocalDate getDataCadastro(){return dataCadastro;}
    public void setDataCadastro(LocalDate dataCadastro){this.dataCadastro = dataCadastro;}

    public String getDescricao(){
        return descricao;
    }
    public void setDescricao(String descricao){
        this.descricao = descricao;
    }

    public List<Documento> getDocumentos() {
        return documentos;
    }

    public String getAssuntoPrincipal(){
        return assuntoPrincipal;
    }
    public void setAssuntoPrincipal(String assuntoPrincipal){
        this.assuntoPrincipal = assuntoPrincipal;
    }

    public String getJurisdicao(){
        return jurisdicao;
    }
    public void setJurisdicao(String jurisdicao){
        this.jurisdicao = jurisdicao;
    }

    public String getOrgaoJulgador(){
        return orgaoJulgador;
    }
    public void setOrgaoJulgador(String orgaoJulgador){
        this.orgaoJulgador = orgaoJulgador;
    }

    public void setDocumentos(List<Documento> documentos) {
        this.documentos = documentos;
    }

    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf){
        this.cpf = cpf;
    }

    public String getAdvogado(){
        return advogado;
    }
    public void setAdvogado(String advogado){
        this.advogado = advogado;
    }

    public String getOab(){
        return oab;
    }
    public void setOab(String oab){this.oab = oab;}

    public String getReu(){return reu;}
    public void setReu(String reu){this.reu = reu;}

    public String getCnpjReu(){return cnpjReu;}
    public void setCnpjReu(String cnpjReu){this.cnpjReu = cnpjReu;}

    public Contrato getContrato() { return contrato; }
    public void setContrato(Contrato contrato) { this.contrato = contrato; }

    public LocalDateTime getDataAtualizacao(){return dataAtualizacao;}
    public void setDataAtualizacao(LocalDateTime dataAtualizacao){this.dataAtualizacao = dataAtualizacao;}

    public Procuracao getProcuracao() { return procuracao; }
    public void setProcuracao(Procuracao procuracao) { this.procuracao = procuracao; }
}
