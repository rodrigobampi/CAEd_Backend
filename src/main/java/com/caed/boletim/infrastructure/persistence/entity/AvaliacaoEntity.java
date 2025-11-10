package com.caed.boletim.infrastructure.persistence.entity;

import com.caed.boletim.domain.model.Avaliacao;
import com.caed.boletim.domain.valueobject.AvaliacaoId;
import com.caed.boletim.domain.valueobject.DisciplinaId;
import jakarta.persistence.*;

@Entity
@Table(name = "avaliacao")
public class AvaliacaoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", nullable = false, length = 100)
    private String nome;

    @Column(name = "peso", nullable = false)
    private Integer peso;

    @Column(name = "disciplina_id", nullable = false)
    private Long disciplinaId;
    
    public AvaliacaoEntity() {}
    
    public AvaliacaoEntity(Long id, String nome, Integer peso, Long disciplinaId) {
        this.id = id;
        this.nome = nome;
        this.peso = peso;
        this.disciplinaId = disciplinaId;
    }

    public static AvaliacaoEntity fromDomain(Avaliacao avaliacao) {
        return new AvaliacaoEntity(
            avaliacao.getId() != null ? avaliacao.getId().getValor() : null,
            avaliacao.getNome(),
            avaliacao.getPeso(),
            avaliacao.getDisciplinaId().getValor()
        );
    }

    public Avaliacao toDomain() {
        return new Avaliacao(AvaliacaoId.criar(id), nome, peso, DisciplinaId.criar(disciplinaId));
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
    
    public Integer getPeso() {
        return peso;
    }
    
    public void setPeso(Integer peso) {
        this.peso = peso;
    }
    
    public Long getDisciplinaId() {
        return disciplinaId;
    }
    
    public void setDisciplinaId(Long disciplinaId) {
        this.disciplinaId = disciplinaId;
    }
}
