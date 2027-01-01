# Sprint 2 (ciclo 2) — 29/12/2026 a 01/01/2027

## Objetivo da Sprint
Assegurar registos consistentes e permitir as edições necessárias: ocorrências gravadas de forma atómica, um único papel por aluno em cada ocorrência, e-mails normalizados, edição de ocorrências e edição/desativação de turmas.
<!-- Retirado do Plano de Ação Scrum Replaneado (25/12/2026 a 10/01/2027). 01/01 é feriado. -->

## Sprint Planning (29/12/2026)

### Itens escolhidos

| Issue | Parte | Responsável | Pontos | Revisor |
|---|---|---|---|---|
| — | Um único papel por aluno em cada ocorrência | Josemar | 2 | António |
| — | Normalização de e-mails | Josemar | 2 | António |
| — | Validação das regras | Josemar | 1 | António |
| — | Gravação atómica de ocorrências | António | 3 | Valdniro |
| — | Testes de integração do registo e da edição | António | 2 | Valdniro |
| — | Edição de ocorrências (local, data e hora) | Valdniro | 2 | Josemar |
| — | Edição e desativação de turmas | Valdniro | 2 | Josemar |
| — | Integração com a API | Valdniro | 1 | Josemar |

Revisores segundo a rotação da Sprint 2 do plano. Issues: a criar por cada responsável antes de começar a tarefa.

## Daily Scrum
<!-- Formato: Fiz · Vou fazer · Impedimentos. Uma linha por pessoa, no próprio dia. -->

