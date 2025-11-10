package com.caed.boletim.application.usecase;

import com.caed.boletim.application.dto.BoletimDTO;
import com.caed.boletim.domain.model.*;
import com.caed.boletim.domain.repository.*;
import com.caed.boletim.domain.service.CalculadoraMediaService;
import com.caed.boletim.domain.exception.EntityNotFoundException;
import com.caed.boletim.domain.valueobject.TurmaId;
import com.caed.boletim.domain.valueobject.DisciplinaId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class MontarBoletimUseCase {
    private final TurmaRepository turmaRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final AlunoRepository alunoRepository;
    private final AvaliacaoRepository avaliacaoRepository;
    private final LancamentoNotaRepository lancamentoNotaRepository;
    private final CalculadoraMediaService calculadoraMediaService;

    public MontarBoletimUseCase(TurmaRepository turmaRepository,
                               DisciplinaRepository disciplinaRepository,
                               AlunoRepository alunoRepository,
                               AvaliacaoRepository avaliacaoRepository,
                               LancamentoNotaRepository lancamentoNotaRepository,
                               CalculadoraMediaService calculadoraMediaService) {
        this.turmaRepository = turmaRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.alunoRepository = alunoRepository;
        this.avaliacaoRepository = avaliacaoRepository;
        this.lancamentoNotaRepository = lancamentoNotaRepository;
        this.calculadoraMediaService = calculadoraMediaService;
    }

    public BoletimDTO executar(Long turmaId, Long disciplinaId) {
        Turma turma = turmaRepository.buscarPorId(TurmaId.criar(turmaId))
                .orElseThrow(() -> new EntityNotFoundException("Turma", turmaId));

        Disciplina disciplina = disciplinaRepository.buscarPorId(DisciplinaId.criar(disciplinaId))
                .orElseThrow(() -> new EntityNotFoundException("Disciplina", disciplinaId));

        List<Avaliacao> avaliacoes = avaliacaoRepository.buscarPorDisciplinaOrdenadoPorPesoDesc(DisciplinaId.criar(disciplinaId));
        List<Aluno> alunos = alunoRepository.buscarPorTurmaOrdenadoPorNome(TurmaId.criar(turmaId));

        List<BoletimDTO.AvaliacaoDTO> avaliacoesDTO = avaliacoes.stream()
                .map(av -> new BoletimDTO.AvaliacaoDTO(
                    av.getId().getValor(),
                    av.getNome(),
                    av.getPeso()
                ))
                .collect(Collectors.toList());

        List<BoletimDTO.AlunoNotasDTO> alunosNotasDTO = alunos.stream()
                .map(aluno -> criarAlunoNotasDTO(aluno, avaliacoes))
                .collect(Collectors.toList());

        return new BoletimDTO(
            turma.getId().getValor(),
            turma.getNome(),
            disciplina.getId().getValor(),
            disciplina.getNome(),
            avaliacoesDTO,
            alunosNotasDTO
        );
    }

    private BoletimDTO.AlunoNotasDTO criarAlunoNotasDTO(Aluno aluno, List<Avaliacao> avaliacoes) {
        List<LancamentoNota> notasAluno = lancamentoNotaRepository.buscarPorAluno(aluno.getId());
        
        Map<Long, BigDecimal> notasPorAvaliacao = notasAluno.stream()
                .filter(nota -> avaliacoes.stream().anyMatch(av -> av.getId().equals(nota.getAvaliacaoId())))
                .collect(Collectors.toMap(
                    nota -> nota.getAvaliacaoId().getValor(),
                    nota -> nota.getNota().getValor()
                ));

        List<LancamentoNota> notasFiltradas = notasAluno.stream()
                .filter(nota -> avaliacoes.stream().anyMatch(av -> av.getId().equals(nota.getAvaliacaoId())))
                .collect(Collectors.toList());

        BigDecimal mediaPonderada = calculadoraMediaService.calcularMediaPonderada(notasFiltradas, avaliacoes);
        String situacao = calculadoraMediaService.calcularSituacao(mediaPonderada);

        return new BoletimDTO.AlunoNotasDTO(
            aluno.getId().getValor(),
            aluno.getNome(),
            mediaPonderada,
            situacao,
            notasPorAvaliacao
        );
    }
}
