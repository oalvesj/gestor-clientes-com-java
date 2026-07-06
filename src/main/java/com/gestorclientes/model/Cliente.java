package com.gestorclientes.model;

public class Cliente {

    //1. Atributos privados (encapsulamento)
    private String nome;
    private int idade;
    private String email;

    //2. Construtor - inicializa o objeto
    public Cliente(String nome, int idade, String email) {
        this.nome = nome;
        this.idade = idade;
        this.email = email; 
}

    //3. Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}