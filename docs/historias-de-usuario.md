# Histórias de Usuário

Cada história corresponde a um caso de uso do diagrama (UC01 a UC14) e usa apenas o que consta na especificação do laboratório e nas telas do protótipo.

## Perfis

- **Aluno**
- **Professor**
- **Secretaria**

---

## Todos os perfis

### HU01 – Fazer login (UC01)
**Como** aluno, professor ou secretaria,
**quero** entrar no sistema com meu usuário e minha senha,
**para** acessar as funcionalidades do meu perfil.

**Critérios de aceitação**
- [ ] O login exige usuário e senha.
- [ ] A senha informada é validada contra a senha do usuário cadastrado.
- [ ] Com credenciais válidas, o usuário acessa as telas do seu perfil (aluno, professor ou secretaria).
- [ ] Com credenciais inválidas, o acesso é negado.
- [ ] O usuário consegue sair do sistema (botão "Sair").

---

## Secretaria

### HU02 – Gerar currículo do semestre (UC02)
**Como** secretaria,
**quero** gerar o currículo de um semestre,
**para** definir quais disciplinas do curso serão ofertadas.

**Critérios de aceitação**
- [ ] Seleciono o curso e informo o semestre (ex.: 2026.2).
- [ ] A tela mostra o curso com seu número de créditos.
- [ ] Escolho quais disciplinas incluir no currículo.
- [ ] Para cada disciplina incluída, indico o tipo (obrigatória ou optativa) e atribuo o professor.
- [ ] Ao confirmar em "Gerar currículo", o currículo do semestre é salvo.

### HU03 – Consultar currículo do semestre (UC03)
**Como** secretaria,
**quero** consultar o currículo de um semestre e a situação das disciplinas após o período de matrícula,
**para** saber quais disciplinas serão ativas e quais foram canceladas.

**Critérios de aceitação**
- [ ] A tela mostra curso, créditos do curso, semestre e o período de matrícula com seu estado (Aberto ou Encerrado).
- [ ] A tabela lista, para cada disciplina: nome, tipo, professor, inscritos (ex.: 41 / 60) e situação (Ativa ou Cancelada).

### HU04 – Manter disciplinas (UC04)
**Como** secretaria,
**quero** cadastrar e editar as disciplinas,
**para** usá-las na composição dos currículos semestrais.

**Critérios de aceitação**
- [ ] Vejo a lista de disciplinas cadastradas.
- [ ] Posso cadastrar uma nova disciplina informando seu nome.
- [ ] Posso editar o nome de uma disciplina existente.
- [ ] Posso excluir uma disciplina que não faz parte de nenhum currículo.

### HU05 – Manter professores (UC05)
**Como** secretaria,
**quero** cadastrar e editar os dados de acesso dos professores,
**para** que eles possam fazer login no sistema.

**Critérios de aceitação**
- [ ] Vejo a lista de professores pelo usuário.
- [ ] Posso cadastrar um novo professor com usuário e senha.
- [ ] Posso editar o usuário de um professor e definir uma nova senha.
- [ ] Posso excluir um professor que não ministra disciplinas em nenhum currículo.

### HU06 – Manter alunos (UC06)
**Como** secretaria,
**quero** cadastrar e editar os dados de acesso dos alunos,
**para** que eles possam fazer login no sistema.

**Critérios de aceitação**
- [ ] Vejo a lista de alunos pelo usuário.
- [ ] Posso cadastrar um novo aluno com usuário e senha.
- [ ] Posso editar o usuário de um aluno e definir uma nova senha.
- [ ] Posso excluir um aluno que não possui matrículas.

### HU07 – Definir período de matrícula (UC07)
**Como** secretaria,
**quero** definir o período de matrícula de um semestre,
**para** que os alunos possam se matricular e cancelar matrículas somente dentro dele.

**Critérios de aceitação**
- [ ] Informo a data de início e a data de fim do período.
- [ ] O período aparece como Aberto ou Encerrado nas telas da secretaria e do aluno.

> Observação: o documento menciona os períodos de matrícula, mas as telas só os exibem. Esta história assume que o período é definido junto com a geração do currículo (ver observações nos diagramas).

---

## Aluno

### HU08 – Selecionar disciplinas e confirmar matrícula (UC08)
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

### HU09 – Consultar minhas matrículas (UC09)
**Como** aluno,
**quero** consultar as disciplinas em que me inscrevi no semestre,
**para** acompanhar minha matrícula.

**Critérios de aceitação**
- [ ] A tela lista as disciplinas matriculadas com o tipo (obrigatória ou optativa).
- [ ] Vejo o total de obrigatórias e optativas matriculadas.
- [ ] Vejo a confirmação de que a matrícula foi realizada.

### HU10 – Cancelar matrícula (UC10)
**Como** aluno,
**quero** cancelar uma matrícula feita anteriormente,
**para** corrigir minha escolha enquanto o período estiver aberto.

**Critérios de aceitação**
- [ ] Cada disciplina matriculada tem a ação "Cancelar matrícula".
- [ ] O cancelamento só é permitido enquanto o período de matrícula estiver aberto.
- [ ] Após cancelar, a disciplina deixa de constar nas minhas matrículas e a vaga é liberada (o número de inscritos diminui).

### HU11 – Ter as regras de matrícula validadas (UC12)
**Como** aluno,
**quero** que o sistema valide as regras ao me matricular ou cancelar,
**para** que minha matrícula esteja dentro do que a universidade permite.

**Critérios de aceitação**
- [ ] Não é possível matricular em mais de 4 disciplinas obrigatórias nem em mais de 2 optativas.
- [ ] Não é possível matricular em disciplina que já atingiu 60 inscritos.
- [ ] Matrícula e cancelamento só são permitidos com o período aberto.

### HU12 – Notificar o sistema de cobranças (UC13)
**Como** aluno,
**quero** que o sistema de cobranças seja notificado quando eu me inscrever no semestre,
**para** ser cobrado pelas disciplinas daquele semestre.

**Critérios de aceitação**
- [ ] Ao confirmar a matrícula, o sistema de matrículas notifica o sistema de cobranças sobre a inscrição no semestre.
- [ ] Vejo na tela a mensagem de que o sistema de cobranças foi notificado.

---

## Professor

### HU13 – Consultar alunos matriculados por disciplina (UC11)
**Como** professor,
**quero** consultar os alunos matriculados em cada uma das minhas disciplinas,
**para** saber quem cursará a disciplina no semestre.

**Critérios de aceitação**
- [ ] Vejo a lista das minhas disciplinas do semestre, cada uma com o número de inscritos.
- [ ] Ao selecionar uma disciplina, vejo o curso, o tipo, o total de matriculados e o usuário de cada aluno inscrito.

---

## Regra do sistema

### HU14 – Ativar ou cancelar disciplinas ao fim do período (UC14)
**Como** secretaria,
**quero** que, ao fim do período de matrículas, o sistema ative as disciplinas com pelo menos 3 inscritos e cancele as demais,
**para** que só ocorram no semestre seguinte as disciplinas com alunos suficientes.

**Critérios de aceitação**
- [ ] Disciplina com 3 ou mais inscritos fica com a situação "Ativa".
- [ ] Disciplina com menos de 3 inscritos fica com a situação "Cancelada".
- [ ] A situação aparece no currículo do semestre (HU03).

---

## Rastreabilidade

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
