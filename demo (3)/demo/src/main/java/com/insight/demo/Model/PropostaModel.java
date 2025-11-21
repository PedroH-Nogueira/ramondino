package com.insight.demo.Model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "propostas")
public class PropostaModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long idServico;
    private String emailFreelancer;
    private String nomeFreelancer;
    private String mensagem;
    private Double valor;
    private String status; // PENDENTE, ACEITA, REJEITADA
    private LocalDate dataEnvio;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getIdServico() { return idServico; }
    public void setIdServico(Long idServico) { this.idServico = idServico; }

    public String getEmailFreelancer() { return emailFreelancer; }
    public void setEmailFreelancer(String emailFreelancer) { this.emailFreelancer = emailFreelancer; }

    public String getNomeFreelancer() { return nomeFreelancer; }
    public void setNomeFreelancer(String nomeFreelancer) { this.nomeFreelancer = nomeFreelancer; }

    public String getMensagem() { return mensagem; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }

    public Double getValor() { return valor; }
    public void setValor(Double valor) { this.valor = valor; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDate getDataEnvio() { return dataEnvio; }
    public void setDataEnvio(LocalDate dataEnvio) { this.dataEnvio = dataEnvio; }
}
