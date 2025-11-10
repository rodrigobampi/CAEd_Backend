package com.caed.boletim.domain.valueobject;

import java.util.Objects;

public final class DisciplinaId {
    private final Long valor;
    
    private DisciplinaId(Long valor) {
        this.valor = validarId(valor);
    }
    
    public static DisciplinaId criar(Long valor) {
        return new DisciplinaId(valor);
    }
    
    private Long validarId(Long valor) {
        if (valor == null || valor <= 0) {
            throw new IllegalArgumentException("ID da disciplina deve ser positivo");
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
        DisciplinaId id = (DisciplinaId) o;
        return Objects.equals(valor, id.valor);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }
    
    @Override
    public String toString() {
        return "DisciplinaId{valor=" + valor + '}';
    }
}
