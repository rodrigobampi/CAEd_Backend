package com.caed.boletim.infrastructure.persistence.adapter;

import com.caed.boletim.domain.model.LancamentoNota;
import com.caed.boletim.domain.repository.LancamentoNotaRepository;
import com.caed.boletim.domain.valueobject.LancamentoNotaId;
import com.caed.boletim.domain.valueobject.AlunoId;
import com.caed.boletim.domain.valueobject.AvaliacaoId;
import com.caed.boletim.infrastructure.persistence.entity.LancamentoNotaEntity;
import com.caed.boletim.infrastructure.persistence.repository.LancamentoNotaSpringRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class LancamentoNotaRepositoryAdapter implements LancamentoNotaRepository {
    private final LancamentoNotaSpringRepository lancamentoNotaSpringRepository;

    public LancamentoNotaRepositoryAdapter(LancamentoNotaSpringRepository lancamentoNotaSpringRepository) {
        this.lancamentoNotaSpringRepository = lancamentoNotaSpringRepository;
    }

    @Override
    public List<LancamentoNota> buscarTodos() {
        return lancamentoNotaSpringRepository.findAll().stream()
                .map(LancamentoNotaEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<LancamentoNota> buscarPorId(LancamentoNotaId id) {
        return lancamentoNotaSpringRepository.findById(id.getValor())
                .map(LancamentoNotaEntity::toDomain);
    }

    @Override
    public List<LancamentoNota> buscarPorAluno(AlunoId alunoId) {
        return lancamentoNotaSpringRepository.findByAlunoId(alunoId.getValor()).stream()
                .map(LancamentoNotaEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<LancamentoNota> buscarPorAlunoEAvaliacao(AlunoId alunoId, AvaliacaoId avaliacaoId) {
        LancamentoNotaEntity entity = lancamentoNotaSpringRepository.findByAlunoIdAndAvaliacaoId(
                alunoId.getValor(), avaliacaoId.getValor());
        return Optional.ofNullable(entity != null ? entity.toDomain() : null);
    }

    @Override
    public LancamentoNota salvar(LancamentoNota lancamentoNota) {
        LancamentoNotaEntity entity = LancamentoNotaEntity.fromDomain(lancamentoNota);
        LancamentoNotaEntity savedEntity = lancamentoNotaSpringRepository.save(entity);
        return savedEntity.toDomain();
    }

    @Override
    public List<LancamentoNota> salvarTodos(List<LancamentoNota> lancamentos) {
        List<LancamentoNotaEntity> entities = lancamentos.stream()
                .map(LancamentoNotaEntity::fromDomain)
                .collect(Collectors.toList());
        List<LancamentoNotaEntity> savedEntities = lancamentoNotaSpringRepository.saveAll(entities);
        return savedEntities.stream()
                .map(LancamentoNotaEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void remover(LancamentoNotaId id) {
        lancamentoNotaSpringRepository.deleteById(id.getValor());
    }
}
