# Diagrama de Classes: versão 1 (projeto estrutural inicial)

Primeira versão do modelo, feita a partir do enunciado e do protótipo de telas, **antes da implementação**. Foi substituída pela [versão 2](../diagrama-de-classes.md), alinhada ao código final. As diferenças entre as duas estão na seção "Atualizações do modelo" daquele arquivo.

```mermaid
classDiagram
    direction TB

    class Usuario {
        <<abstract>>
        -String id
        -String usuario
        -String senhaHash
        +autenticar(usuario, senha) boolean
    }

    class Aluno {
        +selecionarDisciplinas(ofertas) void
        +confirmarMatricula() void
        +cancelarMatricula(oferta) void
        +consultarMatriculas() List~Matricula~
    }

    class Professor {
        +consultarAlunosMatriculados(oferta) List~Aluno~
    }

    class Secretaria {
        +gerarCurriculo(curso, semestre, itens) Curriculo
        +definirPeriodoMatricula(curriculo, inicio, fim) void
        +manterDisciplina(disciplina) void
        +manterProfessor(professor) void
        +manterAluno(aluno) void
    }

    class Curso {
        -String id
        -String nome
        -int creditos
    }

    class Disciplina {
        -String id
        -String nome
    }

    class Curriculo {
        -String id
        -String semestre
        +adicionarDisciplina(oferta) void
        +encerrarPeriodo() void
    }

    class PeriodoMatricula {
        -LocalDate dataInicio
        -LocalDate dataFim
        -StatusPeriodo status
        +estaAberto() boolean
        +encerrar() void
    }

    class DisciplinaOfertada {
        -String id
        -TipoDisciplina tipo
        -SituacaoDisciplina situacao
        -int inscritos
        +estaLotada() boolean
        +registrarInscricao() void
        +removerInscricao() void
        +aplicarRegraFimPeriodo() void
    }

    class Matricula {
        -String id
    }

    class MatriculaService {
        -int MAX_OBRIGATORIAS = 4
        -int MAX_OPTATIVAS = 2
        -int MAX_ALUNOS = 60
        -int MIN_ALUNOS = 3
        +matricular(aluno, ofertas) List~Matricula~
        +cancelar(aluno, oferta) void
        +validar(aluno, ofertas) void
    }

    class CobrancaNotifier {
        <<interface>>
        +notificarInscricao(aluno, semestre) void
    }

    class TipoDisciplina {
        <<enumeration>>
        OBRIGATORIA
        OPTATIVA
    }

    class SituacaoDisciplina {
        <<enumeration>>
        ATIVA
        CANCELADA
    }

    class StatusPeriodo {
        <<enumeration>>
        ABERTO
        ENCERRADO
    }

    Usuario <|-- Aluno
    Usuario <|-- Professor
    Usuario <|-- Secretaria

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

    MatriculaService ..> Matricula : cria / remove
    MatriculaService ..> DisciplinaOfertada : valida vagas
    MatriculaService ..> PeriodoMatricula : valida período
    MatriculaService ..> CobrancaNotifier : notifica
    Aluno ..> MatriculaService
```

## Observações da versão 1

1. **Período de matrícula (UC07):** o documento diz que "há períodos para efetuar matrículas", e as telas mostram o período (datas e Aberto/Encerrado), mas não há tela para defini-lo. UC07 e `Secretaria.definirPeriodoMatricula` assumem que ele é definido ao gerar o currículo. Se preferir não ter esse caso de uso, remova UC07 e deixe o período como dado inicial.
2. **Curso:** o documento define nome, créditos e disciplinas, mas a secretaria só mantém disciplinas, professores e alunos. Por isso não há caso de uso "Manter cursos"; o curso é carregado como dado inicial.
3. **UC14:** é disparado pelo fim do período (ator "Fim do período de matrículas"), não por uma pessoa. Se o professor preferir, ele pode ser disparado manualmente pela Secretaria.
4. **Sistema de Cobranças:** é externo e não é modelado além da interface `CobrancaNotifier` (um stub).
5. **Atributos:** só aparecem os que o documento e as telas mostram (nome, créditos, semestre, tipo, situação, inscritos, usuário e senha). `id` é o mínimo técnico para o MongoDB.
6. **Situação da disciplina:** as telas só mostram Ativa e Cancelada, então o enum tem só esses dois valores.
