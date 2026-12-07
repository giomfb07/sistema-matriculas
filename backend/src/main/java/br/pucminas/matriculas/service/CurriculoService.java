package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.Dtos.CurriculoRequest;
import br.pucminas.matriculas.dto.Dtos.CurriculoResumo;
import br.pucminas.matriculas.dto.Dtos.CurriculoView;
import br.pucminas.matriculas.dto.Dtos.ItemCurriculoRequest;
import br.pucminas.matriculas.dto.Dtos.OfertaView;
import br.pucminas.matriculas.dto.Dtos.PeriodoRequest;
import br.pucminas.matriculas.dto.Dtos.PeriodoView;
import br.pucminas.matriculas.exception.ApiException;
import br.pucminas.matriculas.model.Curriculo;
import br.pucminas.matriculas.model.Curso;
import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.DisciplinaOfertada;
import br.pucminas.matriculas.model.PeriodoMatricula;
import br.pucminas.matriculas.model.Perfil;
import br.pucminas.matriculas.model.RegrasMatricula;
import br.pucminas.matriculas.model.StatusPeriodo;
import br.pucminas.matriculas.model.Usuario;
import br.pucminas.matriculas.repository.CurriculoRepository;
import br.pucminas.matriculas.repository.CursoRepository;
import br.pucminas.matriculas.repository.DisciplinaOfertadaRepository;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import br.pucminas.matriculas.repository.UsuarioRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * A secretaria gera o currículo de cada semestre. Este serviço também aplica a regra de fim de período:
 * disciplina com pelo menos 3 inscritos fica ativa; caso contrário, é cancelada.
 */
@Service
public class CurriculoService {

    private static final ZoneId ZONA = ZoneId.of("America/Sao_Paulo");

    private final CurriculoRepository curriculos;
    private final DisciplinaOfertadaRepository ofertas;
    private final CursoRepository cursos;
    private final DisciplinaRepository disciplinas;
    private final UsuarioRepository usuarios;

    public CurriculoService(CurriculoRepository curriculos,
                            DisciplinaOfertadaRepository ofertas,
                            CursoRepository cursos,
                            DisciplinaRepository disciplinas,
                            UsuarioRepository usuarios) {
        this.curriculos = curriculos;
        this.ofertas = ofertas;
        this.cursos = cursos;
        this.disciplinas = disciplinas;
        this.usuarios = usuarios;
    }

    public static LocalDate hoje() {
        return LocalDate.now(ZONA);
    }

    // ------------------------------------------------------------------ gerar / alterar

    public CurriculoView criar(CurriculoRequest req) {
        Curso curso = cursos.findById(req.cursoId())
                .orElseThrow(() -> ApiException.naoEncontrado("Curso não encontrado."));
        String semestre = req.semestre().trim();

        validarPeriodo(req.periodo());
        if (req.periodo().dataFim().isBefore(hoje())) {
            throw ApiException.requisicaoInvalida("A data final do período de matrícula não pode estar no passado.");
        }
        if (curriculos.existsByCursoIdAndSemestre(curso.getId(), semestre)) {
            throw ApiException.conflito("Já existe currículo do curso para o semestre " + semestre + ".");
        }

        // valida todos os itens antes de gravar qualquer coisa
        Set<String> vistas = new HashSet<>();
        for (ItemCurriculoRequest item : req.itens()) {
            Disciplina disciplina = disciplinas.findById(item.disciplinaId())
                    .orElseThrow(() -> ApiException.naoEncontrado("Disciplina não encontrada."));
            if (!curso.getId().equals(disciplina.getCursoId())) {
                throw ApiException.requisicaoInvalida(
                        "A disciplina '" + disciplina.getNome() + "' não pertence ao curso " + curso.getNome() + ".");
            }
            if (!vistas.add(disciplina.getId())) {
                throw ApiException.requisicaoInvalida("A disciplina '" + disciplina.getNome() + "' foi repetida.");
            }
            usuarios.findById(item.professorId())
                    .filter(u -> u.getPerfil() == Perfil.PROFESSOR)
                    .orElseThrow(() -> ApiException.naoEncontrado(
                            "Professor da disciplina '" + disciplina.getNome() + "' não encontrado."));
        }

        PeriodoMatricula periodo = new PeriodoMatricula(req.periodo().dataInicio(), req.periodo().dataFim());
        Curriculo curriculo = curriculos.save(new Curriculo(curso.getId(), semestre, periodo));

        List<DisciplinaOfertada> novas = new ArrayList<>();
        for (ItemCurriculoRequest item : req.itens()) {
            novas.add(new DisciplinaOfertada(curriculo.getId(), item.disciplinaId(), item.professorId(), item.tipo()));
        }
        ofertas.saveAll(novas);

        return visao(curriculo, Set.of(), null);
    }

