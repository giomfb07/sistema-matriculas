package br.pucminas.matriculas.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

/** Inscrição de um aluno em uma disciplina ofertada. */
@Document(collection = "matriculas")
@CompoundIndex(def = "{'alunoId': 1, 'ofertaId': 1}", unique = true)
public class Matricula {

    @Id
    private String id;
    private String alunoId;
    private String ofertaId;
    private String curriculoId;

    public Matricula() {
    }

    public Matricula(String alunoId, String ofertaId, String curriculoId) {
        this.alunoId = alunoId;
        this.ofertaId = ofertaId;
        this.curriculoId = curriculoId;
    }

    public String getId() { return id; }
    public String getAlunoId() { return alunoId; }
    public String getOfertaId() { return ofertaId; }
    public String getCurriculoId() { return curriculoId; }
}
