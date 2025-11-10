package com.caed.boletim.domain.model;

import com.caed.boletim.domain.valueobject.TurmaId;
import java.util.Objects;

public class Turma {
    private final TurmaId id;
    private final String nome;
    
    public Turma(TurmaId id, String nome) {
        this.id = validarId(id);
        this.nome = validarNome(nome);
    }
    
    private TurmaId validarId(TurmaId id) {
        if (id == null) {
            throw new IllegalArgumentException("ID da turma e obrigatório");
        }
        return id;
    }
    
    private String validarNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome da turma e obrigatório");
        }
        return nome.trim();
    }
    
    public TurmaId getId() {
        return id;
    }
    
    public String getNome() {
        return nome;
    }
    
    public Turma alterarNome(String novoNome) {
        return new Turma(this.id, novoNome);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Turma turma = (Turma) o;
        return Objects.equals(id, turma.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return "Turma{id=" + id + ", nome='" + nome + "'}";
    }
}
