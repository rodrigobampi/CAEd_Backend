package com.caed.boletim.infrastructure.persistence.adapter;

import com.caed.boletim.domain.model.Avaliacao;
import com.caed.boletim.domain.repository.AvaliacaoRepository;
import com.caed.boletim.domain.valueobject.AvaliacaoId;
import com.caed.boletim.domain.valueobject.DisciplinaId;
import com.caed.boletim.infrastructure.persistence.entity.AvaliacaoEntity;
import com.caed.boletim.infrastructure.persistence.repository.AvaliacaoSpringRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class AvaliacaoRepositoryAdapter implements AvaliacaoRepository {
    private final AvaliacaoSpringRepository avaliacaoSpringRepository;

    public AvaliacaoRepositoryAdapter(AvaliacaoSpringRepository avaliacaoSpringRepository) {
        this.avaliacaoSpringRepository = avaliacaoSpringRepository;
    }

    @Override
    public List<Avaliacao> buscarTodos() {
        return avaliacaoSpringRepository.findAll().stream()
                .map(AvaliacaoEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Avaliacao> buscarPorId(AvaliacaoId id) {
        return avaliacaoSpringRepository.findById(id.getValor())
                .map(AvaliacaoEntity::toDomain);
    }

    @Override
    public List<Avaliacao> buscarPorDisciplinaOrdenadoPorPesoDesc(DisciplinaId disciplinaId) {
        return avaliacaoSpringRepository.findByDisciplinaIdOrderByPesoDesc(disciplinaId.getValor()).stream()
                .map(AvaliacaoEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Avaliacao salvar(Avaliacao avaliacao) {
        AvaliacaoEntity entity = AvaliacaoEntity.fromDomain(avaliacao);
        AvaliacaoEntity savedEntity = avaliacaoSpringRepository.save(entity);
        return savedEntity.toDomain();
    }

    @Override
    public void remover(AvaliacaoId id) {
        avaliacaoSpringRepository.deleteById(id.getValor());
    }
}
