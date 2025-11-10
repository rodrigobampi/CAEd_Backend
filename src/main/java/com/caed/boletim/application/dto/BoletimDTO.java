package com.caed.boletim.application.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class BoletimDTO {
    private final Long turmaId;
    private final String turmaNome;
    private final Long disciplinaId;
    private final String disciplinaNome;
    private final List<AvaliacaoDTO> avaliacoes;
    private final List<AlunoNotasDTO> alunos;
    
    public BoletimDTO(Long turmaId, String turmaNome, Long disciplinaId, String disciplinaNome,
                     List<AvaliacaoDTO> avaliacoes, List<AlunoNotasDTO> alunos) {
        this.turmaId = turmaId;
        this.turmaNome = turmaNome;
        this.disciplinaId = disciplinaId;
        this.disciplinaNome = disciplinaNome;
        this.avaliacoes = avaliacoes;
        this.alunos = alunos;
    }
    
    public Long getTurmaId() {
        return turmaId;
    }
    
    public String getTurmaNome() {
        return turmaNome;
    }
    
    public Long getDisciplinaId() {
        return disciplinaId;
    }
    
    public String getDisciplinaNome() {
        return disciplinaNome;
    }
    
    public List<AvaliacaoDTO> getAvaliacoes() {
        return avaliacoes;
    }
    
    public List<AlunoNotasDTO> getAlunos() {
        return alunos;
    }
    
    public static class AvaliacaoDTO {
        private final Long id;
        private final String nome;
        private final Integer peso;
        
        public AvaliacaoDTO(Long id, String nome, Integer peso) {
            this.id = id;
            this.nome = nome;
            this.peso = peso;
        }
        
        public Long getId() {
            return id;
        }
        
        public String getNome() {
            return nome;
        }
        
        public Integer getPeso() {
            return peso;
        }
    }
    
    public static class AlunoNotasDTO {
        private final Long alunoId;
        private final String alunoNome;
        private final BigDecimal mediaPonderada;
        private final String situacao;
        private final Map<Long, BigDecimal> notasPorAvaliacao;
        
        public AlunoNotasDTO(Long alunoId, String alunoNome, BigDecimal mediaPonderada, 
                           String situacao, Map<Long, BigDecimal> notasPorAvaliacao) {
            this.alunoId = alunoId;
            this.alunoNome = alunoNome;
            this.mediaPonderada = mediaPonderada;
            this.situacao = situacao;
            this.notasPorAvaliacao = notasPorAvaliacao;
        }
        
        public Long getAlunoId() {
            return alunoId;
        }
        
        public String getAlunoNome() {
            return alunoNome;
        }
        
        public BigDecimal getMediaPonderada() {
            return mediaPonderada;
        }
        
        public String getSituacao() {
            return situacao;
        }
        
        public Map<Long, BigDecimal> getNotasPorAvaliacao() {
            return notasPorAvaliacao;
        }
    }
}
