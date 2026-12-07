package br.pucminas.matriculas.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

/** Currículo de um curso para um semestre; suas disciplinas são as DisciplinaOfertada com o mesmo curriculoId. */
@Document(collection = "curriculos")
@CompoundIndex(def = "{'cursoId': 1, 'semestre': 1}", unique = true)
public class Curriculo {

    @Id
    private String id;
    private String cursoId;
    private String semestre;
    private PeriodoMatricula periodo;

    public Curriculo() {
    }

    public Curriculo(String cursoId, String semestre, PeriodoMatricula periodo) {
        this.cursoId = cursoId;
        this.semestre = semestre;
        this.periodo = periodo;
    }

    public void encerrarPeriodo() {
        this.periodo.encerrar();
    }

    public String getId() { return id; }
    public String getCursoId() { return cursoId; }
    public String getSemestre() { return semestre; }
    public PeriodoMatricula getPeriodo() { return periodo; }
    public void setPeriodo(PeriodoMatricula periodo) { this.periodo = periodo; }
}
