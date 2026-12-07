package br.pucminas.matriculas.controller;

import br.pucminas.matriculas.dto.Dtos.CurriculoView;
import br.pucminas.matriculas.dto.Dtos.MatriculaRequest;
import br.pucminas.matriculas.dto.Dtos.ResultadoMatricula;
import br.pucminas.matriculas.service.MatriculaService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** O aluno se matricula em disciplinas e cancela matrículas durante o período de matrícula. */
@RestController
@RequestMapping("/api/aluno")
public class AlunoController {

    private final MatriculaService matriculaService;

    public AlunoController(MatriculaService matriculaService) {
        this.matriculaService = matriculaService;
    }

    @GetMapping("/matricula")
    public CurriculoView matricula(@AuthenticationPrincipal Jwt jwt) {
        return matriculaService.visaoDoAluno(jwt.getSubject());
    }

    @PostMapping("/matriculas")
    public ResultadoMatricula matricular(@AuthenticationPrincipal Jwt jwt, @RequestBody @Valid MatriculaRequest req) {
        return matriculaService.matricular(jwt.getSubject(), req.ofertaIds());
    }

    @DeleteMapping("/matriculas/{ofertaId}")
    public CurriculoView cancelar(@AuthenticationPrincipal Jwt jwt, @PathVariable String ofertaId) {
        return matriculaService.cancelar(jwt.getSubject(), ofertaId);
    }
}
