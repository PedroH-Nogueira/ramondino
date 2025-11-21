package com.insight.demo.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class LoginModel{

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    Long id;
    private String nome;
    private String email;
    private String telefone;
    private LocalDate dataNascimento;
    private String cidade;
    private String estado;
    private String sexo;
    private String tipo;
    private String cpfCnpj;
    private String senha;

    public LoginModel() {}

    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getTelefone() { return telefone; }
    public LocalDate getDataNascimento() { return dataNascimento; }
    public String getCidade() { return cidade; }
    public String getEstado() { return estado; }
    public String getSexo() { return sexo; }
    public String getTipo() { return tipo; }
    public String getCpfCnpj() { return cpfCnpj; }
    public String getSenha() { return senha; }

    public void setNome(String nome) { this.nome = nome; }
    public void setEmail(String email) { this.email = email; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public void setDataNascimento(LocalDate dataNascimento) { this.dataNascimento = dataNascimento; }
    public void setCidade(String cidade) { this.cidade = cidade; }
    public void setEstado(String estado) { this.estado = estado; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setCpfCnpj(String cpfCnpj) { this.cpfCnpj = cpfCnpj; }
    public void setSenha(String senha) { this.senha = senha; }
}