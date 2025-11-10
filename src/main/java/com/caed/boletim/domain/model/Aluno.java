package com.caed.boletim.domain.model;

import com.caed.boletim.domain.valueobject.AlunoId;
import com.caed.boletim.domain.valueobject.TurmaId;
import java.util.Objects;

public class Aluno {
    private final AlunoId id;
    private final String nome;
    private final TurmaId turmaId;
    
    public Aluno(AlunoId id, String nome, TurmaId turmaId) {
        this.id = validarId(id);
        this.nome = validarNome(nome);
        this.turmaId = validarTurmaId(turmaId);
    }
    
    private AlunoId validarId(AlunoId id) {
        if (id == null) {
            throw new IllegalArgumentException("ID do aluno e obrigatório");
        }
        return id;
    }
    
    private String validarNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do aluno e obrigatório");
        }
        return nome.trim();
    }
    
    private TurmaId validarTurmaId(TurmaId turmaId) {
        if (turmaId == null) {
            throw new IllegalArgumentException("ID da turma e obrigatório");
        }
        return turmaId;
    }
    
    public AlunoId getId() {
        return id;
    }
    
    public String getNome() {
        return nome;
    }
    
    public TurmaId getTurmaId() {
        return turmaId;
    }
    
    public Aluno alterarNome(String novoNome) {
        return new Aluno(this.id, novoNome, this.turmaId);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Aluno aluno = (Aluno) o;
        return Objects.equals(id, aluno.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return "Aluno{id=" + id + ", nome='" + nome + "', turmaId=" + turmaId + "}";
    }
}
