package br.pucminas.matriculas.dto;

import br.pucminas.matriculas.model.SituacaoDisciplina;
import br.pucminas.matriculas.model.StatusPeriodo;
import br.pucminas.matriculas.model.TipoDisciplina;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.List;

/** Objetos de entrada e saída da API. */
public final class Dtos {

    private Dtos() {
    }

    // ----- autenticação -----
    public record LoginRequest(@NotBlank String usuario, @NotBlank String senha) {
    }

    public record LoginResponse(String token, String usuario, String perfil) {
    }

    // ----- cadastros da secretaria -----
    public record UsuarioRequest(@NotBlank String usuario, String senha) {
    }

    public record UsuarioResponse(String id, String usuario) {
    }

    public record DisciplinaRequest(@NotBlank String nome, String cursoId) {
    }

    public record DisciplinaResponse(String id, String nome, String cursoId) {
    }

    public record CursoResponse(String id, String nome, int creditos) {
    }

    // ----- currículo -----
    public record PeriodoRequest(@NotNull LocalDate dataInicio, @NotNull LocalDate dataFim) {
    }

    public record ItemCurriculoRequest(@NotBlank String disciplinaId,
                                       @NotNull TipoDisciplina tipo,
                                       @NotBlank String professorId) {
    }

    public record CurriculoRequest(@NotBlank String cursoId,
                                   @NotBlank String semestre,
                                   @NotNull @Valid PeriodoRequest periodo,
                                   @NotEmpty @Valid List<ItemCurriculoRequest> itens) {
    }

    public record CurriculoResumo(String id, String semestre, String curso) {
    }

    public record PeriodoView(LocalDate dataInicio, LocalDate dataFim, StatusPeriodo status, boolean aberto) {
    }

    public record OfertaView(String id,
                             String disciplina,
                             TipoDisciplina tipo,
                             String professor,
                             int inscritos,
                             int vagas,
                             boolean lotada,
                             SituacaoDisciplina situacao,
                             boolean matriculado) {
    }

    public record CurriculoView(String id,
                                String curso,
                                int creditos,
                                String semestre,
                                PeriodoView periodo,
                                List<OfertaView> ofertas) {
    }

    // ----- matrícula -----
    public record MatriculaRequest(@NotEmpty List<String> ofertaIds) {
    }

    public record ResultadoMatricula(String mensagem, CurriculoView curriculo) {
    }

    public record AlunoInscrito(String id, String usuario) {
    }
}
