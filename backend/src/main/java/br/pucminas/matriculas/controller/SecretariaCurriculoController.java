package br.pucminas.matriculas.controller;

import br.pucminas.matriculas.dto.Dtos.CurriculoRequest;
import br.pucminas.matriculas.dto.Dtos.CurriculoResumo;
import br.pucminas.matriculas.dto.Dtos.CurriculoView;
import br.pucminas.matriculas.dto.Dtos.PeriodoRequest;
import br.pucminas.matriculas.service.CurriculoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** A secretaria gera o currículo de cada semestre e consulta a situação das disciplinas. */
@RestController
@RequestMapping("/api/secretaria/curriculos")
public class SecretariaCurriculoController {

    private final CurriculoService curriculoService;

    public SecretariaCurriculoController(CurriculoService curriculoService) {
        this.curriculoService = curriculoService;
    }

    @GetMapping
    public List<CurriculoResumo> listar() {
        return curriculoService.listar();
    }

    @GetMapping("/{id}")
    public CurriculoView detalhar(@PathVariable String id) {
        return curriculoService.detalhar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CurriculoView gerar(@RequestBody @Valid CurriculoRequest req) {
        return curriculoService.criar(req);
    }

    @PutMapping("/{id}/periodo")
    public CurriculoView alterarPeriodo(@PathVariable String id, @RequestBody @Valid PeriodoRequest req) {
        return curriculoService.atualizarPeriodo(id, req);
    }
}
