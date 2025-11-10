package com.caed.boletim.infrastructure.persistence.repository;

import com.caed.boletim.infrastructure.persistence.entity.AlunoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlunoSpringRepository extends JpaRepository<AlunoEntity, Long> {
    List<AlunoEntity> findByTurmaIdOrderByNomeAsc(Long turmaId);
}
