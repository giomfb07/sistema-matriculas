package br.pucminas.matriculas.model;

import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "usuarios")
public class Aluno extends Usuario {

    public Aluno() {
        super(Perfil.ALUNO);
    }
}