    /** A secretaria define as datas do período. Se o fim ficar antes de hoje, o período é encerrado na hora. */
    public CurriculoView atualizarPeriodo(String id, PeriodoRequest req) {
        Curriculo curriculo = buscar(id);
        if (curriculo.getPeriodo().getStatus() == StatusPeriodo.ENCERRADO) {
            throw ApiException.conflito("O período de matrícula deste currículo já foi encerrado.");
        }
        validarPeriodo(req);
        curriculo.getPeriodo().setDataInicio(req.dataInicio());
        curriculo.getPeriodo().setDataFim(req.dataFim());
        curriculos.save(curriculo);
        atualizarEstado(curriculo);
        return visao(curriculo, Set.of(), null);
    }

    private void validarPeriodo(PeriodoRequest periodo) {
        if (periodo.dataFim().isBefore(periodo.dataInicio())) {
            throw ApiException.requisicaoInvalida("A data final não pode ser anterior à data inicial.");
        }
    }

    // ------------------------------------------------------------------ consultas

    public List<CurriculoResumo> listar() {
        Map<String, String> nomesCursos = cursos.findAll().stream()
                .collect(Collectors.toMap(Curso::getId, Curso::getNome));
        return curriculos.findAllByOrderByIdDesc().stream()
                .map(this::atualizarEstado)
                .map(c -> new CurriculoResumo(c.getId(), c.getSemestre(), nomesCursos.getOrDefault(c.getCursoId(), "")))
                .toList();
    }

    public CurriculoView detalhar(String id) {
        return visao(atualizarEstado(buscar(id)), Set.of(), null);
    }

    /** O currículo em vigor é o mais recente. */
    public Curriculo atual() {
        Curriculo curriculo = curriculos.findFirstByOrderByIdDesc()
                .orElseThrow(() -> ApiException.naoEncontrado("Nenhum currículo foi gerado ainda."));
        return atualizarEstado(curriculo);
    }

    private Curriculo buscar(String id) {
        return curriculos.findById(id).orElseThrow(() -> ApiException.naoEncontrado("Currículo não encontrado."));
    }

    // ------------------------------------------------------------------ fim do período

    /** Se o prazo do período terminou, processa o fim do período. */
    public Curriculo atualizarEstado(Curriculo curriculo) {
        if (curriculo.getPeriodo().venceu(hoje())) {
            encerrarPeriodo(curriculo);
        }
        return curriculo;
    }

    /** Disciplinas com 3 ou mais inscritos ficam ATIVAS; as demais são CANCELADAS. */
    public void encerrarPeriodo(Curriculo curriculo) {
        List<DisciplinaOfertada> lista = ofertas.findByCurriculoId(curriculo.getId());
        lista.forEach(DisciplinaOfertada::aplicarRegraFimPeriodo);
        ofertas.saveAll(lista);
        curriculo.encerrarPeriodo();
        curriculos.save(curriculo);
    }

    @Scheduled(cron = "0 0 * * * *")
    public void encerrarPeriodosVencidos() {
        curriculos.findAll().forEach(this::atualizarEstado);
    }

    // ------------------------------------------------------------------ visão para a tela

    /**
     * Monta a visão do currículo.
     *
     * @param matriculadas ids das ofertas em que o aluno está matriculado (vazio se não se aplica)
     * @param professorId  se informado, mostra apenas as disciplinas desse professor
     */
    public CurriculoView visao(Curriculo curriculo, Set<String> matriculadas, String professorId) {
        Curso curso = cursos.findById(curriculo.getCursoId())
                .orElseThrow(() -> ApiException.naoEncontrado("Curso não encontrado."));

        List<DisciplinaOfertada> lista = ofertas.findByCurriculoId(curriculo.getId());
        if (professorId != null) {
            lista = lista.stream().filter(o -> professorId.equals(o.getProfessorId())).toList();
        }

        Map<String, String> nomes = disciplinas
                .findAllById(lista.stream().map(DisciplinaOfertada::getDisciplinaId).toList()).stream()
                .collect(Collectors.toMap(Disciplina::getId, Disciplina::getNome));
        Map<String, String> professores = usuarios
                .findAllById(lista.stream().map(DisciplinaOfertada::getProfessorId).distinct().toList()).stream()
                .collect(Collectors.toMap(Usuario::getId, Usuario::getUsuario));

        List<OfertaView> views = lista.stream()
                .sorted(Comparator.comparing(DisciplinaOfertada::getTipo)
                        .thenComparing((DisciplinaOfertada o) -> nomes.getOrDefault(o.getDisciplinaId(), "")))
                .map(o -> new OfertaView(
                        o.getId(),
                        nomes.getOrDefault(o.getDisciplinaId(), ""),
                        o.getTipo(),
                        professores.getOrDefault(o.getProfessorId(), ""),
                        o.getInscritos(),
                        RegrasMatricula.MAX_ALUNOS,
                        o.estaLotada(),
                        o.getSituacao(),
                        matriculadas.contains(o.getId())))
                .toList();

        PeriodoMatricula p = curriculo.getPeriodo();
        PeriodoView periodo = new PeriodoView(p.getDataInicio(), p.getDataFim(), p.getStatus(), p.estaAberto(hoje()));
        return new CurriculoView(curriculo.getId(), curso.getNome(), curso.getCreditos(),
                curriculo.getSemestre(), periodo, views);
    }
}
