package com.alexandre.service;

import com.alexandre.model.Tarefa;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.ArrayList;
import java.util.List;

public class TarefaService {
    
    private List<Tarefa> tarefas;
    private PersistenceService<Tarefa> persistenceService;
    
    private static final TypeReference<List<Tarefa>> TAREFA_LIST_TYPE = 
        new TypeReference<List<Tarefa>>() {};

    public TarefaService() {
        this.persistenceService = new PersistenceService<>("tarefas"); // Arquivo tarefas.json
        this.tarefas = persistenceService.carregar(TAREFA_LIST_TYPE);
    }
    
    public void adicionarTarefa(Tarefa tarefa) {
        this.tarefas.add(tarefa);
        this.salvarDados();
    }
    
    // Atualiza o status da tarefa
    public void atualizarTarefa(Tarefa tarefaAtualizada) {
        for (int i = 0; i < tarefas.size(); i++) {
            if (tarefas.get(i).getTitulo().equals(tarefaAtualizada.getTitulo()) && 
                tarefas.get(i).getDataCriacao().equals(tarefaAtualizada.getDataCriacao())) {
                
                tarefas.remove(i);
                tarefas.add(i, tarefaAtualizada);
                this.salvarDados();
                return;
            }
        }
    }

    // Remove a tarefa
    public void removerTarefa(Tarefa tarefa) {
        tarefas.removeIf(t -> t.getTitulo().equals(tarefa.getTitulo()) && 
                              t.getDataCriacao().equals(tarefa.getDataCriacao()));
        this.salvarDados();
    }
    
    public List<Tarefa> listarTarefas() {
        return new ArrayList<>(this.tarefas);
    }

    private void salvarDados() {
        try {
            persistenceService.salvar(this.tarefas);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}