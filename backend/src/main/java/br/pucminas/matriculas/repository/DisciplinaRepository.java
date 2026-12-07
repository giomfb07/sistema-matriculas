package br.pucminas.matriculas.repository;

import br.pucminas.matriculas.model.Disciplina;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface DisciplinaRepository extends MongoRepository<Disciplina, String> {

    List<Disciplina> findAllByOrderByNomeAsc();
}
