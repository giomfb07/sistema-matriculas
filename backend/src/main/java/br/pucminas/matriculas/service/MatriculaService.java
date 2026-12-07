package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.Dtos.CurriculoView;
import br.pucminas.matriculas.dto.Dtos.ResultadoMatricula;
import br.pucminas.matriculas.exception.ApiException;
import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Curriculo;
import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.DisciplinaOfertada;
import br.pucminas.matriculas.model.Matricula;
import br.pucminas.matriculas.model.RegrasMatricula;
import br.pucminas.matriculas.model.TipoDisciplina;
import br.pucminas.matriculas.repository.DisciplinaOfertadaRepository;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import br.pucminas.matriculas.repository.MatriculaRepository;
import br.pucminas.matriculas.repository.UsuarioRepository;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Matrícula do aluno: até 4 disciplinas obrigatórias e 2 optativas, no máximo 60 alunos por disciplina,
 * somente com o período de matrícula aberto. Ao inscrever o aluno, o sistema de cobranças é notificado.
 */
@Service
public class MatriculaService {

    private final CurriculoService curriculoService;
    private final DisciplinaOfertadaRepository ofertas;
    private final MatriculaRepository matriculas;
    private final DisciplinaRepository disciplinas;
    private final UsuarioRepository usuarios;
    private final MongoTemplate mongoTemplate;
    private final CobrancaNotifier cobrancaNotifier;

    public MatriculaService(CurriculoService curriculoService,
                            DisciplinaOfertadaRepository ofertas,
                            MatriculaRepository matriculas,
                            DisciplinaRepository disciplinas,
                            UsuarioRepository usuarios,
                            MongoTemplate mongoTemplate,
                            CobrancaNotifier cobrancaNotifier) {
        this.curriculoService = curriculoService;
        this.ofertas = ofertas;
        this.matriculas = matriculas;
        this.disciplinas = disciplinas;
        this.usuarios = usuarios;
        this.mongoTemplate = mongoTemplate;
        this.cobrancaNotifier = cobrancaNotifier;
    }

    /** Currículo atual com a indicação das disciplinas em que o aluno já está matriculado. */
    public CurriculoView visaoDoAluno(String alunoId) {
        Curriculo curriculo = curriculoService.atual();
        return curriculoService.visao(curriculo, idsMatriculados(alunoId, curriculo), null);
    }

