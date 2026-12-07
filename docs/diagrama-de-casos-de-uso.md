# Diagrama de Caso de Uso

O modelo de análise não precisou de alterações durante o desenvolvimento: a versão final é igual à primeira.

### Versão Mermaid (renderiza no GitHub)

```mermaid
flowchart LR
    Aluno["Aluno"]
    Professor["Professor"]
    Secretaria["Secretaria"]
    Tempo["Fim do período de matrículas"]
    Cobranca["Sistema de Cobranças (externo)"]

    subgraph SISTEMA["Sistema de Matrículas"]
        UC01(["UC01 Fazer login"])

        UC02(["UC02 Gerar currículo do semestre"])
        UC03(["UC03 Consultar currículo do semestre"])
        UC04(["UC04 Manter disciplinas"])
        UC05(["UC05 Manter professores"])
        UC06(["UC06 Manter alunos"])
        UC07(["UC07 Definir período de matrícula"])

        UC08(["UC08 Selecionar disciplinas e confirmar matrícula"])
        UC09(["UC09 Consultar minhas matrículas"])
        UC10(["UC10 Cancelar matrícula"])

        UC11(["UC11 Consultar alunos matriculados por disciplina"])

        UC12(["UC12 Validar regras de matrícula"])
        UC13(["UC13 Notificar sistema de cobranças"])
        UC14(["UC14 Ativar ou cancelar disciplinas"])
    end

    Aluno --- UC01
    Professor --- UC01
    Secretaria --- UC01

    Secretaria --- UC02
    Secretaria --- UC03
    Secretaria --- UC04
    Secretaria --- UC05
    Secretaria --- UC06
    Secretaria --- UC07

    Aluno --- UC08
    Aluno --- UC09
    Aluno --- UC10

    Professor --- UC11

    Tempo --- UC14
    UC13 --- Cobranca

    UC08 -.->|include| UC12
    UC10 -.->|include| UC12
    UC08 -.->|include| UC13
```

### Versão PlantUML (UML formal)

```plantuml
@startuml
left to right direction
skinparam packageStyle rectangle

actor Aluno
actor Professor
actor Secretaria
actor "Fim do período\nde matrículas" as Tempo
actor "Sistema de Cobranças\n(externo)" as Cobranca

rectangle "Sistema de Matrículas" {
  usecase "UC01 Fazer login" as UC01

  usecase "UC02 Gerar currículo do semestre" as UC02
  usecase "UC03 Consultar currículo do semestre" as UC03
  usecase "UC04 Manter disciplinas" as UC04
  usecase "UC05 Manter professores" as UC05
  usecase "UC06 Manter alunos" as UC06
  usecase "UC07 Definir período de matrícula" as UC07

  usecase "UC08 Selecionar disciplinas\ne confirmar matrícula" as UC08
  usecase "UC09 Consultar minhas matrículas" as UC09
  usecase "UC10 Cancelar matrícula" as UC10

  usecase "UC11 Consultar alunos matriculados\npor disciplina" as UC11

  usecase "UC12 Validar regras de matrícula" as UC12
  usecase "UC13 Notificar sistema de cobranças" as UC13
  usecase "UC14 Ativar ou cancelar disciplinas" as UC14
}

Aluno -- UC01
Professor -- UC01
Secretaria -- UC01

Secretaria -- UC02
Secretaria -- UC03
Secretaria -- UC04
Secretaria -- UC05
Secretaria -- UC06
Secretaria -- UC07

Aluno -- UC08
Aluno -- UC09
Aluno -- UC10

Professor -- UC11

Tempo -- UC14
UC13 -- Cobranca

UC08 ..> UC12 : <<include>>
UC10 ..> UC12 : <<include>>
UC08 ..> UC13 : <<include>>
@enduml
```

### Origem de cada caso de uso (rastreabilidade com o enunciado)

| UC | Origem na especificação |
|---|---|
| UC01 | "Todos os usuários do sistema têm senhas que são utilizadas para validação do respectivo login" |
| UC02 | "A secretaria gera o currículo para cada semestre" |
| UC03 | Tela Currículo do semestre (situação das disciplinas após o período de matrículas) |
| UC04, UC05, UC06 | "A secretaria mantém as informações sobre as disciplinas, professores e alunos" (incluir, editar e excluir) |
| UC07 | "Há períodos para efetuar matrículas" (ver observação 1) |
| UC08 | Aluno se matricula em 4 obrigatórias + 2 optativas |
| UC09, UC10 | Aluno "cancelar matrículas feitas anteriormente" |
| UC11 | "Os professores podem acessar o sistema para saber quais são os alunos matriculados em cada disciplina" |
| UC12 | Limites de 4 obrigatórias + 2 optativas, máximo de 60 alunos por disciplina, matrícula só com período aberto |
| UC13 | "O sistema de cobranças é notificado pelo sistema de matrículas" |
| UC14 | Disciplina ativa se tiver pelo menos 3 inscritos ao final do período, senão é cancelada |
