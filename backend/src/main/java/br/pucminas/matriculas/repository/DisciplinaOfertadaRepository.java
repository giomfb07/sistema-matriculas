package br.pucminas.matriculas.repository;

import br.pucminas.matriculas.model.DisciplinaOfertada;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface DisciplinaOfertadaRepository extends MongoRepository<DisciplinaOfertada, String> {

    List<DisciplinaOfertada> findByCurriculoId(String curriculoId);

    boolean existsByDisciplinaId(String disciplinaId);

    boolean existsByProfessorId(String professorId);
}
