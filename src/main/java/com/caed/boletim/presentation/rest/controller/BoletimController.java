package com.caed.boletim.presentation.rest.controller;

import com.caed.boletim.application.dto.*;
import com.caed.boletim.application.usecase.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/boletim")
@Tag(name = "Boletim de Notas", description = "Endpoints para gerenciamento de turmas, disciplinas e lançamento de notas.")
public class BoletimController {
    private final BuscarTurmasUseCase buscarTurmasUseCase;
    private final BuscarDisciplinasUseCase buscarDisciplinasUseCase;
    private final MontarBoletimUseCase montarBoletimUseCase;
    private final LancarNotasUseCase lancarNotasUseCase;

    public BoletimController(BuscarTurmasUseCase buscarTurmasUseCase,
                             BuscarDisciplinasUseCase buscarDisciplinasUseCase,
                             MontarBoletimUseCase montarBoletimUseCase,
                             LancarNotasUseCase lancarNotasUseCase) {
        this.buscarTurmasUseCase = buscarTurmasUseCase;
        this.buscarDisciplinasUseCase = buscarDisciplinasUseCase;
        this.montarBoletimUseCase = montarBoletimUseCase;
        this.lancarNotasUseCase = lancarNotasUseCase;
    }

    @GetMapping("/turmas")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Lista todas as turmas disponíveis.")
    public List<TurmaDTO> listarTurmas() {
        return buscarTurmasUseCase.executar();
    }

    @GetMapping("/disciplinas")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Lista todas as disciplinas disponíveis.")
    public List<DisciplinaDTO> listarDisciplinas() {
        return buscarDisciplinasUseCase.executar();
    }

    @GetMapping("/grid")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Monta o grid de notas para uma turma e disciplina selecionadas.")
    public BoletimDTO buscarGrid(
            @RequestParam Long turmaId,
            @RequestParam Long disciplinaId) {
        return montarBoletimUseCase.executar(turmaId, disciplinaId);
    }

    @PostMapping("/lancar-notas")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Salva/Atualiza em lote os lançamentos de notas para os alunos.")
    public void lancarNotas(@Valid @RequestBody List<LancamentoNotaRequest> lancamentos) {
        lancarNotasUseCase.executar(lancamentos);
    }
}
