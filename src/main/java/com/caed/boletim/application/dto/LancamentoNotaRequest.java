package com.caed.boletim.application.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class LancamentoNotaRequest {
    @NotNull(message = "O ID do aluno e obrigatório.")
    private Long alunoId;

    @NotNull(message = "O ID da avaliacao e obrigatório.")
    private Long avaliacaoId;

    @NotNull(message = "A nota e obrigatoria.")
    @DecimalMin(value = "0.0", message = "A nota mínima e 0.0")
    @DecimalMax(value = "10.0", message = "A nota máxima e 10.0")
    private BigDecimal nota;
    
    public LancamentoNotaRequest() {}
    
    public LancamentoNotaRequest(Long alunoId, Long avaliacaoId, BigDecimal nota) {
        this.alunoId = alunoId;
        this.avaliacaoId = avaliacaoId;
        this.nota = nota;
    }

    public Long getAlunoId() {
        return alunoId;
    }
    
    public void setAlunoId(Long alunoId) {
        this.alunoId = alunoId;
    }
    
    public Long getAvaliacaoId() {
        return avaliacaoId;
    }
    
    public void setAvaliacaoId(Long avaliacaoId) {
        this.avaliacaoId = avaliacaoId;
    }
    
    public BigDecimal getNota() {
        return nota;
    }
    
    public void setNota(BigDecimal nota) {
        this.nota = nota;
    }
}
