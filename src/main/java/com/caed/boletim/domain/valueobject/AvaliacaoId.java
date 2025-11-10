package com.caed.boletim.domain.valueobject;

import java.util.Objects;

public final class AvaliacaoId {
    private final Long valor;
    
    private AvaliacaoId(Long valor) {
        this.valor = validarId(valor);
    }
    
    public static AvaliacaoId criar(Long valor) {
        return new AvaliacaoId(valor);
    }
    
    private Long validarId(Long valor) {
        if (valor == null || valor <= 0) {
            throw new IllegalArgumentException("ID da avaliação deve ser positivo");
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
        AvaliacaoId id = (AvaliacaoId) o;
        return Objects.equals(valor, id.valor);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }
    
    @Override
    public String toString() {
        return "AvaliacaoId{valor=" + valor + '}';
    }
}
