package com.caed.boletim.domain.valueobject;

import java.util.Objects;

public final class AlunoId {
    private final Long valor;
    
    private AlunoId(Long valor) {
        this.valor = validarId(valor);
    }
    
    public static AlunoId criar(Long valor) {
        return new AlunoId(valor);
    }
    
    private Long validarId(Long valor) {
        if (valor == null || valor <= 0) {
            throw new IllegalArgumentException("ID do aluno deve ser positivo");
        }
        return valor;
    }
    
    public Long getValor() {
        return valor;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AlunoId id = (AlunoId) o;
        return Objects.equals(valor, id.valor);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }
    
    @Override
    public String toString() {
        return "AlunoId{valor=" + valor + '}';
    }
}
