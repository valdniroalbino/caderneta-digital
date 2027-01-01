# Sprint 2 (ciclo 2) — 29/12 a 31/12/2026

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

### 29/12
- **António:** Fiz: fecho da Sprint 1(ciclo 2), acompanhei o planeamento da Sprint 2(ciclo 2) · Vou fazer: iniciar a implementação da gravação atómica · Impedimentos: analisar a estrutura atual da base de dados e dos serviços.
- **Josemar:** (registado a 30/12) Fiz: abri o PR #69 (bloqueio do administrador em alunos e turmas), implementei o papel único por aluno (issue #80, PR #81)· Vou fazer: papel único por aluno e normalização de e-mails · Impedimentos: nenhum
- **Valdniro:** Fiz: revi o estado do repositório no fim da Sprint 1 (PRs #68, #69 e #70 e a tag c2-sprint-1) e criei o sprint-2.md com o planeamento da Sprint 2 · Vou fazer: edição de ocorrências (local, data e hora) e edição/desativação de turmas · Impedimentos: a tag c2-sprint-1 aponta para um commit anterior ao fecho da Sprint 1 (a corrigir com o grupo); issues da Sprint 2 ainda por criar

### 30/12
- **Josemar:** Fiz: a normalização do e-mail no login (issue #82), com mvn test 8/8 em ambos, e abri os PRs; exportei os diffs dos PRs #76 e #78 e analisei-os com apoio de IA · Vou fazer: acompanhar as revisões dos meus PRs, testar manualmente as duas alterações e validar as permissões · Impedimentos: nenhum
- **António:** Fiz: implementei a lógica de transações para o registo de ocorrências, em outras palavras, implementei a gravação atómica de ocorrências · Vou fazer: concluir e testar a gravação atómica · Impedimentos: nenhum
- **Valdniro:** Fiz: edição e desativação/reativação de turmas (PUT e PATCH /api/turmas, PR #76) e edição do local, data e hora das ocorrências no histórico, com a regra de não aceitar datas no f

### 31/12
- **António:** …
- **Josemar:** (registado a 01/01) Fiz: a validação das regras, prevista para 31/12 e concluída só a 01/01: papel único por aluno (aluno com um papel aceite; segundo papel recusado), login com e-mail em maiúsculas aceite e administrador bloqueado (403) em alunos, turmas e ocorrências; mvn test 8/8. Detetei que as bases já criadas precisam de atualizar a restrição do papel único · Vou fazer: pedir ao António a revisão da validação e dos meus PRs · Impedimentos: os meus PRs aguardam a aprovação do António
- **Valdniro:** Fiz: corrigi os pontos da revisão do Josemar nos PRs #76 e #78 — turmas desativadas deixam de aceitar alunos (integração com a API), validação comum ao criar e editar turmas, ano letivo validado no servidor, filtro do histórico mantido ao guardar, data futura recusada também na criação, limite de 150 caracteres no local e hora de Luanda · Vou fazer: rever o PR #75 do António e preparar o fecho da Sprint 2 (tag c2-sprint-2 depois dos merges) · Impedimentos: nenhum

## Sprint Review (31/12/2026)
- Objetivo da Sprint: …
- O que foi feito: …
- Itens Done: …
- Itens que voltam ao Product Backlog: …
- Feedback do Product Owner: …

## Retrospetiva (31/12/2026)
- **Correu bem:** …
- **A melhorar:** …
- **Desafio a vigiar (processo.md):** …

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
| António Nangikola | … | … | … |
| Josemar Da Silva | … | … | … |
| Valdniro Albino | … | … | … |
