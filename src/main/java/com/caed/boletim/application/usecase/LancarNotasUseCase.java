package com.caed.boletim.application.usecase;

import java.util.Optional;
import com.caed.boletim.application.dto.LancamentoNotaRequest;
import com.caed.boletim.domain.model.*;
import com.caed.boletim.domain.repository.AlunoRepository;
import com.caed.boletim.domain.repository.AvaliacaoRepository;
import com.caed.boletim.domain.repository.LancamentoNotaRepository;
import com.caed.boletim.domain.exception.EntityNotFoundException;
import com.caed.boletim.domain.valueobject.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class LancarNotasUseCase {
    private final AlunoRepository alunoRepository;
    private final AvaliacaoRepository avaliacaoRepository;
    private final LancamentoNotaRepository lancamentoNotaRepository;

    public LancarNotasUseCase(AlunoRepository alunoRepository,
                             AvaliacaoRepository avaliacaoRepository,
                             LancamentoNotaRepository lancamentoNotaRepository) {
        this.alunoRepository = alunoRepository;
        this.avaliacaoRepository = avaliacaoRepository;
        this.lancamentoNotaRepository = lancamentoNotaRepository;
    }

    public void executar(List<LancamentoNotaRequest> requests) {
        List<LancamentoNota> lancamentosParaSalvar = new ArrayList<>();

        for (LancamentoNotaRequest request : requests) {
            Aluno aluno = alunoRepository.buscarPorId(AlunoId.criar(request.getAlunoId()))
                    .orElseThrow(() -> new EntityNotFoundException("Aluno", request.getAlunoId()));

            Avaliacao avaliacao = avaliacaoRepository.buscarPorId(AvaliacaoId.criar(request.getAvaliacaoId()))
                    .orElseThrow(() -> new EntityNotFoundException("Avaliacao", request.getAvaliacaoId()));

            Nota nota = Nota.criar(request.getNota());

            Optional<LancamentoNota> lancamentoExistente = lancamentoNotaRepository
                    .buscarPorAlunoEAvaliacao(AlunoId.criar(request.getAlunoId()), AvaliacaoId.criar(request.getAvaliacaoId()));

            LancamentoNota lancamento;
            if (lancamentoExistente.isPresent()) {
                lancamento = lancamentoExistente.get().alterarNota(nota);
            } else {
                lancamento = new LancamentoNota(null, aluno.getId(), avaliacao.getId(), nota);
            }
            
            lancamentosParaSalvar.add(lancamento);
        }

        lancamentoNotaRepository.salvarTodos(lancamentosParaSalvar);
    }
}
