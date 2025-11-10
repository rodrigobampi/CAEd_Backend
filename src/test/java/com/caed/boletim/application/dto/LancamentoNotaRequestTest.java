package com.caed.boletim.application.dto;

import org.junit.jupiter.api.Test;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import java.math.BigDecimal;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Teste de validação do DTO de request
 * Foca nas validações de Bean Validation
 */
class LancamentoNotaRequestTest {

    private final Validator validator;

    public LancamentoNotaRequestTest() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            this.validator = factory.getValidator();
        }
    }

    @Test
    void criarLancamentoNotaRequest_ComDadosValidos_DevePassarValidacao() {
        // Arrange
        LancamentoNotaRequest request = new LancamentoNotaRequest();
        request.setAlunoId(1L);
        request.setAvaliacaoId(1L);
        request.setNota(new BigDecimal("7.5"));

        // Act
        Set<jakarta.validation.ConstraintViolation<LancamentoNotaRequest>> violations = validator.validate(request);

        // Assert
        assertTrue(violations.isEmpty(), "Não deve haver violações de validação");
    }

    @Test
    void criarLancamentoNotaRequest_ComNotaForaDoRange_DeveFalharValidacao() {
        // Arrange
        LancamentoNotaRequest request = new LancamentoNotaRequest();
        request.setAlunoId(1L);
        request.setAvaliacaoId(1L);
        request.setNota(new BigDecimal("10.1")); // Nota acima do permitido

        // Act
        Set<jakarta.validation.ConstraintViolation<LancamentoNotaRequest>> violations = validator.validate(request);

        // Assert
        assertFalse(violations.isEmpty(), "Deve haver violações de validação para nota > 10.0");
    }

    @Test
    void criarLancamentoNotaRequest_ComNotaNegativa_DeveFalharValidacao() {
        // Arrange
        LancamentoNotaRequest request = new LancamentoNotaRequest();
        request.setAlunoId(1L);
        request.setAvaliacaoId(1L);
        request.setNota(new BigDecimal("-0.1")); // Nota negativa

        // Act
        Set<jakarta.validation.ConstraintViolation<LancamentoNotaRequest>> violations = validator.validate(request);

        // Assert
        assertFalse(violations.isEmpty(), "Deve haver violações de validação para nota negativa");
    }

    @Test
    void criarLancamentoNotaRequest_ComCamposObrigatoriosNulos_DeveFalharValidacao() {
        // Arrange
        LancamentoNotaRequest request = new LancamentoNotaRequest();
        // Campos obrigatórios não setados (nulos)

        // Act
        Set<jakarta.validation.ConstraintViolation<LancamentoNotaRequest>> violations = validator.validate(request);

        // Assert
        assertFalse(violations.isEmpty(), "Deve haver violações para campos obrigatórios nulos");
        assertEquals(3, violations.size(), "Deve haver 3 violações (alunoId, avaliacaoId, nota)");
    }
}