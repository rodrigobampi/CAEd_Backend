package com.caed.boletim.domain.repository;

import com.caed.boletim.domain.model.Turma;
import com.caed.boletim.domain.valueobject.TurmaId;
import java.util.List;
import java.util.Optional;

public interface TurmaRepository {
    List<Turma> buscarTodos();
    Optional<Turma> buscarPorId(TurmaId id);
    List<Turma> buscarTodosOrdenadosPorNome();
    Turma salvar(Turma turma);
    void remover(TurmaId id);
}
