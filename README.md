---

# 🎓 Sistema de Matrículas 🏫

> [!NOTE]
> Sistema web que informatiza as matrículas de uma universidade: a **secretaria** monta o currículo de cada semestre, os **alunos** se matriculam (4 disciplinas obrigatórias + 2 optativas) e os **professores** consultam quem está inscrito em cada disciplina.

<table>
  <tr>
    <td width="800px">
      <div align="justify">
        Projeto do <b>Laboratório 03</b> da disciplina <b>Desenvolvimento e Integração de Aplicações Web (DIAW)</b>, do curso de <b>Engenharia de Software da PUC Minas</b> (Prof. <a href="https://github.com/joaopauloaramuni">João Paulo Carneiro Aramuni</a>). O sistema foi modelado a partir da descrição do <i>Product Owner</i> (diagrama de caso de uso, histórias de usuário e diagrama de classes) e implementado com <b>Spring Boot</b> no back-end, <b>React + Vite</b> no front-end e <b>MongoDB Atlas</b> como banco de dados, com <b>login obrigatório</b> (usuário e senha) para alunos, professores e secretaria. As regras do enunciado (limites de matrícula, mínimo de 3 alunos por disciplina, máximo de 60, notificação ao sistema de cobranças) estão implementadas e cobertas por testes unitários.
      </div>
    </td>
    <td>
      <div>
        <img src="docs/img/logo.svg" alt="Logo do Projeto" width="120px"/>
      </div>
    </td>
  </tr>
</table>

---

## 🚧 Status do Projeto

