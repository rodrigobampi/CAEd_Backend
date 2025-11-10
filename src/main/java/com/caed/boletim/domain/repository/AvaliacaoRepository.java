package com.caed.boletim.domain.repository;

import com.caed.boletim.domain.model.Avaliacao;
import com.caed.boletim.domain.valueobject.AvaliacaoId;
import com.caed.boletim.domain.valueobject.DisciplinaId;
import java.util.List;
import java.util.Optional;

public interface AvaliacaoRepository {
    List<Avaliacao> buscarTodos();
    Optional<Avaliacao> buscarPorId(AvaliacaoId id);
    List<Avaliacao> buscarPorDisciplinaOrdenadoPorPesoDesc(DisciplinaId disciplinaId);
    Avaliacao salvar(Avaliacao avaliacao);
    void remover(AvaliacaoId id);
}
