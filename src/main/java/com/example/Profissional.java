package com.example;

// Classe representando profissionais
public class Profissional {
    private int id;
    private String nome;
    private String especialidade;
    private String telefone;
    private String cpf;

    // Construtor da classe
    public Profissional(int id, String nome, String especialidade, String telefone, String cpf) {
        this.id = id;
        this.nome = nome;
        this.especialidade = especialidade;
        this.telefone = telefone;
        this.cpf = cpf;
    }

    // Construtor sem ID (para novos profissionais)
    public Profissional(String nome, String especialidade, String telefone, String cpf) {
        this.nome = nome;
        this.especialidade = especialidade;
        this.telefone = telefone;
        this.cpf = cpf;
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    @Override
    public String toString() {
        return "Profissional{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", especialidade='" + especialidade + '\'' +
                ", telefone='" + telefone + '\'' +
                ", cpf='" + cpf + '\'' +
                '}';
    }
}