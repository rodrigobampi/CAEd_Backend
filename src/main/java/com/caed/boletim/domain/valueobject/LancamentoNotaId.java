package com.caed.boletim.domain.valueobject;

import java.util.Objects;

public final class LancamentoNotaId {
    private final Long valor;
    
    private LancamentoNotaId(Long valor) {
        this.valor = validarId(valor);
    }
    
    public static LancamentoNotaId criar(Long valor) {
        return new LancamentoNotaId(valor);
    }
    
    private Long validarId(Long valor) {
        if (valor == null || valor <= 0) {
            throw new IllegalArgumentException("ID do lancamento de nota deve ser positivo");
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
        LancamentoNotaId id = (LancamentoNotaId) o;
        return Objects.equals(valor, id.valor);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }
    
    @Override
    public String toString() {
        return "LancamentoNotaId{valor=" + valor + '}';
    }
}
