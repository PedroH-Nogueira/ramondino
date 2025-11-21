package com.insight.demo.Model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "contratos")
public class ContratoModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long idProposta;
    private String tituloServico;
    private String emailContratante;
    private String emailFreelancer;
    private String status; // EM_ANDAMENTO, FINALIZADO
    private LocalDate dataInicio;
    private LocalDate dataFim;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getIdProposta() { return idProposta; }
    public void setIdProposta(Long idProposta) { this.idProposta = idProposta; }

    public String getTituloServico() { return tituloServico; }
    public void setTituloServico(String tituloServico) { this.tituloServico = tituloServico; }

    public String getEmailContratante() { return emailContratante; }
    public void setEmailContratante(String emailContratante) { this.emailContratante = emailContratante; }

    public String getEmailFreelancer() { return emailFreelancer; }
    public void setEmailFreelancer(String emailFreelancer) { this.emailFreelancer = emailFreelancer; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDate getDataInicio() { return dataInicio; }
    public void setDataInicio(LocalDate dataInicio) { this.dataInicio = dataInicio; }

    public LocalDate getDataFim() { return dataFim; }
    public void setDataFim(LocalDate dataFim) { this.dataFim = dataFim; }
}
