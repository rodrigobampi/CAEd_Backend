package com.caed.boletim.infrastructure.persistence.adapter;

import com.caed.boletim.domain.model.Turma;
import com.caed.boletim.domain.repository.TurmaRepository;
import com.caed.boletim.domain.valueobject.TurmaId;
import com.caed.boletim.infrastructure.persistence.entity.TurmaEntity;
import com.caed.boletim.infrastructure.persistence.repository.TurmaSpringRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class TurmaRepositoryAdapter implements TurmaRepository {
    private final TurmaSpringRepository turmaSpringRepository;

    public TurmaRepositoryAdapter(TurmaSpringRepository turmaSpringRepository) {
        this.turmaSpringRepository = turmaSpringRepository;
    }

    @Override
    public List<Turma> buscarTodos() {
        return turmaSpringRepository.findAll().stream()
                .map(TurmaEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Turma> buscarPorId(TurmaId id) {
        return turmaSpringRepository.findById(id.getValor())
                .map(TurmaEntity::toDomain);
    }

    @Override
    public List<Turma> buscarTodosOrdenadosPorNome() {
        return turmaSpringRepository.findAllByOrderByNomeAsc().stream()
                .map(TurmaEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Turma salvar(Turma turma) {
        TurmaEntity entity = TurmaEntity.fromDomain(turma);
        TurmaEntity savedEntity = turmaSpringRepository.save(entity);
        return savedEntity.toDomain();
    }

    @Override
    public void remover(TurmaId id) {
        turmaSpringRepository.deleteById(id.getValor());
    }
}
