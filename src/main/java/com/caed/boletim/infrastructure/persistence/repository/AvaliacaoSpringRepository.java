package com.caed.boletim.infrastructure.persistence.repository;

import com.caed.boletim.infrastructure.persistence.entity.AvaliacaoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AvaliacaoSpringRepository extends JpaRepository<AvaliacaoEntity, Long> {
    List<AvaliacaoEntity> findByDisciplinaIdOrderByPesoDesc(Long disciplinaId);
}
