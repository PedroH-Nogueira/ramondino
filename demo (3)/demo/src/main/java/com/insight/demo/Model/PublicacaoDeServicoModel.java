package com.insight.demo.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity

public class PublicacaoDeServicoModel{

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    Long id;
    private String titulo;
    private String vtipoServico;
    private String descricao;
    private String requisitos;
    private String emailContato;
    private String telefoneContato;
    private LocalDate dataPublicacao;
    private String publicadoPor;
    private String nomePublicante;
    private String tipoUsuarioPublicante;
    private Double valor;

    public PublicacaoDeServicoModel() {}

    public String getTitulo() { return titulo; }
    public String getVtipoServico() { return vtipoServico; }
    public String getDescricao() { return descricao; }
    public String getRequisitos() { return requisitos; }
    public String getEmailContato() { return emailContato; }
    public String getTelefoneContato() { return telefoneContato; }
    public LocalDate getDataPublicacao() { return dataPublicacao; }
    public String getPublicadoPor() { return publicadoPor; }
    public String getNomePublicante() { return nomePublicante; }
    public String getTipoUsuarioPublicante() { return tipoUsuarioPublicante; }
    public Double getValor() { return valor; }

    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setVtipoServico(String vtipoServico) { this.vtipoServico = vtipoServico; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setValor(Double valor) { this.valor = valor; }
    public void setRequisitos(String requisitos) { this.requisitos = requisitos; }
    public void setEmailContato(String emailContato) { this.emailContato = emailContato; }
    public void setTelefoneContato(String telefoneContato) { this.telefoneContato = telefoneContato; }
    public void setDataPublicacao(LocalDate dataPublicacao) { this.dataPublicacao = dataPublicacao; }
    public void setPublicadoPor(String publicadoPor) { this.publicadoPor = publicadoPor; }
    public void setNomePublicante(String nomePublicante) { this.nomePublicante = nomePublicante; }
    public void setTipoUsuarioPublicante(String tipoUsuarioPublicante) { this.tipoUsuarioPublicante = tipoUsuarioPublicante; }
}
