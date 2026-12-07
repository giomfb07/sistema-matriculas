package br.pucminas.matriculas.config;

import br.pucminas.matriculas.dto.Dtos.CurriculoRequest;
import br.pucminas.matriculas.dto.Dtos.ItemCurriculoRequest;
import br.pucminas.matriculas.dto.Dtos.PeriodoRequest;
import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Curso;
import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.Professor;
import br.pucminas.matriculas.model.Secretaria;
import br.pucminas.matriculas.model.TipoDisciplina;
import br.pucminas.matriculas.model.Usuario;
import br.pucminas.matriculas.repository.CursoRepository;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import br.pucminas.matriculas.repository.UsuarioRepository;
import br.pucminas.matriculas.service.CurriculoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Dados iniciais para demonstração. Só roda se não houver nenhum usuário cadastrado.
 * Todos os usuários criados aqui têm a senha {@value #SENHA_PADRAO}.
 */
@Component
@ConditionalOnProperty(name = "app.seed.habilitado", havingValue = "true")
public class DataInitializer implements CommandLineRunner {

    public static final String SENHA_PADRAO = "senha123";
    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final UsuarioRepository usuarios;
    private final CursoRepository cursos;
    private final DisciplinaRepository disciplinas;
    private final CurriculoService curriculoService;
    private final PasswordEncoder encoder;

    public DataInitializer(UsuarioRepository usuarios,
                           CursoRepository cursos,
                           DisciplinaRepository disciplinas,
                           CurriculoService curriculoService,
                           PasswordEncoder encoder) {
        this.usuarios = usuarios;
        this.cursos = cursos;
        this.disciplinas = disciplinas;
        this.curriculoService = curriculoService;
        this.encoder = encoder;
    }

    @Override
    public void run(String... args) {
        if (usuarios.count() > 0) {
            return;
        }

        criarUsuario(new Secretaria(), "secretaria");
        Map<String, Usuario> professores = new LinkedHashMap<>();
        for (String nome : List.of("marta.lima", "renato.souza", "helena.costa", "andre.rocha")) {
            professores.put(nome, criarUsuario(new Professor(), nome));
        }
        for (String nome : List.of("ana.silva", "beatriz.oliveira", "joao.santos",
                "lucas.almeida", "marina.ribeiro", "pedro.mendes")) {
            criarUsuario(new Aluno(), nome);
        }

        Curso curso = cursos.save(new Curso("Sistemas de Informação", 160));
        Map<String, Disciplina> catalogo = new LinkedHashMap<>();
        for (String nome : List.of("Algoritmos", "Banco de Dados", "Engenharia de Software",
                "Redes de Computadores", "Sistemas Operacionais", "Interface Humano-Computador",
                "Programação Web", "Tópicos em Computação")) {
            catalogo.put(nome, disciplinas.save(new Disciplina(nome, curso.getId())));
        }

        LocalDate hoje = CurriculoService.hoje();
        curriculoService.criar(new CurriculoRequest(
                curso.getId(),
                "2026.2",
                new PeriodoRequest(hoje, hoje.plusDays(14)),
                List.of(
                        item(catalogo, "Algoritmos", TipoDisciplina.OBRIGATORIA, professores.get("marta.lima")),
                        item(catalogo, "Banco de Dados", TipoDisciplina.OBRIGATORIA, professores.get("renato.souza")),
                        item(catalogo, "Engenharia de Software", TipoDisciplina.OBRIGATORIA, professores.get("helena.costa")),
                        item(catalogo, "Redes de Computadores", TipoDisciplina.OBRIGATORIA, professores.get("andre.rocha")),
                        item(catalogo, "Sistemas Operacionais", TipoDisciplina.OBRIGATORIA, professores.get("andre.rocha")),
                        item(catalogo, "Interface Humano-Computador", TipoDisciplina.OPTATIVA, professores.get("helena.costa")),
                        item(catalogo, "Programação Web", TipoDisciplina.OPTATIVA, professores.get("renato.souza")),
                        item(catalogo, "Tópicos em Computação", TipoDisciplina.OPTATIVA, professores.get("marta.lima")))));

        log.info("Dados iniciais criados. Todos os usuários (secretaria, professores e alunos) usam a senha '{}'.",
                SENHA_PADRAO);
    }

    private Usuario criarUsuario(Usuario usuario, String login) {
        usuario.setUsuario(login);
        usuario.setSenhaHash(encoder.encode(SENHA_PADRAO));
        return usuarios.save(usuario);
    }

    private ItemCurriculoRequest item(Map<String, Disciplina> catalogo, String disciplina,
                                      TipoDisciplina tipo, Usuario professor) {
        return new ItemCurriculoRequest(catalogo.get(disciplina).getId(), tipo, professor.getId());
    }
}
