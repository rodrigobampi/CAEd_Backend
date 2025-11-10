package com.caed.boletim.domain.model;

import com.caed.boletim.domain.valueobject.AvaliacaoId;
import com.caed.boletim.domain.valueobject.DisciplinaId;
import java.util.Objects;

public class Avaliacao {
    private final AvaliacaoId id;
    private final String nome;
    private final Integer peso;
    private final DisciplinaId disciplinaId;
    
    public Avaliacao(AvaliacaoId id, String nome, Integer peso, DisciplinaId disciplinaId) {
        this.id = validarId(id);
        this.nome = validarNome(nome);
        this.peso = validarPeso(peso);
        this.disciplinaId = validarDisciplinaId(disciplinaId);
    }
    
    private AvaliacaoId validarId(AvaliacaoId id) {
        if (id == null) {
            throw new IllegalArgumentException("ID da avaliação e obrigatório");
        }
        return id;
    }
    
    private String validarNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome da avaliação e obrigatório");
        }
        return nome.trim();
    }
    
    private Integer validarPeso(Integer peso) {
        if (peso == null || peso <= 0) {
            throw new IllegalArgumentException("Peso da avaliação deve ser positivo");
        }
        return peso;
    }
    
    private DisciplinaId validarDisciplinaId(DisciplinaId disciplinaId) {
        if (disciplinaId == null) {
            throw new IllegalArgumentException("ID da disciplina e obrigatório");
        }
        return disciplinaId;
    }
    
    public AvaliacaoId getId() {
        return id;
    }
    
    public String getNome() {
        return nome;
    }
    
    public Integer getPeso() {
        return peso;
    }
    
    public DisciplinaId getDisciplinaId() {
        return disciplinaId;
    }
    
    public Avaliacao alterarNome(String novoNome) {
        return new Avaliacao(this.id, novoNome, this.peso, this.disciplinaId);
    }
    
    public Avaliacao alterarPeso(Integer novoPeso) {
        return new Avaliacao(this.id, this.nome, novoPeso, this.disciplinaId);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Avaliacao avaliacao = (Avaliacao) o;
        return Objects.equals(id, avaliacao.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return "Avaliacao{id=" + id + ", nome='" + nome + "', peso=" + peso + ", disciplinaId=" + disciplinaId + "}";
    }
}
