package com.caed.boletim.application.dto;

public class TurmaDTO {
    private final Long id;
    private final String nome;
    
    public TurmaDTO(Long id, String nome) {
        this.id = id;
        this.nome = nome;
    }
    
    public Long getId() {
        return id;
    }
    
    public String getNome() {
        return nome;
    }
}
