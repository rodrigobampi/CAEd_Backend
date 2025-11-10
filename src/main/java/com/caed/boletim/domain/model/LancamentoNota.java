package com.caed.boletim.domain.model;

import com.caed.boletim.domain.valueobject.LancamentoNotaId;
import com.caed.boletim.domain.valueobject.AlunoId;
import com.caed.boletim.domain.valueobject.AvaliacaoId;
import com.caed.boletim.domain.valueobject.Nota;
import java.util.Objects;

public class LancamentoNota {
    private final LancamentoNotaId id;
    private final AlunoId alunoId;
    private final AvaliacaoId avaliacaoId;
    private final Nota nota;
    
    public LancamentoNota(LancamentoNotaId id, AlunoId alunoId, AvaliacaoId avaliacaoId, Nota nota) {
        this.id = id;
        this.alunoId = validarAlunoId(alunoId);
        this.avaliacaoId = validarAvaliacaoId(avaliacaoId);
        this.nota = validarNota(nota);
    }
    
    private AlunoId validarAlunoId(AlunoId alunoId) {
        if (alunoId == null) {
            throw new IllegalArgumentException("ID do aluno e obrigatório");
        }
        return alunoId;
    }
    
    private AvaliacaoId validarAvaliacaoId(AvaliacaoId avaliacaoId) {
        if (avaliacaoId == null) {
            throw new IllegalArgumentException("ID da avaliacao e obrigatório");
        }
        return avaliacaoId;
    }
    
    private Nota validarNota(Nota nota) {
        if (nota == null) {
            throw new IllegalArgumentException("Nota e obrigatória");
        }
        return nota;
    }
    
    public LancamentoNotaId getId() {
        return id;
    }
    
    public AlunoId getAlunoId() {
        return alunoId;
    }
    
    public AvaliacaoId getAvaliacaoId() {
        return avaliacaoId;
    }
    
    public Nota getNota() {
        return nota;
    }
    
    public LancamentoNota alterarNota(Nota novaNota) {
        return new LancamentoNota(this.id, this.alunoId, this.avaliacaoId, novaNota);
    }
    
    public boolean isAprovada() {
        return nota.isAprovada();
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LancamentoNota that = (LancamentoNota) o;
        return Objects.equals(id, that.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return "LancamentoNota{id=" + id + ", alunoId=" + alunoId + ", avaliacaoId=" + avaliacaoId + ", nota=" + nota + "}";
    }
}
