package com.caed.boletim.infrastructure.persistence.adapter;

import com.caed.boletim.domain.model.Aluno;
import com.caed.boletim.domain.repository.AlunoRepository;
import com.caed.boletim.domain.valueobject.AlunoId;
import com.caed.boletim.domain.valueobject.TurmaId;
import com.caed.boletim.infrastructure.persistence.entity.AlunoEntity;
import com.caed.boletim.infrastructure.persistence.repository.AlunoSpringRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class AlunoRepositoryAdapter implements AlunoRepository {
    private final AlunoSpringRepository alunoSpringRepository;

    public AlunoRepositoryAdapter(AlunoSpringRepository alunoSpringRepository) {
        this.alunoSpringRepository = alunoSpringRepository;
    }

    @Override
    public List<Aluno> buscarTodos() {
        return alunoSpringRepository.findAll().stream()
                .map(AlunoEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Aluno> buscarPorId(AlunoId id) {
        return alunoSpringRepository.findById(id.getValor())
                .map(AlunoEntity::toDomain);
    }

    @Override
    public List<Aluno> buscarPorTurmaOrdenadoPorNome(TurmaId turmaId) {
        return alunoSpringRepository.findByTurmaIdOrderByNomeAsc(turmaId.getValor()).stream()
                .map(AlunoEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Aluno salvar(Aluno aluno) {
        AlunoEntity entity = AlunoEntity.fromDomain(aluno);
        AlunoEntity savedEntity = alunoSpringRepository.save(entity);
        return savedEntity.toDomain();
    }

    @Override
    public void remover(AlunoId id) {
        alunoSpringRepository.deleteById(id.getValor());
    }
}
