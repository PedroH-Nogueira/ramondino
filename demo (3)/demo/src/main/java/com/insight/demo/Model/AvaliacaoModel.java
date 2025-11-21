package com.insight.demo.Model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class AvaliacaoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    public Long idAvaliacao;

    private Long idAvaliador;
    private Long idAvaliado;

    @Column(length = 1000)
    private String avaliacaoTexto;

    private Integer estrelas; // Avaliaçãop de 0 a 5
    private Integer tipoAvaliador; // Opções: 1 = contratante, 2 = freelancer
    private LocalDateTime dataAvaliacao = LocalDateTime.now();

    public AvaliacaoModel() {}

    public Long getIdAvaliador() { return idAvaliador; }
    public Long getIdAvaliado() { return idAvaliado; }
    public String getAvaliacaoTexto() { return avaliacaoTexto; }
    public Integer getEstrelas() { return estrelas; }
    public Integer getTipoAvaliador() { return tipoAvaliador; }
    public LocalDateTime getDataAvaliacao() { return dataAvaliacao; }

    public void setIdAvaliador(Long idAvaliador) { this.idAvaliador = idAvaliador; }
    public void setIdAvaliado(Long idAvaliado) { this.idAvaliado = idAvaliado; }
    public void setAvaliacaoTexto(String avaliacaoTexto) { this.avaliacaoTexto = avaliacaoTexto; }
    public void setEstrelas(Integer estrelas) { this.estrelas = estrelas; }
    public void setTipoAvaliador(Integer tipoAvaliador) { this.tipoAvaliador = tipoAvaliador; }
}

