package com.caed.boletim.domain.service;

import com.caed.boletim.domain.model.Avaliacao;
import com.caed.boletim.domain.model.LancamentoNota;
import com.caed.boletim.domain.valueobject.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraMediaServiceTest {

    private CalculadoraMediaService calculadoraMediaService;

    @BeforeEach
    void setUp() {
        calculadoraMediaService = new CalculadoraMediaService();
    }

    @Test
    void testCalcularMediaPonderadaComAvaliacoesReais() {
        // Arrange - CÁLCULO CORRETO: (8×5 + 6×3) ÷ 8 = (40 + 18) ÷ 8 = 58 ÷ 8 = 7.25
        Avaliacao prova = new Avaliacao(
            AvaliacaoId.criar(1L), "Prova", 5, DisciplinaId.criar(1L)
        );
        Avaliacao trabalho = new Avaliacao(
            AvaliacaoId.criar(2L), "Trabalho", 3, DisciplinaId.criar(1L)
        );
        
        List<Avaliacao> avaliacoes = Arrays.asList(prova, trabalho);
        
        LancamentoNota notaProva = new LancamentoNota(
            LancamentoNotaId.criar(1L), 
            AlunoId.criar(1L), 
            AvaliacaoId.criar(1L), 
            Nota.criar(8.0)
        );
        LancamentoNota notaTrabalho = new LancamentoNota(
            LancamentoNotaId.criar(2L), 
            AlunoId.criar(1L), 
            AvaliacaoId.criar(2L), 
            Nota.criar(6.0)
        );
        
        List<LancamentoNota> lancamentos = Arrays.asList(notaProva, notaTrabalho);

        // Act
        BigDecimal media = calculadoraMediaService.calcularMediaPonderada(lancamentos, avaliacoes);

        // Assert - CORRIGIDO: 7.25 em vez de 7.50
        assertNotNull(media, "Média não deve ser nula");
        assertEquals(new BigDecimal("7.25"), media, "Média deve ser 7.25");
    }

    @Test
    void testCalcularMediaPonderadaComPesosDiferentes() {
        // Arrange - CÁLCULO: (10×1 + 9×2 + 8×3 + 7×4 + 6×5) ÷ (1+2+3+4+5) 
        // = (10 + 18 + 24 + 28 + 30) ÷ 15 = 110 ÷ 15 = 7.33
        Avaliacao av1 = new Avaliacao(AvaliacaoId.criar(1L), "Atividade", 1, DisciplinaId.criar(1L));
        Avaliacao av2 = new Avaliacao(AvaliacaoId.criar(2L), "Exercício", 2, DisciplinaId.criar(1L));
        Avaliacao av3 = new Avaliacao(AvaliacaoId.criar(3L), "Trabalho", 3, DisciplinaId.criar(1L));
        Avaliacao av4 = new Avaliacao(AvaliacaoId.criar(4L), "Prova Bimestral", 4, DisciplinaId.criar(1L));
        Avaliacao av5 = new Avaliacao(AvaliacaoId.criar(5L), "Prova Final", 5, DisciplinaId.criar(1L));
        
        List<Avaliacao> avaliacoes = Arrays.asList(av1, av2, av3, av4, av5);
        
        LancamentoNota nota1 = new LancamentoNota(LancamentoNotaId.criar(1L), AlunoId.criar(1L), AvaliacaoId.criar(1L), Nota.criar(10.0));
        LancamentoNota nota2 = new LancamentoNota(LancamentoNotaId.criar(2L), AlunoId.criar(1L), AvaliacaoId.criar(2L), Nota.criar(9.0));
        LancamentoNota nota3 = new LancamentoNota(LancamentoNotaId.criar(3L), AlunoId.criar(1L), AvaliacaoId.criar(3L), Nota.criar(8.0));
        LancamentoNota nota4 = new LancamentoNota(LancamentoNotaId.criar(4L), AlunoId.criar(1L), AvaliacaoId.criar(4L), Nota.criar(7.0));
        LancamentoNota nota5 = new LancamentoNota(LancamentoNotaId.criar(5L), AlunoId.criar(1L), AvaliacaoId.criar(5L), Nota.criar(6.0));
        
        List<LancamentoNota> lancamentos = Arrays.asList(nota1, nota2, nota3, nota4, nota5);

        // Act
        BigDecimal media = calculadoraMediaService.calcularMediaPonderada(lancamentos, avaliacoes);

        // Assert
        assertEquals(new BigDecimal("7.33"), media, "Média deve ser 7.33");
    }

    @Test
    void testCalcularMediaPonderadaComNotaMaxima() {
        // Arrange - CÁLCULO: (10×5 + 10×3 + 10×1) ÷ (5+3+1) = (50 + 30 + 10) ÷ 9 = 90 ÷ 9 = 10.00
        Avaliacao prova = new Avaliacao(AvaliacaoId.criar(1L), "Prova", 5, DisciplinaId.criar(1L));
        Avaliacao trabalho = new Avaliacao(AvaliacaoId.criar(2L), "Trabalho", 3, DisciplinaId.criar(1L));
        Avaliacao atividade = new Avaliacao(AvaliacaoId.criar(3L), "Atividade", 1, DisciplinaId.criar(1L));
        
        List<Avaliacao> avaliacoes = Arrays.asList(prova, trabalho, atividade);
        
        LancamentoNota nota1 = new LancamentoNota(LancamentoNotaId.criar(1L), AlunoId.criar(1L), AvaliacaoId.criar(1L), Nota.criar(10.0));
        LancamentoNota nota2 = new LancamentoNota(LancamentoNotaId.criar(2L), AlunoId.criar(1L), AvaliacaoId.criar(2L), Nota.criar(10.0));
        LancamentoNota nota3 = new LancamentoNota(LancamentoNotaId.criar(3L), AlunoId.criar(1L), AvaliacaoId.criar(3L), Nota.criar(10.0));
        
        List<LancamentoNota> lancamentos = Arrays.asList(nota1, nota2, nota3);

        // Act
        BigDecimal media = calculadoraMediaService.calcularMediaPonderada(lancamentos, avaliacoes);

        // Assert
        assertEquals(new BigDecimal("10.00"), media, "Média deve ser 10.00");
    }

    @Test
    void testCalcularMediaPonderadaComNotaMinima() {
        // Arrange - CÁLCULO: (0×5 + 0×3 + 0×1) ÷ (5+3+1) = 0 ÷ 9 = 0.00
        Avaliacao prova = new Avaliacao(AvaliacaoId.criar(1L), "Prova", 5, DisciplinaId.criar(1L));
        Avaliacao trabalho = new Avaliacao(AvaliacaoId.criar(2L), "Trabalho", 3, DisciplinaId.criar(1L));
        Avaliacao atividade = new Avaliacao(AvaliacaoId.criar(3L), "Atividade", 1, DisciplinaId.criar(1L));
        
        List<Avaliacao> avaliacoes = Arrays.asList(prova, trabalho, atividade);
        
        LancamentoNota nota1 = new LancamentoNota(LancamentoNotaId.criar(1L), AlunoId.criar(1L), AvaliacaoId.criar(1L), Nota.criar(0.0));
        LancamentoNota nota2 = new LancamentoNota(LancamentoNotaId.criar(2L), AlunoId.criar(1L), AvaliacaoId.criar(2L), Nota.criar(0.0));
        LancamentoNota nota3 = new LancamentoNota(LancamentoNotaId.criar(3L), AlunoId.criar(1L), AvaliacaoId.criar(3L), Nota.criar(0.0));
        
        List<LancamentoNota> lancamentos = Arrays.asList(nota1, nota2, nota3);

        // Act
        BigDecimal media = calculadoraMediaService.calcularMediaPonderada(lancamentos, avaliacoes);

        // Assert - CORRIGIDO: usar compareTo em vez de equals para BigDecimal
        assertEquals(0, media.compareTo(BigDecimal.ZERO), "Média deve ser 0.00");
        assertEquals(new BigDecimal("0.00"), media, "Média deve ser 0.00");
    }
    
    @Test
    void testCalcularMediaPonderadaSemLancamentos() {
        // Arrange
        Avaliacao prova = new Avaliacao(
            AvaliacaoId.criar(1L), "Prova", 5, DisciplinaId.criar(1L)
        );
        List<Avaliacao> avaliacoes = Arrays.asList(prova);
        List<LancamentoNota> lancamentosVazios = Collections.emptyList();

        // Act
        BigDecimal media = calculadoraMediaService.calcularMediaPonderada(lancamentosVazios, avaliacoes);

        // Assert
        assertEquals(BigDecimal.ZERO, media, "Média deve ser zero sem lançamentos");
    }

    @Test
    void testCalcularMediaPonderadaComAvaliacoesVazias() {
        // Arrange
        List<Avaliacao> avaliacoesVazias = Collections.emptyList();
        LancamentoNota lancamento = new LancamentoNota(
            LancamentoNotaId.criar(1L), 
            AlunoId.criar(1L), 
            AvaliacaoId.criar(1L), 
            Nota.criar(8.0)
        );
        List<LancamentoNota> lancamentos = Arrays.asList(lancamento);

        // Act
        BigDecimal media = calculadoraMediaService.calcularMediaPonderada(lancamentos, avaliacoesVazias);

        // Assert
        assertEquals(BigDecimal.ZERO, media, "Média deve ser zero sem avaliações");
    }

    @Test
    void testCalcularMediaPonderadaComLancamentosENull() {
        // Arrange
        List<Avaliacao> avaliacoes = null;
        List<LancamentoNota> lancamentos = null;

        // Act
        BigDecimal media = calculadoraMediaService.calcularMediaPonderada(lancamentos, avaliacoes);

        // Assert
        assertEquals(BigDecimal.ZERO, media, "Média deve ser zero com parâmetros nulos");
    }

    @Test
    void testCalcularMediaPonderadaComLancamentoSemPesoCorrespondente() {
        // Arrange - Avaliação com ID 3 não está na lista de avaliações
        Avaliacao prova = new Avaliacao(AvaliacaoId.criar(1L), "Prova", 5, DisciplinaId.criar(1L));
        Avaliacao trabalho = new Avaliacao(AvaliacaoId.criar(2L), "Trabalho", 3, DisciplinaId.criar(1L));
        
        List<Avaliacao> avaliacoes = Arrays.asList(prova, trabalho);
        
        // Lançamento para uma avaliação que não está na lista
        LancamentoNota lancamentoInvalido = new LancamentoNota(
            LancamentoNotaId.criar(1L), 
            AlunoId.criar(1L), 
            AvaliacaoId.criar(3L), // ID 3 não existe nas avaliações
            Nota.criar(10.0)
        );
        
        List<LancamentoNota> lancamentos = Arrays.asList(lancamentoInvalido);

        // Act
        BigDecimal media = calculadoraMediaService.calcularMediaPonderada(lancamentos, avaliacoes);

        // Assert
        assertEquals(BigDecimal.ZERO, media, "Média deve ser zero quando não há pesos correspondentes");
    }

    @Test
    void testCalcularSituacao() {
        // Testes para situação APROVADO
        assertEquals("APROVADO", calculadoraMediaService.calcularSituacao(new BigDecimal("6.0")));
        assertEquals("APROVADO", calculadoraMediaService.calcularSituacao(new BigDecimal("7.5")));
        assertEquals("APROVADO", calculadoraMediaService.calcularSituacao(new BigDecimal("10.0")));
        
        // Testes para situação RECUPERAÇÃO
        assertEquals("RECUPERAÇÃO", calculadoraMediaService.calcularSituacao(new BigDecimal("4.0")));
        assertEquals("RECUPERAÇÃO", calculadoraMediaService.calcularSituacao(new BigDecimal("5.0")));
        assertEquals("RECUPERAÇÃO", calculadoraMediaService.calcularSituacao(new BigDecimal("5.9")));
        
        // Testes para situação REPROVADO
        assertEquals("REPROVADO", calculadoraMediaService.calcularSituacao(new BigDecimal("0.0")));
        assertEquals("REPROVADO", calculadoraMediaService.calcularSituacao(new BigDecimal("3.9")));
        assertEquals("REPROVADO", calculadoraMediaService.calcularSituacao(new BigDecimal("2.5")));
        
        // Teste para situação SEM_NOTA
        assertEquals("SEM_NOTA", calculadoraMediaService.calcularSituacao(null));
    }

    @Test
    void testCalcularSituacaoComValoresLimite() {
        // Testes nos limites exatos
        assertEquals("APROVADO", calculadoraMediaService.calcularSituacao(new BigDecimal("6.0")));
        assertEquals("RECUPERAÇÃO", calculadoraMediaService.calcularSituacao(new BigDecimal("4.0")));
        assertEquals("REPROVADO", calculadoraMediaService.calcularSituacao(new BigDecimal("3.9")));
    }
}