# Diagrama de Classes (versão 2)

**Versão 2 (final).** Alinhada ao código final do back-end (`backend/src/main/java/br/pucminas/matriculas`).

```mermaid
classDiagram
    direction TB

    class Usuario {
        <<abstract>>
        -String id
        -String usuario
        -String senhaHash
        -Perfil perfil
        +autenticar(senha, encoder) boolean
    }
    class Aluno
    class Professor
    class Secretaria

    class Curso {
        -String id
        -String nome
        -int creditos
    }
    class Disciplina {
        -String id
        -String nome
        -String cursoId
    }
    class Curriculo {
        -String id
        -String cursoId
        -String semestre
        +encerrarPeriodo() void
    }
    class PeriodoMatricula {
        -LocalDate dataInicio
        -LocalDate dataFim
        -StatusPeriodo status
        +estaAberto(hoje) boolean
        +venceu(hoje) boolean
        +encerrar() void
    }
    class DisciplinaOfertada {
        -String id
        -String curriculoId
        -String disciplinaId
        -String professorId
        -TipoDisciplina tipo
        -SituacaoDisciplina situacao
        -int inscritos
        +estaLotada() boolean
        +aplicarRegraFimPeriodo() void
    }
    class Matricula {
        -String id
        -String alunoId
        -String ofertaId
        -String curriculoId
    }
    class RegrasMatricula {
        <<utility>>
        +int MAX_OBRIGATORIAS = 4
        +int MAX_OPTATIVAS = 2
        +int MAX_ALUNOS = 60
        +int MIN_ALUNOS = 3
    }

    class Perfil { <<enumeration>> ALUNO PROFESSOR SECRETARIA }
    class TipoDisciplina { <<enumeration>> OBRIGATORIA OPTATIVA }
    class SituacaoDisciplina { <<enumeration>> ATIVA CANCELADA }
    class StatusPeriodo { <<enumeration>> ABERTO ENCERRADO }

    class AuthService {
        +login(LoginRequest) LoginResponse
    }
    class UsuarioService {
        +listar(perfil) List
        +criar(perfil, req) UsuarioResponse
        +atualizar(perfil, id, req) UsuarioResponse
        +excluir(perfil, id) void
    }
    class DisciplinaService {
        +listar() List
        +criar(req) DisciplinaResponse
        +atualizar(id, req) DisciplinaResponse
        +excluir(id) void
    }
    class CurriculoService {
        +criar(req) CurriculoView
        +atualizarPeriodo(id, req) CurriculoView
        +listar() List
        +detalhar(id) CurriculoView
        +atual() Curriculo
        +encerrarPeriodo(curriculo) void
    }
    class MatriculaService {
        +visaoDoAluno(alunoId) CurriculoView
        +matricular(alunoId, ofertaIds) ResultadoMatricula
        +cancelar(alunoId, ofertaId) CurriculoView
    }
    class ProfessorService {
        +minhasDisciplinas(professorId) CurriculoView
        +alunosMatriculados(professorId, ofertaId) List
    }
    class CobrancaNotifier {
        <<interface>>
        +notificarInscricao(aluno, semestre) void
    }
    class CobrancaNotifierLog

    Usuario <|-- Aluno
    Usuario <|-- Professor
    Usuario <|-- Secretaria
    Usuario --> Perfil

    Curso "1" o-- "*" Disciplina : constituído por
    Curriculo "*" --> "1" Curso
    Curriculo "1" *-- "1" PeriodoMatricula
    Curriculo "1" *-- "*" DisciplinaOfertada
    DisciplinaOfertada "*" --> "1" Disciplina
    DisciplinaOfertada "*" --> "1" Professor : ministrada por
    DisciplinaOfertada --> TipoDisciplina
    DisciplinaOfertada --> SituacaoDisciplina
    PeriodoMatricula --> StatusPeriodo
    Matricula "*" --> "1" Aluno
    Matricula "*" --> "1" DisciplinaOfertada

    AuthService ..> Usuario
    UsuarioService ..> Usuario
    DisciplinaService ..> Disciplina
    CurriculoService ..> Curriculo
    CurriculoService ..> DisciplinaOfertada
    MatriculaService ..> Matricula
    MatriculaService ..> CurriculoService
    MatriculaService ..> RegrasMatricula
    MatriculaService ..> CobrancaNotifier : notifica
    ProfessorService ..> Matricula
    CobrancaNotifier <|.. CobrancaNotifierLog
```

## Atualizações do modelo durante o desenvolvimento

O enunciado pede que os modelos sejam atualizados conforme a necessidade do projeto. Em relação à primeira versão do diagrama:

| Mudança | Motivo |
|---|---|
| As operações de `Aluno`, `Professor` e `Secretaria` (matricular, consultar, gerar currículo…) saíram das entidades e foram para a camada de serviço (`MatriculaService`, `ProfessorService`, `CurriculoService`, `UsuarioService`, `DisciplinaService`) | Entidades ficam só com dados e regras do próprio objeto; a lógica de negócio e o acesso ao banco ficam nos serviços (arquitetura em camadas) |
| `DisciplinaOfertada` virou coleção própria, ligada ao currículo por `curriculoId` (e `Curriculo.adicionarDisciplina` deixou de existir) | Permite incrementar o número de inscritos de forma atômica no MongoDB, garantindo o limite de 60 alunos mesmo com matrículas simultâneas |
| `Curso` não possui lista de disciplinas; a ligação é `Disciplina.cursoId` | Representa o "curso constituído por diversas disciplinas" sem duplicar dados |
| `PeriodoMatricula` ganhou `venceu(hoje)` | O fim do período é processado automaticamente quando o prazo termina |
| `SituacaoDisciplina` é `null` enquanto o período está aberto | A situação (ativa/cancelada) só existe após o fim do período de matrículas |
| `RegrasMatricula` concentra os limites 4, 2, 60 e 3 | Evita números soltos no código |
| Exclusão de disciplinas, professores e alunos (`excluir` em `DisciplinaService` e `UsuarioService`) | O enunciado diz que a secretaria "mantém as informações" desses cadastros. A exclusão é recusada se o item estiver em uso (disciplina em currículo, professor com disciplinas, aluno com matrículas), preservando a consistência |
