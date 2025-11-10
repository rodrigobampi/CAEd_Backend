package com.caed.boletim.domain.valueobject;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class NotaTest {

    @Test
    void testCriarNotaValida() {
        // Act
        Nota nota = Nota.criar(new BigDecimal("7.5"));
        
        // Assert
        assertNotNull(nota, "Nota não deve ser nula");
        assertEquals(new BigDecimal("7.50"), nota.getValor());
        assertTrue(nota.isAprovada(), "Nota 7.5 deve ser aprovada");
    }

    @Test
    void testCriarNotaComDouble() {
        // Act
        Nota nota = Nota.criar(8.75);
        
        // Assert
        assertNotNull(nota, "Nota criada a partir de Double não deve ser nula");
        assertEquals(new BigDecimal("8.75"), nota.getValor());
    }

    @Test
    void testCriarNotaComValorNegativo() {
        assertThrows(IllegalArgumentException.class, () -> Nota.criar(-0.1));
    }

    @Test
    void testCriarNotaComValorAcimaDeDez() {
        assertThrows(IllegalArgumentException.class, () -> Nota.criar(10.1));
    }

    @Test
    void testCriarNotaComValorNulo() {
        assertThrows(IllegalArgumentException.class, () -> Nota.criar((BigDecimal) null));
    }

    @Test
    void testNotaAprovada() {
        Nota notaAprovada = Nota.criar(6.0);
        Nota notaReprovada = Nota.criar(5.9);
        
        assertTrue(notaAprovada.isAprovada(), "Nota 6.0 deve ser aprovada");
        assertFalse(notaReprovada.isAprovada(), "Nota 5.9 deve ser reprovada");
    }

    @Test
    void testArredondamentoNota() {
        Nota notaArredondada = Nota.criar(new BigDecimal("7.777"));
        assertEquals(new BigDecimal("7.78"), notaArredondada.getValor());
    }
}