![Versão](https://img.shields.io/badge/Versão-v1.0.0-blue?style=for-the-badge) ![Java](https://img.shields.io/badge/Java-25-007ec6?style=for-the-badge&logo=openjdk&logoColor=white) ![Maven](https://img.shields.io/badge/Maven-3.9-007ec6?style=for-the-badge&logo=apachemaven&logoColor=white) ![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.6-007ec6?style=for-the-badge&logo=springboot&logoColor=white) ![React](https://img.shields.io/badge/React-19-007ec6?style=for-the-badge&logo=react&logoColor=white) ![Vite](https://img.shields.io/badge/Vite-7-007ec6?style=for-the-badge&logo=vite&logoColor=white) ![MongoDB](https://img.shields.io/badge/MongoDB-Atlas-007ec6?style=for-the-badge&logo=mongodb&logoColor=white) ![Licença](https://img.shields.io/badge/Licença-MIT-007ec6?style=for-the-badge&logo=opensourceinitiative&logoColor=white)

---

## 📚 Índice
- [Links Úteis](#-links-úteis)
- [Sobre o Projeto](#-sobre-o-projeto)
- [Funcionalidades Principais](#-funcionalidades-principais)
- [Tecnologias Utilizadas](#-tecnologias-utilizadas)
- [Modelo de Análise](#-modelo-de-análise)
  - [Diagrama de Caso de Uso](#diagrama-de-caso-de-uso)
  - [Histórias de Usuário](#histórias-de-usuário)
- [Arquitetura](#-arquitetura)
  - [Diagramas](#diagramas)
- [Instalação e Execução](#-instalação-e-execução)
  - [Pré-requisitos](#pré-requisitos)
  - [Variáveis de Ambiente](#-variáveis-de-ambiente)
     - [1 Back-end (Spring Boot)](#1-back-end-spring-boot)
     - [2 Front-end (React, Vite)](#2-front-end-react-vite)
  - [Instalação de Dependências](#-instalação-de-dependências)
  - [Inicialização do Banco de Dados (MongoDB Atlas)](#-inicialização-do-banco-de-dados-mongodb-atlas)
  - [Como Executar a Aplicação](#-como-executar-a-aplicação)
    - [Terminal 1: Back-end (Spring Boot)](#terminal-1-back-end-spring-boot)
    - [Terminal 2: Front-end (React, Vite)](#terminal-2-front-end-react-vite)
  - [Usuários de Demonstração](#-usuários-de-demonstração)
- [Deploy](#-deploy)
- [Estrutura de Pastas](#-estrutura-de-pastas)
- [Demonstração](#-demonstração)
  - [Aplicação Web (Protótipo de Telas)](#-aplicação-web-protótipo-de-telas)
  - [Exemplo de Saída no Terminal (API)](#-exemplo-de-saída-no-terminal-api)
- [API](#-api)
- [Testes](#-testes)
- [Documentações utilizadas](#-documentações-utilizadas)
- [Autores](#-autores)
- [Contribuição](#-contribuição)
- [Agradecimentos](#-agradecimentos)
- [Licença](#-licença)

---

## 🔗 Links Úteis
* 🎨 **Protótipo de Telas:** [Abrir o PDF do protótipo](./docs/prototipo/prototipo-telas.pdf)
  > 🖼️ **Descrição:** Telas de login, secretaria, aluno e professor que serviram de base para o front-end.
* 📖 **Documentação:** [Pasta `docs/`](./docs)
  > 📚 **Descrição:** Diagrama de caso de uso, diagrama de classes, arquitetura e histórias de usuário.
* 📝 **Enunciado:** [PDF do Laboratório 03](./docs/enunciado-lab03.pdf)
  > 🎯 **Descrição:** Enunciado do laboratório (DIAW – Sistema de Matrículas, 5 pontos).

---

## 📝 Sobre o Projeto
Uma universidade pretende **informatizar seu sistema de matrículas**. Hoje esse processo depende de controles manuais; o sistema centraliza o currículo de cada semestre, as matrículas dos alunos e a consulta dos professores em um único lugar.

- **Por que ele existe:** atender ao Laboratório 03 de DIAW, projetando e implementando um sistema de matrículas a partir da descrição do *Product Owner*.
- **Qual problema ele resolve:** controlar quem pode se matricular em quê, respeitando os limites (4 obrigatórias + 2 optativas, 60 alunos por disciplina) e decidindo automaticamente quais disciplinas realmente acontecem (mínimo de 3 alunos).
- **Qual o contexto:** acadêmico (Engenharia de Software, PUC Minas).
- **Onde ele pode ser utilizado:** em qualquer universidade com matrícula por disciplina e períodos de matrícula.

O sistema atende a três perfis, todos com login (usuário e senha):

- **Secretaria:** gera o currículo de cada semestre e mantém as informações de disciplinas, professores e alunos.
- **Aluno:** durante o período de matrícula, se matricula em **4 disciplinas obrigatórias** (1ª opção) e **2 optativas** (alternativas) e pode cancelar matrículas feitas anteriormente.
- **Professor:** consulta os alunos matriculados em cada uma de suas disciplinas.

Regras de negócio do enunciado implementadas:

- Cada **curso** tem nome, número de créditos e é constituído por diversas disciplinas.
- Há **períodos de matrícula**; fora deles não é possível se matricular nem cancelar.
- Uma disciplina só fica **ativa** se, ao final do período, tiver **pelo menos 3 alunos**; caso contrário é **cancelada**.
- O máximo é de **60 alunos** por disciplina; ao atingir esse número, as matrículas na disciplina são encerradas.
- Após o aluno se inscrever no semestre, o **sistema de cobranças é notificado**.

> [!NOTE]
> O sistema de cobranças é externo ao sistema de matrículas e não faz parte do escopo do laboratório. Ele é representado pela interface `CobrancaNotifier`, cuja implementação (`CobrancaNotifierLog`) apenas registra a notificação em log.

---

## ✨ Funcionalidades Principais

- 🔐 **Autenticação Segura:** login com usuário e senha para aluno, professor e secretaria (senhas com BCrypt e token JWT).
- 🗂️ **Currículo do Semestre:** geração pela secretaria (curso, semestre, tipo e professor de cada disciplina) e consulta da situação das disciplinas após o período.
- ⚙️ **Gerenciamento de Cadastros:** manutenção (inclusão, edição e exclusão) de disciplinas, professores e alunos pela secretaria; itens em uso não podem ser excluídos.
- 📝 **Matrícula do Aluno:** seleção de 4 obrigatórias + 2 optativas, confirmação e cancelamento.
- ⏳ **Período de Matrícula:** matrícula e cancelamento só funcionam com o período aberto; ao terminar, as disciplinas são ativadas ou canceladas automaticamente.
- 🚦 **Controle de Vagas:** máximo de 60 alunos por disciplina, com reserva atômica de vaga no banco.
- 👩‍🏫 **Consulta do Professor:** alunos matriculados em cada disciplina.
- 💳 **Notificação de Cobrança:** o sistema de cobranças é notificado após a inscrição do aluno no semestre.

---

## 🛠 Tecnologias Utilizadas

As seguintes ferramentas, frameworks e bibliotecas foram utilizados na construção deste projeto. Recomenda-se o uso das versões listadas (ou superiores) para garantir a compatibilidade.

### 💻 Front-end

* **Framework/Biblioteca:** React 19 + React Router 7
* **Linguagem/Superset:** JavaScript ES6+
* **Estilização:** CSS puro
* **Gerenciamento de Estado:** Context API (sessão) e `useState`
* **Build Tool:** Vite 7

### 🖥️ Back-end

* **Linguagem/Runtime:** Java 25 (JDK)
* **Framework:** Spring Boot 4.0.6 (Spring Web MVC, Spring Data MongoDB, Spring Security, Bean Validation)
* **Build e dependências:** Apache Maven (com Maven Wrapper)
* **Banco de Dados:** MongoDB Atlas
* **ORM / Query Builder:** Spring Data MongoDB (`MongoRepository` e `MongoTemplate`)
* **Autenticação:** login com usuário e senha, token JWT (HS256) e BCrypt, via Spring Security

---

## 🧭 Modelo de Análise

### Diagrama de Caso de Uso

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

Versão em PlantUML e detalhes em [`docs/diagrama-de-casos-de-uso.md`](./docs/diagrama-de-casos-de-uso.md).

**Origem de cada caso de uso (rastreabilidade com o enunciado)**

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

### Histórias de Usuário

Cada história corresponde a um caso de uso do diagrama (UC01 a UC14) e usa apenas o que consta na especificação do laboratório e nas telas do protótipo.

#### Perfis

- **Aluno**
- **Professor**
- **Secretaria**


#### Todos os perfis

##### HU01 – Fazer login (UC01)
**Como** aluno, professor ou secretaria,
**quero** entrar no sistema com meu usuário e minha senha,
**para** acessar as funcionalidades do meu perfil.

**Critérios de aceitação**
- [ ] O login exige usuário e senha.
- [ ] A senha informada é validada contra a senha do usuário cadastrado.
- [ ] Com credenciais válidas, o usuário acessa as telas do seu perfil (aluno, professor ou secretaria).
- [ ] Com credenciais inválidas, o acesso é negado.
- [ ] O usuário consegue sair do sistema (botão "Sair").


#### Secretaria

##### HU02 – Gerar currículo do semestre (UC02)
**Como** secretaria,
**quero** gerar o currículo de um semestre,
**para** definir quais disciplinas do curso serão ofertadas.

**Critérios de aceitação**
- [ ] Seleciono o curso e informo o semestre (ex.: 2026.2).
- [ ] A tela mostra o curso com seu número de créditos.
- [ ] Escolho quais disciplinas incluir no currículo.
- [ ] Para cada disciplina incluída, indico o tipo (obrigatória ou optativa) e atribuo o professor.
- [ ] Ao confirmar em "Gerar currículo", o currículo do semestre é salvo.

##### HU03 – Consultar currículo do semestre (UC03)
**Como** secretaria,
**quero** consultar o currículo de um semestre e a situação das disciplinas após o período de matrícula,
**para** saber quais disciplinas serão ativas e quais foram canceladas.

**Critérios de aceitação**
- [ ] A tela mostra curso, créditos do curso, semestre e o período de matrícula com seu estado (Aberto ou Encerrado).
- [ ] A tabela lista, para cada disciplina: nome, tipo, professor, inscritos (ex.: 41 / 60) e situação (Ativa ou Cancelada).

##### HU04 – Manter disciplinas (UC04)
**Como** secretaria,
**quero** cadastrar e editar as disciplinas,
**para** usá-las na composição dos currículos semestrais.

**Critérios de aceitação**
- [ ] Vejo a lista de disciplinas cadastradas.
- [ ] Posso cadastrar uma nova disciplina informando seu nome.
- [ ] Posso editar o nome de uma disciplina existente.
- [ ] Posso excluir uma disciplina que não faz parte de nenhum currículo.

##### HU05 – Manter professores (UC05)
**Como** secretaria,
**quero** cadastrar e editar os dados de acesso dos professores,
**para** que eles possam fazer login no sistema.

**Critérios de aceitação**
- [ ] Vejo a lista de professores pelo usuário.
- [ ] Posso cadastrar um novo professor com usuário e senha.
- [ ] Posso editar o usuário de um professor e definir uma nova senha.
- [ ] Posso excluir um professor que não ministra disciplinas em nenhum currículo.

##### HU06 – Manter alunos (UC06)
**Como** secretaria,
**quero** cadastrar e editar os dados de acesso dos alunos,
**para** que eles possam fazer login no sistema.

**Critérios de aceitação**
- [ ] Vejo a lista de alunos pelo usuário.
- [ ] Posso cadastrar um novo aluno com usuário e senha.
- [ ] Posso editar o usuário de um aluno e definir uma nova senha.
- [ ] Posso excluir um aluno que não possui matrículas.

##### HU07 – Definir período de matrícula (UC07)
**Como** secretaria,
**quero** definir o período de matrícula de um semestre,
**para** que os alunos possam se matricular e cancelar matrículas somente dentro dele.

**Critérios de aceitação**
- [ ] Informo a data de início e a data de fim do período.
- [ ] O período aparece como Aberto ou Encerrado nas telas da secretaria e do aluno.

> Observação: o documento menciona os períodos de matrícula, mas as telas só os exibem. Esta história assume que o período é definido junto com a geração do currículo (ver observações nos diagramas).


#### Aluno

##### HU08 – Selecionar disciplinas e confirmar matrícula (UC08)
**Como** aluno,
**quero** escolher minhas disciplinas obrigatórias e optativas e confirmar a matrícula,
**para** me inscrever no semestre.

**Critérios de aceitação**
- [ ] A tela mostra o período de matrícula e se ele está aberto.
- [ ] Vejo as disciplinas obrigatórias e as optativas, cada uma com o número de inscritos (ex.: 42 / 60).
- [ ] Posso escolher 4 disciplinas obrigatórias e 2 optativas; os contadores mostram "x de 4" e "x de 2".
- [ ] Uma disciplina com 60 inscritos aparece como "Lotada · inscrições encerradas" e não pode ser selecionada.
- [ ] Vejo o resumo das disciplinas selecionadas antes de confirmar.
- [ ] Ao clicar em "Confirmar matrícula", a matrícula é registrada.

##### HU09 – Consultar minhas matrículas (UC09)
**Como** aluno,
**quero** consultar as disciplinas em que me inscrevi no semestre,
**para** acompanhar minha matrícula.

**Critérios de aceitação**
- [ ] A tela lista as disciplinas matriculadas com o tipo (obrigatória ou optativa).
- [ ] Vejo o total de obrigatórias e optativas matriculadas.
- [ ] Vejo a confirmação de que a matrícula foi realizada.

##### HU10 – Cancelar matrícula (UC10)
**Como** aluno,
**quero** cancelar uma matrícula feita anteriormente,
**para** corrigir minha escolha enquanto o período estiver aberto.

**Critérios de aceitação**
- [ ] Cada disciplina matriculada tem a ação "Cancelar matrícula".
- [ ] O cancelamento só é permitido enquanto o período de matrícula estiver aberto.
- [ ] Após cancelar, a disciplina deixa de constar nas minhas matrículas e a vaga é liberada (o número de inscritos diminui).

##### HU11 – Ter as regras de matrícula validadas (UC12)
**Como** aluno,
**quero** que o sistema valide as regras ao me matricular ou cancelar,
**para** que minha matrícula esteja dentro do que a universidade permite.

**Critérios de aceitação**
- [ ] Não é possível matricular em mais de 4 disciplinas obrigatórias nem em mais de 2 optativas.
- [ ] Não é possível matricular em disciplina que já atingiu 60 inscritos.
- [ ] Matrícula e cancelamento só são permitidos com o período aberto.

##### HU12 – Notificar o sistema de cobranças (UC13)
**Como** aluno,
**quero** que o sistema de cobranças seja notificado quando eu me inscrever no semestre,
**para** ser cobrado pelas disciplinas daquele semestre.

**Critérios de aceitação**
- [ ] Ao confirmar a matrícula, o sistema de matrículas notifica o sistema de cobranças sobre a inscrição no semestre.
- [ ] Vejo na tela a mensagem de que o sistema de cobranças foi notificado.


#### Professor

##### HU13 – Consultar alunos matriculados por disciplina (UC11)
**Como** professor,
**quero** consultar os alunos matriculados em cada uma das minhas disciplinas,
**para** saber quem cursará a disciplina no semestre.

**Critérios de aceitação**
- [ ] Vejo a lista das minhas disciplinas do semestre, cada uma com o número de inscritos.
- [ ] Ao selecionar uma disciplina, vejo o curso, o tipo, o total de matriculados e o usuário de cada aluno inscrito.


#### Regra do sistema

##### HU14 – Ativar ou cancelar disciplinas ao fim do período (UC14)
**Como** secretaria,
**quero** que, ao fim do período de matrículas, o sistema ative as disciplinas com pelo menos 3 inscritos e cancele as demais,
**para** que só ocorram no semestre seguinte as disciplinas com alunos suficientes.

**Critérios de aceitação**
- [ ] Disciplina com 3 ou mais inscritos fica com a situação "Ativa".
- [ ] Disciplina com menos de 3 inscritos fica com a situação "Cancelada".
- [ ] A situação aparece no currículo do semestre (HU03).


#### Rastreabilidade

| História | Caso de uso | Perfil |
|---|---|---|
| HU01 | UC01 | Todos |
| HU02 | UC02 | Secretaria |
| HU03 | UC03 | Secretaria |
| HU04 | UC04 | Secretaria |
| HU05 | UC05 | Secretaria |
| HU06 | UC06 | Secretaria |
| HU07 | UC07 | Secretaria |
| HU08 | UC08 | Aluno |
| HU09 | UC09 | Aluno |
| HU10 | UC10 | Aluno |
| HU11 | UC12 | Aluno |
| HU12 | UC13 | Aluno |
| HU13 | UC11 | Professor |
| HU14 | UC14 | Secretaria (regra do sistema) |

---

## 🏗 Arquitetura

O back-end segue uma **arquitetura em camadas** (Controller → Service → Repository), e o front-end é uma SPA que consome a API REST.

- **Visão geral:** SPA React ⇄ API REST (Spring Boot) ⇄ MongoDB Atlas. O Spring Security valida o token JWT e restringe cada grupo de rotas ao seu perfil (`/api/secretaria/**`, `/api/aluno/**`, `/api/professor/**`).
- **Principais componentes:**
  - `controller/`: endpoints REST, sem regra de negócio.
  - `service/`: regras de negócio (`MatriculaService`, `CurriculoService`, `ProfessorService`, `UsuarioService`, `DisciplinaService`, `AuthService`).
  - `repository/`: acesso ao MongoDB com Spring Data.
  - `model/`: entidades e regras do próprio domínio (`DisciplinaOfertada`, `PeriodoMatricula`, `RegrasMatricula`).
  - `dto/`: objetos de entrada e saída da API (records Java).
- **Padrões adotados:** Repository, Service Layer, DTO, Strategy/Interface para a integração externa (`CobrancaNotifier`) e herança de domínio (`Usuario` → `Aluno`, `Professor`, `Secretaria`).
- **Fluxo de dados:** a tela chama `api.js`, que envia o token JWT no cabeçalho; o controller valida a entrada, o serviço aplica as regras e o repositório persiste no MongoDB.
- **Decisões arquiteturais importantes:**
  - **Limite de 60 alunos:** o número de inscritos é incrementado de forma atômica (`findAndModify` com `inscritos < 60`), então matrículas simultâneas não ultrapassam o limite.
  - **Fim do período:** quando o prazo termina, as regras (≥ 3 inscritos = ativa, senão cancelada) são aplicadas automaticamente por uma tarefa agendada de hora em hora e também na primeira consulta após o prazo.
  - **Usuários em uma coleção:** `Usuario` é abstrato e `Aluno`, `Professor` e `Secretaria` ficam na coleção `usuarios`, diferenciados pelo campo `perfil`.
- **Trade-offs:** a matrícula de várias disciplinas não usa transação do MongoDB; em caso de falha, o serviço desfaz manualmente as reservas de vaga já feitas. O sistema de cobranças é apenas um stub.

### Diagramas

#### Arquitetura do sistema

```mermaid
flowchart LR
    subgraph Front["Front-end · React + Vite"]
        P[Páginas por perfil] --> A[api.js · fetch + JWT]
    end
    subgraph Back["Back-end · Spring Boot 4"]
        S[Spring Security · JWT HS256] --> C[Controllers REST]
        C --> SV[Services · regras de negócio]
        SV --> R[Repositories · Spring Data MongoDB]
        SV --> N[CobrancaNotifier · stub]
    end
    DB[(MongoDB Atlas)]
    A -- "HTTP /api" --> S
    R --> DB
    N -. "notifica" .-> EXT[Sistema de cobranças · externo]
```

#### Diagrama de Classes (versão 2, final)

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

#### Atualizações do modelo durante o desenvolvimento

O enunciado pede que os modelos sejam atualizados conforme a necessidade do projeto. Em relação à primeira versão do diagrama de classes ([`docs/versoes/diagrama-de-classes-v1.md`](./docs/versoes/diagrama-de-classes-v1.md)), a versão final (v2) mudou assim:

| Mudança | Motivo |
|---|---|
| As operações de `Aluno`, `Professor` e `Secretaria` (matricular, consultar, gerar currículo…) saíram das entidades e foram para a camada de serviço (`MatriculaService`, `ProfessorService`, `CurriculoService`, `UsuarioService`, `DisciplinaService`) | Entidades ficam só com dados e regras do próprio objeto; a lógica de negócio e o acesso ao banco ficam nos serviços (arquitetura em camadas) |
| `DisciplinaOfertada` virou coleção própria, ligada ao currículo por `curriculoId` (e `Curriculo.adicionarDisciplina` deixou de existir) | Permite incrementar o número de inscritos de forma atômica no MongoDB, garantindo o limite de 60 alunos mesmo com matrículas simultâneas |
| `Curso` não possui lista de disciplinas; a ligação é `Disciplina.cursoId` | Representa o "curso constituído por diversas disciplinas" sem duplicar dados |
| `PeriodoMatricula` ganhou `venceu(hoje)` | O fim do período é processado automaticamente quando o prazo termina |
| `SituacaoDisciplina` é `null` enquanto o período está aberto | A situação (ativa/cancelada) só existe após o fim do período de matrículas |
| `RegrasMatricula` concentra os limites 4, 2, 60 e 3 | Evita números soltos no código |
| Exclusão de disciplinas, professores e alunos (`excluir` em `DisciplinaService` e `UsuarioService`) | O enunciado diz que a secretaria "mantém as informações" desses cadastros. A exclusão é recusada se o item estiver em uso (disciplina em currículo, professor com disciplinas, aluno com matrículas), preservando a consistência |

#### Histórico de versões dos modelos

O repositório guarda todas as versões dos diagramas UML:

| Versão | Diagrama de Caso de Uso | Diagrama de Classes | Descrição |
| :---: | :--- | :--- | :--- |
| v1 | [v1-diagrama-de-casos-de-uso.md](./docs/versoes/v1-diagrama-de-casos-de-uso.md) | [v1-diagrama-de-classes.md](./docs/versoes/v1-diagrama-de-classes.md) | Modelo de análise e projeto estrutural iniciais, a partir do enunciado, antes da implementação |
| v2 (final) | [diagrama-de-casos-de-uso.md](./docs/diagrama-de-casos-de-uso.md) | [diagrama-de-classes.md](./docs/diagrama-de-classes.md) | Alinhada ao código final: lógica nos serviços, ofertas em coleção própria e exclusão de cadastros |

Todos os diagramas e a versão em PlantUML do caso de uso estão em [`docs/`](./docs).

---

## 🔧 Instalação e Execução

### Pré-requisitos
Certifique-se de que o ambiente esteja configurado.

* **Java JDK:** versão **25** (necessário para o **Back-end Spring Boot**)
* **Node.js:** versão LTS (v20.x ou superior) (necessário para o **Front-end React**)
* **Gerenciador de Pacotes:** npm
* **MongoDB Atlas:** uma conta (o plano gratuito M0 serve)

---

### 🔑 Variáveis de Ambiente

#### 1 Back-end (Spring Boot)

Configure estas variáveis como **variáveis de ambiente do sistema** (ou na configuração de execução da IDE).

| Variável | Descrição | Exemplo |
| :--- | :--- | :--- |
| `MONGODB_URI` | String de conexão do MongoDB Atlas, com o nome do banco (obrigatória). | `mongodb+srv://usuario:senha@cluster.mongodb.net/matriculas-db?retryWrites=true&w=majority` |
| `JWT_SECRET` | Chave secreta para assinatura dos tokens (mínimo de 32 caracteres). | `uma-chave-bem-longa-e-secreta-123456` |
| `CORS_ORIGENS` | Origens do front-end permitidas (separadas por vírgula). | `http://localhost:5173` |
| `SERVER_PORT` | Porta onde o Back-end será executado (opcional). | `8080` |
| `SEED_HABILITADO` | Cria dados iniciais de demonstração se o banco estiver vazio. | `true` |

```bash
# Linux / macOS
export MONGODB_URI="mongodb+srv://USUARIO:SENHA@SEU-CLUSTER.mongodb.net/matriculas-db?retryWrites=true&w=majority"
export JWT_SECRET="uma-chave-bem-longa-e-secreta-123456"
```

```powershell
# Windows (PowerShell)
$env:MONGODB_URI="mongodb+srv://USUARIO:SENHA@SEU-CLUSTER.mongodb.net/matriculas-db?retryWrites=true&w=majority"
$env:JWT_SECRET="uma-chave-bem-longa-e-secreta-123456"
```

Alternativa às variáveis de ambiente: crie o arquivo `backend/config/application.properties` (a pasta `backend/config/` está no `.gitignore`, então **não vai para o GitHub**):

```properties
spring.mongodb.uri=mongodb+srv://USUARIO:SENHA@SEU-CLUSTER.mongodb.net/matriculas-db?retryWrites=true&w=majority
app.jwt.secret=uma-chave-bem-longa-e-secreta-123456
```

> [!WARNING]
> Nunca versione a senha do banco de dados. Um modelo das variáveis está em `backend/.env.example`.

#### 2 Front-end (React, Vite)

Normalmente não é preciso configurar nada: em desenvolvimento o Vite encaminha `/api` para `http://localhost:8080`. Para apontar para outro endereço, crie um arquivo **`.env.local`** dentro da pasta `/frontend` (modelo em `frontend/.env.example`) e use o prefixo `VITE_`.

| Variável | Descrição | Exemplo |
| :--- | :--- | :--- |
| `VITE_API_URL` | URL base do Back-end (vazio = usa o proxy do Vite). | `https://meu-backend.exemplo.com` |
| `VITE_PROXY_TARGET` | Destino do proxy de desenvolvimento. | `http://localhost:8080` |

---

### 📦 Instalação de Dependências

1.  **Clone o Repositório:**

```bash
git clone <URL_DO_SEU_REPOSITÓRIO>
cd <pasta-do-projeto>
```

2.  **Instale as Dependências:**

#### Front-end (React)

```bash
cd frontend
npm install
cd ..
```

#### Back-end (Spring Boot)

O projeto usa o **Maven Wrapper** (`./mvnw`), que baixa a versão correta do Maven na primeira execução.

```bash
cd backend
./mvnw clean install      # Windows: mvnw.cmd clean install
cd ..
```

---

### 💾 Inicialização do Banco de Dados (MongoDB Atlas)

1. No [MongoDB Atlas](https://cloud.mongodb.com), crie um cluster gratuito (M0).
2. Em **Database Access**, crie um usuário e uma senha para a aplicação.
3. Em **Network Access**, libere o seu IP (para testes, `0.0.0.0/0`).
4. Em **Connect → Drivers**, copie a string de conexão e inclua o nome do banco antes do `?`:

```
mongodb+srv://USUARIO:SENHA@SEU-CLUSTER.mongodb.net/matriculas-db?retryWrites=true&w=majority
```

As coleções (`usuarios`, `cursos`, `disciplinas`, `curriculos`, `disciplinas_ofertadas`, `matriculas`) e os índices são criados automaticamente na primeira execução. Se o banco estiver vazio, o sistema também cria os **dados de demonstração** (veja [Usuários de Demonstração](#-usuários-de-demonstração)).

---

### ⚡ Como Executar a Aplicação
Execute a aplicação em modo de desenvolvimento em **dois terminais separados**.

#### Terminal 1: Back-end (Spring Boot)

```bash
cd backend
./mvnw spring-boot:run      # Windows: mvnw.cmd spring-boot:run
```
🚀 *O Back-end estará disponível em **http://localhost:8080**. Na primeira execução, o log mostra "Dados iniciais criados".*

---

#### Terminal 2: Front-end (React, Vite)

```bash
cd frontend
npm run dev
```
🎨 *O Front-end estará disponível em **http://localhost:5173**.*

---

### 👤 Usuários de Demonstração

Na primeira execução (banco vazio), o sistema cria o curso **Sistemas de Informação** (160 créditos), 8 disciplinas e o currículo do semestre **2026.2** com o período de matrícula aberto por 14 dias. Como a **secretaria é quem cadastra alunos e professores**, o primeiro acesso é feito com o usuário `secretaria`. **Todos os usuários criados têm a senha `senha123`.**

| Perfil | Usuários |
| :--- | :--- |
| Secretaria | `secretaria` |
| Professores | `marta.lima`, `renato.souza`, `helena.costa`, `andre.rocha` |
| Alunos | `ana.silva`, `beatriz.oliveira`, `joao.santos`, `lucas.almeida`, `marina.ribeiro`, `pedro.mendes` |

> [!TIP]
> **Roteiro de demonstração:** (1) entre como aluno, selecione 4 obrigatórias + 2 optativas e confirme (veja o aviso da cobrança e o log do back-end); (2) entre como professor e veja os alunos inscritos; (3) entre como secretaria, em **Currículo → Alterar período**, defina um fim anterior a hoje e veja as disciplinas ficarem **Ativas** (3 ou mais inscritos) ou **Canceladas**.

---

## 🚀 Deploy

1.  **Build do Projeto:**

```bash
# 1. Build do Front-end (React/Vite) - gera a pasta /dist com arquivos estáticos
cd frontend
npm run build

# 2. Build do Back-end (Spring Boot/Maven) - gera o .jar executável em /target
cd ../backend
./mvnw clean package
```

2.  **Configuração do Ambiente de Produção:** defina as variáveis de ambiente no seu provedor.

> 🔑 **Variáveis Cruciais:** configure `MONGODB_URI`, `JWT_SECRET` e `CORS_ORIGENS` (URL do front-end publicado) para o Back-end e `VITE_API_URL` (URL do back-end publicado) para o Front-end, antes de gerar o build do front-end.

3.  **Execução em Produção:**

```bash
# ☕ Back-end Spring Boot (Java JAR)
java -jar backend/target/matriculas-1.0.0.jar

# 🟢 Front-end (arquivos estáticos servidos por um servidor web)
npm install -g serve
serve -s frontend/dist
```

---

## 📂 Estrutura de Pastas

```
.
├── .gitignore                   # 🧹 Ignora node_modules, target, .env e backend/config.
├── README.md                    # 📘 Documentação principal do projeto.
├── LICENSE                      # ⚖️ Licença do projeto.
│
├── /docs                        # 📚 Diagramas, histórias de usuário e protótipo.
│   ├── /versoes                 # 🕘 Versão 1 dos diagramas UML (histórico).
│   ├── diagrama-de-casos-de-uso.md
│   ├── diagrama-de-classes.md
│   ├── arquitetura.md
│   ├── historias-de-usuario.md
│   ├── enunciado-lab03.pdf      # 📝 Enunciado do laboratório.
│   ├── /versoes                 # 🕓 Versões anteriores dos modelos (diagrama de classes v1).
│   ├── /img                     # 🖼️ Logo do projeto.
│   └── /prototipo               # 🎨 Protótipo de telas (PDF e imagens).
│
├── /frontend                    # 📁 Aplicação React + Vite
│   ├── .env.example             # 🧩 Variáveis de ambiente do Front-end.
│   ├── vite.config.js           # ⚙️ Configuração do Vite (proxy para /api).
│   ├── package.json             # 📦 Dependências e scripts.
│   └── /src
│       ├── /pages               # 📄 Telas por perfil (secretaria, aluno, professor) e login.
│       ├── /components          # 🧱 Layout, tela de cadastro reutilizável e componentes de UI.
│       ├── api.js               # 🔌 Cliente HTTP com token JWT.
│       ├── auth.jsx             # 🔐 Contexto de autenticação.
│       └── styles.css           # 🎨 Estilos globais.
│
└── /backend                     # 📁 Aplicação Spring Boot
    ├── .env.example             # 🧩 Variáveis de ambiente do Back-end.
    ├── mvnw / mvnw.cmd          # 🛠️ Maven Wrapper.
    ├── pom.xml                  # 🛠️ Build e dependências.
    └── /src
        ├── /main/java/br/pucminas/matriculas
        │   ├── /controller      # 🎮 Endpoints REST.
        │   ├── /service         # ⚙️ Regras e lógica de negócio.
        │   ├── /repository      # 🗄️ Repositórios (Spring Data MongoDB).
        │   ├── /model           # 🧬 Entidades e regras de domínio.
        │   ├── /dto             # ✉️ Data Transfer Objects.
        │   ├── /config          # 🔧 Segurança (JWT, CORS) e dados iniciais.
        │   └── /exception       # 💥 Exceptions e handler global.
        ├── /main/resources      # 📂 application.properties.
        └── /test/java           # 🧪 Testes unitários das regras do domínio.
```

---

## 🎥 Demonstração

### 🌐 Aplicação Web (Protótipo de Telas)

As telas abaixo são o **protótipo** que serviu de base para o front-end (o PDF completo está em [`docs/prototipo/prototipo-telas.pdf`](./docs/prototipo/prototipo-telas.pdf)).

| Tela | Captura de Tela |
| :---: | :---: |
| **Login** | **Currículo do semestre (Secretaria)** |
| <img src="docs/prototipo/01-login.png" alt="Login" width="420px"> | <img src="docs/prototipo/02-curriculo-do-semestre.png" alt="Currículo do semestre" width="420px"> |
| **Gerar currículo (Secretaria)** | **Manter disciplinas (Secretaria)** |
| <img src="docs/prototipo/03-gerar-curriculo.png" alt="Gerar currículo" width="420px"> | <img src="docs/prototipo/04-manter-disciplinas.png" alt="Manter disciplinas" width="420px"> |
| **Manter professores (Secretaria)** | **Manter alunos (Secretaria)** |
| <img src="docs/prototipo/05-manter-professores.png" alt="Manter professores" width="420px"> | <img src="docs/prototipo/06-manter-alunos.png" alt="Manter alunos" width="420px"> |
| **Selecionar disciplinas (Aluno)** | **Minhas matrículas (Aluno)** |
| <img src="docs/prototipo/07-selecionar-disciplinas.png" alt="Selecionar disciplinas" width="420px"> | <img src="docs/prototipo/08-minhas-matriculas.png" alt="Minhas matrículas" width="420px"> |
| **Alunos matriculados (Professor)** |  |
| <img src="docs/prototipo/09-alunos-matriculados.png" alt="Alunos matriculados" width="420px"> |  |

### 💻 Exemplo de Saída no Terminal (API)

#### 1. Login (exemplo com cURL)

```bash
curl -X POST 'http://localhost:8080/api/auth/login' \
     -H 'Content-Type: application/json' \
     -d '{"usuario":"secretaria","senha":"senha123"}'
```

**Saída Esperada:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "usuario": "secretaria",
  "perfil": "SECRETARIA"
}
```

#### 2. Consulta protegida pelo token

```bash
curl -X GET 'http://localhost:8080/api/secretaria/cursos' \
     -H 'Authorization: Bearer <seu-jwt-token>'
```

**Saída Esperada:**
```json
[
  { "id": "<id-do-curso>", "nome": "Sistemas de Informação", "creditos": 160 }
]
```

#### 3. Regra de negócio violada (matrícula acima do limite)

```json
{ "mensagem": "Você pode se matricular em no máximo 4 disciplinas obrigatórias." }
```

#### 4. Log do Back-end na primeira execução

```text
INFO  --- [main] b.p.matriculas.config.DataInitializer : Dados iniciais criados. Todos os usuários (secretaria, professores e alunos) usam a senha 'senha123'.
INFO  --- [main] b.p.matriculas.MatriculasApplication  : Started MatriculasApplication
```

---

## 🔌 API

Todas as rotas, exceto o login, exigem o cabeçalho `Authorization: Bearer <token>`.

| Método | Rota | Perfil | Descrição |
| :--- | :--- | :--- | :--- |
| POST | `/api/auth/login` | público | Login com `usuario` e `senha`; retorna o token |
| GET | `/api/secretaria/cursos` | Secretaria | Lista cursos |
| GET / POST / PUT / DELETE | `/api/secretaria/disciplinas` | Secretaria | Mantém disciplinas |
| GET / POST / PUT / DELETE | `/api/secretaria/professores` | Secretaria | Mantém professores |
| GET / POST / PUT / DELETE | `/api/secretaria/alunos` | Secretaria | Mantém alunos |
| GET / POST | `/api/secretaria/curriculos` | Secretaria | Lista e gera currículos |
| GET | `/api/secretaria/curriculos/{id}` | Secretaria | Currículo com a situação das disciplinas |
| PUT | `/api/secretaria/curriculos/{id}/periodo` | Secretaria | Define as datas do período de matrícula |
| GET | `/api/aluno/matricula` | Aluno | Currículo atual com as matrículas do aluno |
| POST | `/api/aluno/matriculas` | Aluno | Confirma matrícula (`ofertaIds`) |
| DELETE | `/api/aluno/matriculas/{ofertaId}` | Aluno | Cancela matrícula |
| GET | `/api/professor/disciplinas` | Professor | Disciplinas do professor |
| GET | `/api/professor/disciplinas/{ofertaId}/alunos` | Professor | Alunos matriculados |

> `PUT` e `DELETE` das rotas de cadastro usam `/{id}` no final do caminho. A exclusão é recusada (HTTP 409) se o item estiver em uso: disciplina em currículo, professor com disciplinas ou aluno com matrículas.

---

## 🧪 Testes

### Testes Unitários
Para rodar os testes:

```bash
cd backend
./mvnw test
```
*Ferramentas utilizadas: JUnit 5 e AssertJ.*

Os testes cobrem as regras do domínio: ativação/cancelamento de disciplinas (3 inscritos), lotação (60 alunos), período de matrícula aberto/encerrado e os limites do enunciado.

---

## 🔗 Documentações utilizadas

* 📖 **Framework/Biblioteca (Front-end):** [Documentação Oficial do **React**](https://react.dev/reference/react)
* 📖 **Build Tool (Front-end):** [Guia de Configuração do **Vite**](https://vite.dev/config/)
* 📖 **Framework (Back-end):** [Documentação Oficial do **Spring Boot**](https://docs.spring.io/spring-boot/index.html)
* 📖 **Banco de Dados:** [Spring Data MongoDB](https://docs.spring.io/spring-data/mongodb/reference/) e [MongoDB Atlas](https://www.mongodb.com/docs/atlas/)
* 📖 **Segurança:** [Spring Security (OAuth2 Resource Server / JWT)](https://docs.spring.io/spring-security/reference/servlet/oauth2/resource-server/jwt.html)
* 📖 **Guia de Estilo:** [**Conventional Commits** (Padrão de Mensagens)](https://www.conventionalcommits.org/en/v1.0.0/)
* 📖 **Documentação Interna:** [Diagramas e histórias de usuário](./docs)

---

## 👥 Autores

| 👤 Nome | 🖼️ Foto | :octocat: GitHub | 💼 LinkedIn | 📤 Gmail |
|---------|----------|-----------------|-------------|-----------|
| Giovanna Marques Freire Barbosa | <div align="center"><img src="https://github.com/giomfb07.png" width="70px" height="70px"></div> | <div align="center"><a href="https://github.com/giomfb07"><img src="https://joaopauloaramuni.github.io/image/github6.png" width="50px" height="50px"></a></div> | <div align="center"><a href="https://www.linkedin.com/in/giovanna-marques-freire-barbosa/"><img src="https://joaopauloaramuni.github.io/image/linkedin2.png" width="50px" height="50px"></a></div> | <div align="center"><a href="mailto:giomfbarbosa@gmail.com"><img src="https://joaopauloaramuni.github.io/image/gmail3.png" width="50px" height="50px"></a></div> |

---

## 🤝 Contribuição
Guia para contribuições ao projeto.

1.  Faça um `fork` do projeto.
2.  Crie uma branch para sua feature (`git checkout -b feature/minha-feature`).
3.  Commit suas mudanças (`git commit -m 'feat: Adiciona nova funcionalidade X'`). **(Utilize [Conventional Commits](https://www.conventionalcommits.org/en/v1.0.0/))**
4.  Faça o `push` para a branch (`git push origin feature/minha-feature`).
5.  Abra um **Pull Request (PR)**.

---

## 🙏 Agradecimentos

* [**Engenharia de Software PUC Minas**](https://www.instagram.com/engsoftwarepucminas/) - Pelo apoio institucional, estrutura acadêmica e fomento à inovação e boas práticas de engenharia.
* [**Prof. Dr. João Paulo Aramuni**](https://github.com/joaopauloaramuni) - Pelos valiosos ensinamentos sobre **Arquitetura de Software**, **Desenvolvimento Web** e pelo template de documentação utilizado neste projeto.

---

## 📄 Licença

Este projeto é distribuído sob a **Licença MIT**. Veja o arquivo [`LICENSE`](./LICENSE).

---
