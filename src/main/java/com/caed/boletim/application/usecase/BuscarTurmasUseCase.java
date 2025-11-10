package com.caed.boletim.application.usecase;

import com.caed.boletim.application.dto.TurmaDTO;
import com.caed.boletim.domain.repository.TurmaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class BuscarTurmasUseCase {
    private final TurmaRepository turmaRepository;

    public BuscarTurmasUseCase(TurmaRepository turmaRepository) {
        this.turmaRepository = turmaRepository;
    }

    public List<TurmaDTO> executar() {
        return turmaRepository.buscarTodosOrdenadosPorNome().stream()
                .map(turma -> new TurmaDTO(turma.getId().getValor(), turma.getNome()))
                .collect(Collectors.toList());
    }
}
