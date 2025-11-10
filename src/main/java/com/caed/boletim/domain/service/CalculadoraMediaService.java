package com.caed.boletim.domain.service;

import org.springframework.stereotype.Component;
import com.caed.boletim.domain.model.Avaliacao;
import com.caed.boletim.domain.model.LancamentoNota;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class CalculadoraMediaService {
    
    public BigDecimal calcularMediaPonderada(List<LancamentoNota> lancamentos, List<Avaliacao> avaliacoes) {
        if (lancamentos == null || lancamentos.isEmpty() || avaliacoes == null || avaliacoes.isEmpty()) {
            return BigDecimal.ZERO;
        }
        
        Map<Long, Integer> pesosPorAvaliacao = avaliacoes.stream()
                .collect(Collectors.toMap(
                    av -> av.getId().getValor(),
                    Avaliacao::getPeso
                ));
        
        BigDecimal somaNotasPonderadas = BigDecimal.ZERO;
        int somaPesos = 0;
        
        for (LancamentoNota lancamento : lancamentos) {
            Integer peso = pesosPorAvaliacao.get(lancamento.getAvaliacaoId().getValor());
            if (peso != null) {
                BigDecimal nota = lancamento.getNota().getValor();
                somaNotasPonderadas = somaNotasPonderadas.add(nota.multiply(BigDecimal.valueOf(peso)));
                somaPesos += peso;
            }
        }
        
        if (somaPesos == 0) {
            return BigDecimal.ZERO;
        }
        
        return somaNotasPonderadas.divide(BigDecimal.valueOf(somaPesos), 2, RoundingMode.HALF_UP);
    }
    
    public String calcularSituacao(BigDecimal media) {
        if (media == null) return "SEM_NOTA";
        if (media.compareTo(BigDecimal.valueOf(6.0)) >= 0) return "APROVADO";
        if (media.compareTo(BigDecimal.valueOf(4.0)) >= 0) return "RECUPERAÇÃO";
        return "REPROVADO";
    }
}
