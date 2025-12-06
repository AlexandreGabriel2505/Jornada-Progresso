package com.alexandre.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.core.type.TypeReference;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class PersistenceService<T> {
    
    private final String CAMINHO_ARQUIVO;
    private final ObjectMapper mapper;

    public PersistenceService(String nomeArquivo) {
        this.CAMINHO_ARQUIVO = "data/" + nomeArquivo + ".json";
        this.mapper = new ObjectMapper();
        this.mapper.enable(SerializationFeature.INDENT_OUTPUT); 
    }

    public void salvar(List<T> lista) throws Exception {
        try {
            new File("data").mkdirs(); 
            mapper.writeValue(new File(CAMINHO_ARQUIVO), lista);
            System.out.println("Dados salvos com sucesso em: " + CAMINHO_ARQUIVO);
        } catch (Exception e) {
            System.err.println("Erro ao salvar dados: " + e.getMessage());
            throw e;
        }
    }

    public List<T> carregar(TypeReference<List<T>> typeReference) {
        File arquivo = new File(CAMINHO_ARQUIVO);
        
        if (!arquivo.exists() || arquivo.length() == 0) {
            return new ArrayList<>();
        }
        
        try {
            return mapper.readValue(arquivo, typeReference);
        } catch (Exception e) {
            System.err.println("Erro ao carregar dados. Retornando lista vazia. Erro: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}