### 29/12/2026
- **António:** Fiz: fecho da Sprint 1(ciclo 2), acompanhei o planeamento da Sprint 2(ciclo 2) · Vou fazer: iniciar a implementação da gravação atómica · Impedimentos: analisar a estrutura atual da base de dados e dos serviços.
- **Josemar:** (registado a 30/12) Fiz: abri o PR #69 (bloqueio do administrador em alunos e turmas), implementei o papel único por aluno (issue #80, PR #81)· Vou fazer: papel único por aluno e normalização de e-mails · Impedimentos: nenhum
- **Valdniro:** Fiz: revi o estado do repositório no fim da Sprint 1 (PRs #68, #69 e #70 e a tag c2-sprint-1) e criei o sprint-2.md com o planeamento da Sprint 2 · Vou fazer: edição de ocorrências (local, data e hora) e edição/desativação de turmas · Impedimentos: a tag c2-sprint-1 aponta para um commit anterior ao fecho da Sprint 1 (a corrigir com o grupo); issues da Sprint 2 ainda por criar

### 30/12/2026
- **Josemar:** Fiz: a normalização do e-mail no login (issue #82), com mvn test 8/8 em ambos, e abri os PRs; exportei os diffs dos PRs #76 e #78 e analisei-os com apoio de IA · Vou fazer: acompanhar as revisões dos meus PRs, testar manualmente as duas alterações e validar as permissões · Impedimentos: nenhum
- **António:** Fiz: implementei a lógica de transações para o registo de ocorrências, em outras palavras, implementei a gravação atómica de ocorrências · Vou fazer: concluir e testar a gravação atómica · Impedimentos: nenhum
- **Valdniro:** Fiz: edição e desativação/reativação de turmas (PUT e PATCH /api/turmas, PR #76) e edição do local, data e hora das ocorrências no histórico, com a regra de não aceitar datas no futuro (PR #78), ambos testados; corrigi a tag c2-sprint-1 para o fim real da Sprint 1 · Vou fazer: integração com a API e preparação do fecho da Sprint 2 (sprint-2.md e tag) · Impedimentos: nenhum

### 31/12/2026
- **António:** Fiz: testei e analisei a implementação da gravação atómica · Vou fazer: voltar a implementar a validação que verifica se a conta continua ativa(visto por Valdniro) · Impedimentos: nenhum
- **Josemar:** (registado a 01/01) Fiz: a validação das regras, prevista para 31/12 e concluída só a 01/01: papel único por aluno (aluno com um papel aceite; segundo papel recusado), login com e-mail em maiúsculas aceite e administrador bloqueado (403) em alunos, turmas e ocorrências; mvn test 8/8. Detetei que as bases já criadas precisam de atualizar a restrição do papel único · Vou fazer: pedir ao António a revisão da validação e dos meus PRs · Impedimentos: os meus PRs aguardam a aprovação do António
- **Valdniro:** Fiz: corrigi os pontos da revisão do Josemar nos PRs #76 e #78 — turmas desativadas deixam de aceitar alunos (integração com a API), validação comum ao criar e editar turmas, ano letivo validado no servidor, filtro do histórico mantido ao guardar, data futura recusada também na criação, limite de 150 caracteres no local e hora de Luanda · Vou fazer: rever o PR #75 do António e preparar o fecho da Sprint 2 (tag c2-sprint-2 depois dos merges) · Impedimentos: nenhum

### 01/01/2027
- **António:** Fiz: implementei a validação de verificação de atividade de contas; fecho da Sprint 2(ciclo 2) · Vou fazer: implementar filtragem de medidas atrasadas · Impedimentos: validação do Valdniro quanto à implementação da verificação de atividade de contas; os outros membros complementarem as suas atividades
- **Josemar:** Fiz: continuação com relação a validação das regras, sobre o contexto de papel único por aluno o · Vou fazer: testes adicionais à normalização do e-mail (#82) e pesquisa no backend, filtros por período e gravidade na API  · Impedimentos: Nenhum 
- **Valdniro:** Fiz: revi os PRs #75 e #87 e resolvi os conflitos do fecho · Vou fazer: criar a tag c2-sprint-2 depois dos merges e o sprint-3.md · Impedimentos: nenhum

## Sprint Review (01/01/2027)
- Objetivo da Sprint: 
- O que foi feito: gravação atómica; edição e desativação de turmas; edição de ocorrências; normalização de e-mails no login; um papel por aluno em ocorrências
- Itens Done: #72, #73, #74, #80, #82
- Itens que voltam ao Product Backlog: nenhum
- Feedback do Product Owner: Objetivo atingido. As funcionalidades previstas foram integradas na main: gravação atómica, edição de ocorrências, edição e desativação de turmas, um papel por aluno e normalização de e-mails. Para a próxima sprint, testar manualmente os critérios de aceitação antes do fecho e pedir as revisões mais cedo.

## Retrospetiva (01/01/2027)
- **Correu bem:** melhorar a gestão de ocorrências e turmas na Caderneta Digital, garantindo que o registo das ocorrências seja realizado de forma consistente e segura, onde também existe a possibilidade de edição em ocorrências. Pretendeu-se também, por parte do grupo, assegurar a integração correta entre o backend e o frontend.
- **A melhorar:** Definir um prazo para as revisões, por exemplo 24 horas, para os PRs não ficarem parados, testar os critérios de aceitação antes de aprovar um PR,acrescentar testes às permissões, ao login e às associações de alunos, porque os testes que vi só cobriam as medidas.
- **Desafio a vigiar (processo.md):** limite de WIP e uso do quadro. Alguns registos foram feitos com atraso. Na próxima sprint, atualizamos o quadro no próprio dia e mantemos no máximo 3 itens em curso.

## Medidas de fluxo
| Medida | Valor |
|---|---|
| Throughput (itens de produto concluídos) | … |
| Cycle time médio | … dias |
| Work item age no fim da sprint | … |
| WIP no fim da sprint | … |

## Contribuições
| Membro | Contribuição | Issue / PR | Revisão feita |
|---|---|---|---|
| António Nangikola | Gravação atómica de ocorrência | #72/#75 | #81 e #83 |
| Josemar Da Silva | Um papel por aluno em cada ocorrência; normalização de e-mails no login | #80/#81, #82/#83 | #76 e #78 |
| Valdniro Albino | Edição e desativação de turmas; edição de ocorrências (local, data e hora); integração com a API | #76, #78 | #75, #77, #84, #85 |
