package br.pucminas.matriculas.controller;

import br.pucminas.matriculas.dto.Dtos.AlunoInscrito;
import br.pucminas.matriculas.dto.Dtos.CurriculoView;
import br.pucminas.matriculas.service.ProfessorService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** Os professores consultam os alunos matriculados em cada uma de suas disciplinas. */
@RestController
@RequestMapping("/api/professor")
public class ProfessorController {

    private final ProfessorService professorService;

    public ProfessorController(ProfessorService professorService) {
        this.professorService = professorService;
    }

    @GetMapping("/disciplinas")
    public CurriculoView disciplinas(@AuthenticationPrincipal Jwt jwt) {
        return professorService.minhasDisciplinas(jwt.getSubject());
    }

    @GetMapping("/disciplinas/{ofertaId}/alunos")
    public List<AlunoInscrito> alunos(@AuthenticationPrincipal Jwt jwt, @PathVariable String ofertaId) {
        return professorService.alunosMatriculados(jwt.getSubject(), ofertaId);
    }
}
