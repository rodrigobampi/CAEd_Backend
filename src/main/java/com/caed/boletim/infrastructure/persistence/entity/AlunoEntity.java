package com.caed.boletim.infrastructure.persistence.entity;

import com.caed.boletim.domain.model.Aluno;
import com.caed.boletim.domain.valueobject.AlunoId;
import com.caed.boletim.domain.valueobject.TurmaId;
import jakarta.persistence.*;

@Entity
@Table(name = "aluno")
public class AlunoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", nullable = false, length = 100)
    private String nome;

    @Column(name = "turma_id", nullable = false)
    private Long turmaId;
    
    public AlunoEntity() {}
    
    public AlunoEntity(Long id, String nome, Long turmaId) {
        this.id = id;
        this.nome = nome;
        this.turmaId = turmaId;
    }

    public static AlunoEntity fromDomain(Aluno aluno) {
        return new AlunoEntity(
            aluno.getId() != null ? aluno.getId().getValor() : null,
            aluno.getNome(),
            aluno.getTurmaId().getValor()
        );
    }

    public Aluno toDomain() {
        return new Aluno(AlunoId.criar(id), nome, TurmaId.criar(turmaId));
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
