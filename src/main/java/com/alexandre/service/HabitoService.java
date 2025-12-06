package com.alexandre.service;

import com.alexandre.model.Habito;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.List;
import java.util.ArrayList;

public class HabitoService {

    private List<Habito> habitos;
    private PersistenceService<Habito> persistenceService;
    
    private static final TypeReference<List<Habito>> HABITO_LIST_TYPE = 
        new TypeReference<List<Habito>>() {};

    public HabitoService() {
        this.persistenceService = new PersistenceService<>("habitos");
        this.habitos = persistenceService.carregar(HABITO_LIST_TYPE);
    }
    
    public void adicionarHabito(Habito habito) {
        this.habitos.add(habito);
        this.salvarDados();
    }
    
    public void atualizarHabito(Habito habitoAtualizado) {
         for (int i = 0; i < habitos.size(); i++) {
            if (habitos.get(i).getNome().equals(habitoAtualizado.getNome())) {
                habitos.remove(i);
                habitos.add(i, habitoAtualizado); 
                this.salvarDados();
                return;
            }
        }
    }

    // Remove o hábito
    public void removerHabito(Habito habito) {
        habitos.removeIf(h -> h.getNome().equals(habito.getNome()));
        this.salvarDados();
    }
    
    public List<Habito> listarHabitos() {
        return new ArrayList<>(this.habitos);
    }

    private void salvarDados() {
        try {
            persistenceService.salvar(this.habitos);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}