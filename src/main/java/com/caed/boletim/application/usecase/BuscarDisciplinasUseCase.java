package com.caed.boletim.application.usecase;

import com.caed.boletim.application.dto.DisciplinaDTO;
import com.caed.boletim.domain.repository.DisciplinaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class BuscarDisciplinasUseCase {
    private final DisciplinaRepository disciplinaRepository;

    public BuscarDisciplinasUseCase(DisciplinaRepository disciplinaRepository) {
        this.disciplinaRepository = disciplinaRepository;
    }

    public List<DisciplinaDTO> executar() {
        return disciplinaRepository.buscarTodosOrdenadosPorNome().stream()
                .map(disciplina -> new DisciplinaDTO(
                    disciplina.getId().getValor(), 
                    disciplina.getNome(),
                    disciplina.getTurmaId().getValor()
                ))
                .collect(Collectors.toList());
    }
}
