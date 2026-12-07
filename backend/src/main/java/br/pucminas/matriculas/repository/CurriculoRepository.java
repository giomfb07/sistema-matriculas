package br.pucminas.matriculas.repository;

import br.pucminas.matriculas.model.Curriculo;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface CurriculoRepository extends MongoRepository<Curriculo, String> {

    /** O currículo mais recente (os ids do MongoDB crescem com o tempo). */
    Optional<Curriculo> findFirstByOrderByIdDesc();

    List<Curriculo> findAllByOrderByIdDesc();

    boolean existsByCursoIdAndSemestre(String cursoId, String semestre);
}
