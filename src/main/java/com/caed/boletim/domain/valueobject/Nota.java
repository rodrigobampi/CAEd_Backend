package com.caed.boletim.domain.valueobject;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public final class Nota {
    private final BigDecimal valor;
    
    private Nota(BigDecimal valor) {
        this.valor = validarNota(valor);
    }
    
    public static Nota criar(BigDecimal valor) {
        return new Nota(valor);
    }
    
    public static Nota criar(Double valor) {
        return new Nota(BigDecimal.valueOf(valor));
    }
    
    private BigDecimal validarNota(BigDecimal valor) {
        if (valor == null) {
            throw new IllegalArgumentException("Valor da nota não pode ser nulo");
        }
        if (valor.compareTo(BigDecimal.ZERO) < 0 || valor.compareTo(BigDecimal.TEN) > 0) {
            throw new IllegalArgumentException("Nota deve estar entre 0 e 10");
        }
        return valor.setScale(2, RoundingMode.HALF_UP);
    }
    
    public BigDecimal getValor() {
        return valor;
    }
    
    public boolean isAprovada() {
        return valor.compareTo(BigDecimal.valueOf(6.0)) >= 0;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Nota nota = (Nota) o;
        return Objects.equals(valor, nota.valor);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }
    
    @Override
    public String toString() {
        return "Nota{valor=" + valor + '}';
    }
}
