package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.Dtos.CursoResponse;
import br.pucminas.matriculas.repository.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {

    private final CursoRepository cursos;

    public CursoService(CursoRepository cursos) {
        this.cursos = cursos;
    }

    public List<CursoResponse> listar() {
        return cursos.findAll().stream()
                .map(c -> new CursoResponse(c.getId(), c.getNome(), c.getCreditos()))
                .toList();
    }
}
