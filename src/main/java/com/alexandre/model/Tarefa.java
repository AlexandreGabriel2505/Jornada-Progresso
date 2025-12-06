package com.alexandre.model;

public class Tarefa {
    private String titulo;
    private String descricao;
    private boolean concluida;
    private String dataCriacao; 

    // Construtor principal
    public Tarefa(String titulo, String descricao) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.concluida = false; 
        this.dataCriacao = java.time.LocalDate.now().toString(); 
    }

    // Construtor vazio (NECESSÁRIO para o Jackson - JSON)
    public Tarefa() {
    }
    
    // Métodos Getters e Setters
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }

    public String getDataCriacao() {
        return dataCriacao;
    }
    
    @Override
    public String toString() {
        return "[" + (concluida ? "X" : " ") + "] " + titulo + " - " + descricao;
    }
}
