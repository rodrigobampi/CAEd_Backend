package com.caed.boletim.infrastructure.persistence.entity;

import com.caed.boletim.domain.model.LancamentoNota;
import com.caed.boletim.domain.valueobject.LancamentoNotaId;
import com.caed.boletim.domain.valueobject.AlunoId;
import com.caed.boletim.domain.valueobject.AvaliacaoId;
import com.caed.boletim.domain.valueobject.Nota;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "lancamento_nota", 
       uniqueConstraints = @UniqueConstraint(columnNames = {"aluno_id", "avaliacao_id"}))
public class LancamentoNotaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "aluno_id", nullable = false)
    private Long alunoId;

    @Column(name = "avaliacao_id", nullable = false)
    private Long avaliacaoId;

    @Column(name = "nota", nullable = false, precision = 4, scale = 2)
    private BigDecimal nota;
    
    public LancamentoNotaEntity() {}
    
    public LancamentoNotaEntity(Long id, Long alunoId, Long avaliacaoId, BigDecimal nota) {
        this.id = id;
        this.alunoId = alunoId;
        this.avaliacaoId = avaliacaoId;
        this.nota = nota;
    }

    public static LancamentoNotaEntity fromDomain(LancamentoNota lancamentoNota) {
        return new LancamentoNotaEntity(
            lancamentoNota.getId() != null ? lancamentoNota.getId().getValor() : null,
            lancamentoNota.getAlunoId().getValor(),
            lancamentoNota.getAvaliacaoId().getValor(),
            lancamentoNota.getNota().getValor()
        );
    }

    public LancamentoNota toDomain() {
        return new LancamentoNota(
            id != null ? LancamentoNotaId.criar(id) : null,
            AlunoId.criar(alunoId),
            AvaliacaoId.criar(avaliacaoId),
            Nota.criar(nota)
        );
    }

    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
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
