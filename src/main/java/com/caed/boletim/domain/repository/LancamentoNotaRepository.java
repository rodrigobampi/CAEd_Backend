package com.caed.boletim.domain.repository;

import com.caed.boletim.domain.model.LancamentoNota;
import com.caed.boletim.domain.valueobject.LancamentoNotaId;
import com.caed.boletim.domain.valueobject.AlunoId;
import com.caed.boletim.domain.valueobject.AvaliacaoId;
import java.util.List;
import java.util.Optional;

public interface LancamentoNotaRepository {
    List<LancamentoNota> buscarTodos();
    Optional<LancamentoNota> buscarPorId(LancamentoNotaId id);
    List<LancamentoNota> buscarPorAluno(AlunoId alunoId);
    Optional<LancamentoNota> buscarPorAlunoEAvaliacao(AlunoId alunoId, AvaliacaoId avaliacaoId);
    LancamentoNota salvar(LancamentoNota lancamentoNota);
    List<LancamentoNota> salvarTodos(List<LancamentoNota> lancamentos);
    void remover(LancamentoNotaId id);
}
