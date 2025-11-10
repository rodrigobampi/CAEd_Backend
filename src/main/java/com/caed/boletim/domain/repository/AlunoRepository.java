package com.caed.boletim.domain.repository;

import com.caed.boletim.domain.model.Aluno;
import com.caed.boletim.domain.valueobject.AlunoId;
import com.caed.boletim.domain.valueobject.TurmaId;
import java.util.List;
import java.util.Optional;

public interface AlunoRepository {
    List<Aluno> buscarTodos();
    Optional<Aluno> buscarPorId(AlunoId id);
    List<Aluno> buscarPorTurmaOrdenadoPorNome(TurmaId turmaId);
    Aluno salvar(Aluno aluno);
    void remover(AlunoId id);
}
