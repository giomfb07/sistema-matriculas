package br.pucminas.matriculas.controller;

import br.pucminas.matriculas.dto.Dtos.CursoResponse;
import br.pucminas.matriculas.dto.Dtos.DisciplinaRequest;
import br.pucminas.matriculas.dto.Dtos.DisciplinaResponse;
import br.pucminas.matriculas.dto.Dtos.UsuarioRequest;
import br.pucminas.matriculas.dto.Dtos.UsuarioResponse;
import br.pucminas.matriculas.model.Perfil;
import br.pucminas.matriculas.service.CursoService;
import br.pucminas.matriculas.service.DisciplinaService;
import br.pucminas.matriculas.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** A secretaria mantém as informações sobre disciplinas, professores e alunos. */
@RestController
@RequestMapping("/api/secretaria")
public class SecretariaCadastrosController {

    private final CursoService cursoService;
    private final DisciplinaService disciplinaService;
    private final UsuarioService usuarioService;

    public SecretariaCadastrosController(CursoService cursoService,
                                         DisciplinaService disciplinaService,
                                         UsuarioService usuarioService) {
        this.cursoService = cursoService;
        this.disciplinaService = disciplinaService;
        this.usuarioService = usuarioService;
    }

    @GetMapping("/cursos")
    public List<CursoResponse> cursos() {
        return cursoService.listar();
    }

    // ----- disciplinas -----
    @GetMapping("/disciplinas")
    public List<DisciplinaResponse> disciplinas() {
        return disciplinaService.listar();
    }

    @PostMapping("/disciplinas")
    @ResponseStatus(HttpStatus.CREATED)
    public DisciplinaResponse criarDisciplina(@RequestBody @Valid DisciplinaRequest req) {
        return disciplinaService.criar(req);
    }

    @PutMapping("/disciplinas/{id}")
    public DisciplinaResponse atualizarDisciplina(@PathVariable String id, @RequestBody @Valid DisciplinaRequest req) {
        return disciplinaService.atualizar(id, req);
    }

    @DeleteMapping("/disciplinas/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluirDisciplina(@PathVariable String id) {
        disciplinaService.excluir(id);
    }

    // ----- professores -----
    @GetMapping("/professores")
    public List<UsuarioResponse> professores() {
        return usuarioService.listar(Perfil.PROFESSOR);
    }

    @PostMapping("/professores")
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponse criarProfessor(@RequestBody @Valid UsuarioRequest req) {
        return usuarioService.criar(Perfil.PROFESSOR, req);
    }

    @PutMapping("/professores/{id}")
    public UsuarioResponse atualizarProfessor(@PathVariable String id, @RequestBody @Valid UsuarioRequest req) {
        return usuarioService.atualizar(Perfil.PROFESSOR, id, req);
    }

    @DeleteMapping("/professores/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluirProfessor(@PathVariable String id) {
        usuarioService.excluir(Perfil.PROFESSOR, id);
    }

    // ----- alunos -----
    @GetMapping("/alunos")
    public List<UsuarioResponse> alunos() {
        return usuarioService.listar(Perfil.ALUNO);
    }

    @PostMapping("/alunos")
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponse criarAluno(@RequestBody @Valid UsuarioRequest req) {
        return usuarioService.criar(Perfil.ALUNO, req);
    }

    @PutMapping("/alunos/{id}")
    public UsuarioResponse atualizarAluno(@PathVariable String id, @RequestBody @Valid UsuarioRequest req) {
        return usuarioService.atualizar(Perfil.ALUNO, id, req);
    }

    @DeleteMapping("/alunos/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluirAluno(@PathVariable String id) {
        usuarioService.excluir(Perfil.ALUNO, id);
    }
}
