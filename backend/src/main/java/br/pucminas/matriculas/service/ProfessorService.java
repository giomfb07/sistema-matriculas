package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.Dtos.AlunoInscrito;
import br.pucminas.matriculas.dto.Dtos.CurriculoView;
import br.pucminas.matriculas.exception.ApiException;
import br.pucminas.matriculas.model.Curriculo;
import br.pucminas.matriculas.model.DisciplinaOfertada;
import br.pucminas.matriculas.model.Matricula;
import br.pucminas.matriculas.model.Usuario;
import br.pucminas.matriculas.repository.DisciplinaOfertadaRepository;
import br.pucminas.matriculas.repository.MatriculaRepository;
import br.pucminas.matriculas.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Set;

/** Os professores consultam os alunos matriculados em cada uma de suas disciplinas. */
@Service
public class ProfessorService {

    private final CurriculoService curriculoService;
    private final DisciplinaOfertadaRepository ofertas;
    private final MatriculaRepository matriculas;
    private final UsuarioRepository usuarios;

    public ProfessorService(CurriculoService curriculoService,
                            DisciplinaOfertadaRepository ofertas,
                            MatriculaRepository matriculas,
                            UsuarioRepository usuarios) {
        this.curriculoService = curriculoService;
        this.ofertas = ofertas;
        this.matriculas = matriculas;
        this.usuarios = usuarios;
    }

    /** Currículo atual contendo apenas as disciplinas do professor. */
    public CurriculoView minhasDisciplinas(String professorId) {
        Curriculo curriculo = curriculoService.atual();
        return curriculoService.visao(curriculo, Set.of(), professorId);
    }

    public List<AlunoInscrito> alunosMatriculados(String professorId, String ofertaId) {
        DisciplinaOfertada oferta = ofertas.findById(ofertaId)
                .orElseThrow(() -> ApiException.naoEncontrado("Disciplina não encontrada."));
        if (!professorId.equals(oferta.getProfessorId())) {
            throw ApiException.proibido("Você não ministra esta disciplina.");
        }

        List<String> alunoIds = matriculas.findByOfertaId(ofertaId).stream().map(Matricula::getAlunoId).toList();
        return usuarios.findAllById(alunoIds).stream()
                .sorted(Comparator.comparing(Usuario::getUsuario))
                .map(u -> new AlunoInscrito(u.getId(), u.getUsuario()))
                .toList();
    }
}
