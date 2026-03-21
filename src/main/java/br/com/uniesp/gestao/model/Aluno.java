package br.com.uniesp.gestao.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.util.UUID;

@Entity
public class Aluno {

    @Id 
    private String id = UUID.randomUUID().toString();

    @NotBlank(message = "ERRO: Nome não pode ser vazio!")
    private String nome;

    @NotBlank(message = "ERRO: CPF não pode ser vazio!")
    @Pattern(regexp = "\\d{11}", message = "ERRO: CPF Inválido! Deve ter exatamente 11 dígitos numéricos.")
    private String cpf;

    
    public Aluno() {}

    public Aluno(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    
    public String getId() { return id; }
    
    
    public void setId(String id) { this.id = id; } 
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
}