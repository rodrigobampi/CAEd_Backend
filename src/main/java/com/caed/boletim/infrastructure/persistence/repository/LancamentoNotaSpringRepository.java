package com.caed.boletim.infrastructure.persistence.repository;

import com.caed.boletim.infrastructure.persistence.entity.LancamentoNotaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LancamentoNotaSpringRepository extends JpaRepository<LancamentoNotaEntity, Long> {
    List<LancamentoNotaEntity> findByAlunoId(Long alunoId);
    LancamentoNotaEntity findByAlunoIdAndAvaliacaoId(Long alunoId, Long avaliacaoId);
}
