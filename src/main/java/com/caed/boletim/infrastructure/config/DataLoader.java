package com.caed.boletim.infrastructure.config;

import com.caed.boletim.domain.model.*;
import com.caed.boletim.domain.repository.*;
import com.caed.boletim.domain.valueobject.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {
    private final AlunoRepository alunoRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final TurmaRepository turmaRepository;
    private final AvaliacaoRepository avaliacaoRepository;
    private final LancamentoNotaRepository lancamentoNotaRepository;

    public DataLoader(AlunoRepository alunoRepository,
                     DisciplinaRepository disciplinaRepository,
                     TurmaRepository turmaRepository,
                     AvaliacaoRepository avaliacaoRepository,
                     LancamentoNotaRepository lancamentoNotaRepository) {
        this.alunoRepository = alunoRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.turmaRepository = turmaRepository;
        this.avaliacaoRepository = avaliacaoRepository;
        this.lancamentoNotaRepository = lancamentoNotaRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        // Turmas
        var turma1 = new Turma(TurmaId.criar(1L), "9º Ano - Turma A");
        var turma2 = new Turma(TurmaId.criar(2L), "10º Ano - Turma B");
        List<Turma> turmasSalvas = Arrays.asList(
            turmaRepository.salvar(turma1),
            turmaRepository.salvar(turma2)
        );
        var turmaA = turmasSalvas.get(0);
        var turmaB = turmasSalvas.get(1);

        // Disciplinas
        var disciplina1 = new Disciplina(DisciplinaId.criar(1L), "Matemática", turmaA.getId());
        var disciplina2 = new Disciplina(DisciplinaId.criar(2L), "Português", turmaA.getId());
        var disciplina3 = new Disciplina(DisciplinaId.criar(3L), "Física", turmaB.getId());
        List<Disciplina> disciplinasSalvas = Arrays.asList(
            disciplinaRepository.salvar(disciplina1),
            disciplinaRepository.salvar(disciplina2),
            disciplinaRepository.salvar(disciplina3)
        );
        var disciplinaMat = disciplinasSalvas.get(0);
        var disciplinaPort = disciplinasSalvas.get(1);

        // Alunos
        var aluno1 = new Aluno(AlunoId.criar(1L), "Ana Costa", turmaA.getId());
        var aluno2 = new Aluno(AlunoId.criar(2L), "Bruno Silva", turmaA.getId());
        var aluno3 = new Aluno(AlunoId.criar(3L), "Carlos Nogueira", turmaA.getId());
        var aluno4 = new Aluno(AlunoId.criar(4L), "Sofia Santos", turmaB.getId());
        List<Aluno> alunosSalvos = Arrays.asList(
            alunoRepository.salvar(aluno1),
            alunoRepository.salvar(aluno2),
            alunoRepository.salvar(aluno3),
            alunoRepository.salvar(aluno4)
        );
        var alunoAna = alunosSalvos.get(0);
        var alunoBruno = alunosSalvos.get(1);
        var alunoCarlos = alunosSalvos.get(2);

        // Avaliacoes
        var avaliacao1 = new Avaliacao(AvaliacaoId.criar(1L), "Prova 1", 5, disciplinaMat.getId());
        var avaliacao2 = new Avaliacao(AvaliacaoId.criar(2L), "Trabalho de Grupo", 3, disciplinaMat.getId());
        var avaliacao3 = new Avaliacao(AvaliacaoId.criar(3L), "Atividade Extra", 1, disciplinaMat.getId());
        var avaliacao4 = new Avaliacao(AvaliacaoId.criar(4L), "Redação", 4, disciplinaPort.getId());
        var avaliacao5 = new Avaliacao(AvaliacaoId.criar(5L), "Gramática", 2, disciplinaPort.getId());
        List<Avaliacao> avaliacoesSalvas = Arrays.asList(
            avaliacaoRepository.salvar(avaliacao1),
            avaliacaoRepository.salvar(avaliacao2),
            avaliacaoRepository.salvar(avaliacao3),
            avaliacaoRepository.salvar(avaliacao4),
            avaliacaoRepository.salvar(avaliacao5)
        );
        var avaliacaoP1 = avaliacoesSalvas.get(0);
        var avaliacaoTrab = avaliacoesSalvas.get(1);
        var avaliacaoAtiv = avaliacoesSalvas.get(2);

        // Lancamentos de Nota
        var lancamento1 = new LancamentoNota(null, alunoAna.getId(), avaliacaoP1.getId(), Nota.criar(8.5));
        var lancamento2 = new LancamentoNota(null, alunoAna.getId(), avaliacaoTrab.getId(), Nota.criar(7.0));
        var lancamento3 = new LancamentoNota(null, alunoBruno.getId(), avaliacaoP1.getId(), Nota.criar(5.0));
        var lancamento4 = new LancamentoNota(null, alunoCarlos.getId(), avaliacaoAtiv.getId(), Nota.criar(10.0));
        lancamentoNotaRepository.salvarTodos(Arrays.asList(lancamento1, lancamento2, lancamento3, lancamento4));

        System.out.println("Dados iniciais populados no H2 com Clean Architecture!");
        System.out.println("Projeto CAEd_Backend rodando perfeitamente!");
    }
}
