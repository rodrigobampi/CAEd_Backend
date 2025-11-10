package com.caed.boletim.infrastructure.persistence.entity;

import com.caed.boletim.domain.model.Disciplina;
import com.caed.boletim.domain.valueobject.DisciplinaId;
import com.caed.boletim.domain.valueobject.TurmaId;
import jakarta.persistence.*;

@Entity
@Table(name = "disciplina")
public class DisciplinaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", nullable = false, length = 100)
    private String nome;

    @Column(name = "turma_id", nullable = false)
    private Long turmaId;
    
    public DisciplinaEntity() {}
    
    public DisciplinaEntity(Long id, String nome, Long turmaId) {
        this.id = id;
        this.nome = nome;
        this.turmaId = turmaId;
    }

    public static DisciplinaEntity fromDomain(Disciplina disciplina) {
        return new DisciplinaEntity(
            disciplina.getId() != null ? disciplina.getId().getValor() : null,
            disciplina.getNome(),
            disciplina.getTurmaId().getValor()
        );
    }

    public Disciplina toDomain() {
        return new Disciplina(DisciplinaId.criar(id), nome, TurmaId.criar(turmaId));
    }

    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public Long getTurmaId() {
        return turmaId;
    }
    
    public void setTurmaId(Long turmaId) {
        this.turmaId = turmaId;
    }
}
