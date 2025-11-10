package com.caed.boletim.infrastructure.persistence.repository;

import com.caed.boletim.infrastructure.persistence.entity.DisciplinaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DisciplinaSpringRepository extends JpaRepository<DisciplinaEntity, Long> {
    List<DisciplinaEntity> findAllByOrderByNomeAsc();
    List<DisciplinaEntity> findByTurmaId(Long turmaId);
}
