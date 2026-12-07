package br.pucminas.matriculas.repository;

import br.pucminas.matriculas.model.Matricula;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface MatriculaRepository extends MongoRepository<Matricula, String> {

    List<Matricula> findByAlunoIdAndCurriculoId(String alunoId, String curriculoId);

    Optional<Matricula> findByAlunoIdAndOfertaId(String alunoId, String ofertaId);

    List<Matricula> findByOfertaId(String ofertaId);

    void deleteByAlunoIdAndOfertaId(String alunoId, String ofertaId);

    boolean existsByAlunoId(String alunoId);
}
