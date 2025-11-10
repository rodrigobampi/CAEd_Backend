package com.caed.boletim.domain.repository;

import com.caed.boletim.domain.model.Disciplina;
import com.caed.boletim.domain.valueobject.DisciplinaId;
import com.caed.boletim.domain.valueobject.TurmaId;
import java.util.List;
import java.util.Optional;

public interface DisciplinaRepository {
    List<Disciplina> buscarTodos();
    Optional<Disciplina> buscarPorId(DisciplinaId id);
    List<Disciplina> buscarTodosOrdenadosPorNome();
    List<Disciplina> buscarPorTurma(TurmaId turmaId);
    Disciplina salvar(Disciplina disciplina);
    void remover(DisciplinaId id);
}
