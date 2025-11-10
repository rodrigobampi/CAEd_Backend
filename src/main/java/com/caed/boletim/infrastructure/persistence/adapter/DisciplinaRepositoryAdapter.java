package com.caed.boletim.infrastructure.persistence.adapter;

import com.caed.boletim.domain.model.Disciplina;
import com.caed.boletim.domain.repository.DisciplinaRepository;
import com.caed.boletim.domain.valueobject.DisciplinaId;
import com.caed.boletim.domain.valueobject.TurmaId;
import com.caed.boletim.infrastructure.persistence.entity.DisciplinaEntity;
import com.caed.boletim.infrastructure.persistence.repository.DisciplinaSpringRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class DisciplinaRepositoryAdapter implements DisciplinaRepository {
    private final DisciplinaSpringRepository disciplinaSpringRepository;

    public DisciplinaRepositoryAdapter(DisciplinaSpringRepository disciplinaSpringRepository) {
        this.disciplinaSpringRepository = disciplinaSpringRepository;
    }

    @Override
    public List<Disciplina> buscarTodos() {
        return disciplinaSpringRepository.findAll().stream()
                .map(DisciplinaEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Disciplina> buscarPorId(DisciplinaId id) {
        return disciplinaSpringRepository.findById(id.getValor())
                .map(DisciplinaEntity::toDomain);
    }

    @Override
    public List<Disciplina> buscarTodosOrdenadosPorNome() {
        return disciplinaSpringRepository.findAllByOrderByNomeAsc().stream()
                .map(DisciplinaEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Disciplina> buscarPorTurma(TurmaId turmaId) {
        return disciplinaSpringRepository.findByTurmaId(turmaId.getValor()).stream()
                .map(DisciplinaEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Disciplina salvar(Disciplina disciplina) {
        DisciplinaEntity entity = DisciplinaEntity.fromDomain(disciplina);
        DisciplinaEntity savedEntity = disciplinaSpringRepository.save(entity);
        return savedEntity.toDomain();
    }

    @Override
    public void remover(DisciplinaId id) {
        disciplinaSpringRepository.deleteById(id.getValor());
    }
}
