package com.caed.boletim.infrastructure.persistence.entity;

import com.caed.boletim.domain.model.Turma;
import com.caed.boletim.domain.valueobject.TurmaId;
import jakarta.persistence.*;

@Entity
@Table(name = "turma")
public class TurmaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", nullable = false, length = 100)
    private String nome;
    
    public TurmaEntity() {}
    
    public TurmaEntity(Long id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public static TurmaEntity fromDomain(Turma turma) {
        return new TurmaEntity(
            turma.getId() != null ? turma.getId().getValor() : null,
            turma.getNome()
        );
    }

    public Turma toDomain() {
        return new Turma(TurmaId.criar(id), nome);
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
}
