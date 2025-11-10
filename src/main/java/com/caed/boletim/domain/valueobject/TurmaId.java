package com.caed.boletim.domain.valueobject;

import java.util.Objects;

public final class TurmaId {
    private final Long valor;
    
    private TurmaId(Long valor) {
        this.valor = validarId(valor);
    }
    
    public static TurmaId criar(Long valor) {
        return new TurmaId(valor);
    }
    
    private Long validarId(Long valor) {
        if (valor == null || valor <= 0) {
            throw new IllegalArgumentException("ID da turma deve ser positivo");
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
        TurmaId id = (TurmaId) o;
        return Objects.equals(valor, id.valor);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }
    
    @Override
    public String toString() {
        return "TurmaId{valor=" + valor + '}';
    }
}
