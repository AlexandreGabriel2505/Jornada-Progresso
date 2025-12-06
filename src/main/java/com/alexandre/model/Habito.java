package com.alexandre.model;

public class Habito {
    private String nome;
    private String frequencia; 
    private int diasSeguidos;
    
    // Construtor
    public Habito(String nome, String frequencia) {
        this.nome = nome;
        this.frequencia = frequencia;
        this.diasSeguidos = 0;
    }

    // Construtor vazio 
    public Habito() {
    }

    // Getters e Setters (para o Jackson)
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getFrequencia() {
        return frequencia;
    }

    public void setFrequencia(String frequencia) {
        this.frequencia = frequencia;
    }

    public int getDiasSeguidos() {
        return diasSeguidos;
    }

    public void setDiasSeguidos(int diasSeguidos) {
        this.diasSeguidos = diasSeguidos;
    }
}
