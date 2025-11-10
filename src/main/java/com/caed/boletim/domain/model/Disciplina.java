package com.caed.boletim.domain.model;

import com.caed.boletim.domain.valueobject.DisciplinaId;
import com.caed.boletim.domain.valueobject.TurmaId;
import java.util.Objects;

public class Disciplina {
    private final DisciplinaId id;
    private final String nome;
    private final TurmaId turmaId;
    
    public Disciplina(DisciplinaId id, String nome, TurmaId turmaId) {
        this.id = validarId(id);
        this.nome = validarNome(nome);
        this.turmaId = validarTurmaId(turmaId);
    }
    
    private DisciplinaId validarId(DisciplinaId id) {
        if (id == null) {
            throw new IllegalArgumentException("ID da disciplina e obrigatório");
        }
        return id;
    }
    
    private String validarNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome da disciplina e obrigatório");
        }
        return nome.trim();
    }
    
    private TurmaId validarTurmaId(TurmaId turmaId) {
        if (turmaId == null) {
            throw new IllegalArgumentException("ID da turma e obrigatório");
        }
        return turmaId;
    }
    
    public DisciplinaId getId() {
        return id;
    }
    
    public String getNome() {
        return nome;
    }
    
    public TurmaId getTurmaId() {
        return turmaId;
    }
    
    public Disciplina alterarNome(String novoNome) {
        return new Disciplina(this.id, novoNome, this.turmaId);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Disciplina disciplina = (Disciplina) o;
        return Objects.equals(id, disciplina.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return "Disciplina{id=" + id + ", nome='" + nome + "', turmaId=" + turmaId + "}";
    }
}