    public ResultadoMatricula matricular(String alunoId, List<String> ofertaIds) {
        Curriculo curriculo = curriculoService.atual();
        exigirPeriodoAberto(curriculo);

        List<String> ids = ofertaIds == null ? List.of() : ofertaIds.stream().distinct().toList();
        if (ids.isEmpty()) {
            throw ApiException.requisicaoInvalida("Selecione ao menos uma disciplina.");
        }

        List<DisciplinaOfertada> novas = ofertas.findAllById(ids);
        boolean invalida = novas.size() != ids.size()
                || novas.stream().anyMatch(o -> !curriculo.getId().equals(o.getCurriculoId()));
        if (invalida) {
            throw ApiException.requisicaoInvalida("Há disciplina que não pertence ao currículo atual.");
        }

        Set<String> jaMatriculadas = idsMatriculados(alunoId, curriculo);
        if (novas.stream().anyMatch(o -> jaMatriculadas.contains(o.getId()))) {
            throw ApiException.conflito("Você já está matriculado em uma das disciplinas selecionadas.");
        }

        // limites de 4 obrigatórias e 2 optativas (considerando o que o aluno já cursa)
        List<DisciplinaOfertada> todas = new ArrayList<>(ofertas.findAllById(jaMatriculadas));
        todas.addAll(novas);
        long obrigatorias = todas.stream().filter(o -> o.getTipo() == TipoDisciplina.OBRIGATORIA).count();
        long optativas = todas.stream().filter(o -> o.getTipo() == TipoDisciplina.OPTATIVA).count();
        if (obrigatorias > RegrasMatricula.MAX_OBRIGATORIAS) {
            throw ApiException.requisicaoInvalida(
                    "Você pode se matricular em no máximo " + RegrasMatricula.MAX_OBRIGATORIAS + " disciplinas obrigatórias.");
        }
        if (optativas > RegrasMatricula.MAX_OPTATIVAS) {
            throw ApiException.requisicaoInvalida(
                    "Você pode se matricular em no máximo " + RegrasMatricula.MAX_OPTATIVAS + " disciplinas optativas.");
        }

        // reserva a vaga de forma atômica (limite de 60) e registra a matrícula; desfaz tudo se algo falhar
        List<DisciplinaOfertada> reservadas = new ArrayList<>();
        try {
            for (DisciplinaOfertada oferta : novas) {
                if (!reservarVaga(oferta.getId())) {
                    throw ApiException.conflito("A disciplina '" + nomeDaDisciplina(oferta)
                            + "' está lotada e suas inscrições foram encerradas.");
                }
                reservadas.add(oferta);
                matriculas.save(new Matricula(alunoId, oferta.getId(), curriculo.getId()));
            }
        } catch (RuntimeException e) {
            for (DisciplinaOfertada reservada : reservadas) {
                matriculas.deleteByAlunoIdAndOfertaId(alunoId, reservada.getId());
                liberarVaga(reservada.getId());
            }
            throw e;
        }

        // após a inscrição no semestre, o sistema de cobranças é notificado
        if (usuarios.findById(alunoId).orElse(null) instanceof Aluno aluno) {
            cobrancaNotifier.notificarInscricao(aluno, curriculo.getSemestre());
        }

        return new ResultadoMatricula(
                "Matrícula confirmada. O sistema de cobranças foi notificado sobre a inscrição no semestre.",
                curriculoService.visao(curriculo, idsMatriculados(alunoId, curriculo), null));
    }

    public CurriculoView cancelar(String alunoId, String ofertaId) {
        Curriculo curriculo = curriculoService.atual();
        exigirPeriodoAberto(curriculo);

        Matricula matricula = matriculas.findByAlunoIdAndOfertaId(alunoId, ofertaId)
                .filter(m -> curriculo.getId().equals(m.getCurriculoId()))
                .orElseThrow(() -> ApiException.naoEncontrado("Matrícula não encontrada."));

        matriculas.delete(matricula);
        liberarVaga(ofertaId);

        return curriculoService.visao(curriculo, idsMatriculados(alunoId, curriculo), null);
    }

    // ------------------------------------------------------------------ auxiliares

    private void exigirPeriodoAberto(Curriculo curriculo) {
        if (!curriculo.getPeriodo().estaAberto(CurriculoService.hoje())) {
            throw ApiException.requisicaoInvalida("O período de matrícula não está aberto.");
        }
    }

    private Set<String> idsMatriculados(String alunoId, Curriculo curriculo) {
        return matriculas.findByAlunoIdAndCurriculoId(alunoId, curriculo.getId()).stream()
                .map(Matricula::getOfertaId)
                .collect(Collectors.toSet());
    }

    private String nomeDaDisciplina(DisciplinaOfertada oferta) {
        return disciplinas.findById(oferta.getDisciplinaId()).map(Disciplina::getNome).orElse("selecionada");
    }

    /** Incrementa o número de inscritos somente se ainda houver vaga (inscritos < 60). */
    private boolean reservarVaga(String ofertaId) {
        Query query = new Query(Criteria.where("id").is(ofertaId)
                .and("inscritos").lt(RegrasMatricula.MAX_ALUNOS));
        DisciplinaOfertada atualizada = mongoTemplate.findAndModify(
                query,
                new Update().inc("inscritos", 1),
                FindAndModifyOptions.options().returnNew(true),
                DisciplinaOfertada.class);
        return atualizada != null;
    }

    private void liberarVaga(String ofertaId) {
        Query query = new Query(Criteria.where("id").is(ofertaId).and("inscritos").gt(0));
        mongoTemplate.updateFirst(query, new Update().inc("inscritos", -1), DisciplinaOfertada.class);
    }
}
