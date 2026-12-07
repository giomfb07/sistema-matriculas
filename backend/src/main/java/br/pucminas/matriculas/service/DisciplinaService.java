package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.Dtos.DisciplinaRequest;
import br.pucminas.matriculas.dto.Dtos.DisciplinaResponse;
import br.pucminas.matriculas.exception.ApiException;
import br.pucminas.matriculas.model.Curso;
import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.repository.CursoRepository;
import br.pucminas.matriculas.repository.DisciplinaOfertadaRepository;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/** Cadastro de disciplinas mantido pela secretaria. */
@Service
public class DisciplinaService {

    private final DisciplinaRepository disciplinas;
    private final CursoRepository cursos;
    private final DisciplinaOfertadaRepository ofertas;

    public DisciplinaService(DisciplinaRepository disciplinas,
                             CursoRepository cursos,
                             DisciplinaOfertadaRepository ofertas) {
        this.disciplinas = disciplinas;
        this.cursos = cursos;
        this.ofertas = ofertas;
    }

    public List<DisciplinaResponse> listar() {
        return disciplinas.findAllByOrderByNomeAsc().stream().map(this::paraResposta).toList();
    }

    public DisciplinaResponse criar(DisciplinaRequest req) {
        String cursoId = resolverCurso(req.cursoId());
        String nome = req.nome().trim();
        validarNomeUnico(nome, cursoId, null);
        return paraResposta(disciplinas.save(new Disciplina(nome, cursoId)));
    }

    public DisciplinaResponse atualizar(String id, DisciplinaRequest req) {
        Disciplina disciplina = disciplinas.findById(id)
                .orElseThrow(() -> ApiException.naoEncontrado("Disciplina não encontrada."));
        String nome = req.nome().trim();
        validarNomeUnico(nome, disciplina.getCursoId(), id);
        disciplina.setNome(nome);
        return paraResposta(disciplinas.save(disciplina));
    }

    /** Só é possível excluir disciplinas que não foram ofertadas em nenhum currículo. */
    public void excluir(String id) {
        Disciplina disciplina = disciplinas.findById(id)
                .orElseThrow(() -> ApiException.naoEncontrado("Disciplina não encontrada."));
        if (ofertas.existsByDisciplinaId(id)) {
            throw ApiException.conflito("A disciplina '" + disciplina.getNome()
                    + "' faz parte de um currículo e não pode ser excluída.");
        }
        disciplinas.delete(disciplina);
    }

    /** Se o curso não for informado e existir apenas um curso, a disciplina pertence a ele. */
    private String resolverCurso(String cursoId) {
        if (cursoId != null && !cursoId.isBlank()) {
            return cursos.findById(cursoId)
                    .orElseThrow(() -> ApiException.naoEncontrado("Curso não encontrado."))
                    .getId();
        }
        List<Curso> todos = cursos.findAll();
        if (todos.size() == 1) {
            return todos.get(0).getId();
        }
        throw ApiException.requisicaoInvalida("Informe o curso da disciplina.");
    }

    private void validarNomeUnico(String nome, String cursoId, String idAtual) {
        boolean duplicada = disciplinas.findAll().stream()
                .anyMatch(d -> cursoId.equals(d.getCursoId())
                        && d.getNome().equalsIgnoreCase(nome)
                        && !d.getId().equals(idAtual));
        if (duplicada) {
            throw ApiException.conflito("Já existe uma disciplina chamada '" + nome + "' neste curso.");
        }
    }

    private DisciplinaResponse paraResposta(Disciplina d) {
        return new DisciplinaResponse(d.getId(), d.getNome(), d.getCursoId());
    }
}
