package br.pucminas.matriculas.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Disciplina ofertada em um currículo (semestre), com tipo, professor e número de inscritos.
 * A situação só é definida quando o período de matrículas termina (null = aguardando).
 */
@Document(collection = "disciplinas_ofertadas")
public class DisciplinaOfertada {

    @Id
    private String id;
    private String curriculoId;
    private String disciplinaId;
    private String professorId;
    private TipoDisciplina tipo;
    private SituacaoDisciplina situacao;
    private int inscritos;

    public DisciplinaOfertada() {
    }

    public DisciplinaOfertada(String curriculoId, String disciplinaId, String professorId, TipoDisciplina tipo) {
        this.curriculoId = curriculoId;
        this.disciplinaId = disciplinaId;
        this.professorId = professorId;
        this.tipo = tipo;
    }

    /** Ao atingir 60 inscritos as matrículas na disciplina são encerradas. */
    public boolean estaLotada() {
        return inscritos >= RegrasMatricula.MAX_ALUNOS;
    }

    /** Fica ativa com pelo menos 3 inscritos; caso contrário é cancelada. */
    public void aplicarRegraFimPeriodo() {
        this.situacao = inscritos >= RegrasMatricula.MIN_ALUNOS
                ? SituacaoDisciplina.ATIVA
                : SituacaoDisciplina.CANCELADA;
    }

    public String getId() { return id; }
    public String getCurriculoId() { return curriculoId; }
    public String getDisciplinaId() { return disciplinaId; }
    public String getProfessorId() { return professorId; }
    public TipoDisciplina getTipo() { return tipo; }
    public SituacaoDisciplina getSituacao() { return situacao; }
    public int getInscritos() { return inscritos; }
    public void setInscritos(int inscritos) { this.inscritos = inscritos; }
}
