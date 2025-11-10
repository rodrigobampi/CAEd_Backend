package com.caed.boletim.application.dto;

public class DisciplinaDTO {
    private final Long id;
    private final String nome;
    private final Long turmaId;
    
    public DisciplinaDTO(Long id, String nome, Long turmaId) {
        this.id = id;
        this.nome = nome;
        this.turmaId = turmaId;
    }
    
    public Long getId() {
        return id;
    }
    
    public String getNome() {
        return nome;
    }
    
    public Long getTurmaId() {
        return turmaId;
    }
}
