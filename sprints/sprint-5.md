# Sprint 5 — 10/12 a 13/12/2026

## Objetivo da Sprint
Ter a Caderneta Digital completa e integrada: front-end ligado à API real com login por perfil, lacunas da autenticação fechadas, documentação de execução no README e publicação online. Código até 12/12 às 18h; 13/12 para os últimos ajustes, a review e a entrega.
<!-- Proposta — a confirmar pela equipa (António facilita) -->

## Sprint Planning (10/12/2026)
- Itens que transitam da Sprint 4 por não estarem Done: #6 (pontos em falta), #10 (interface do histórico)

### Itens escolhidos (proposta)

| Issue | Parte | Responsável | Revisor |
|---|---|---|---|
| #6 | Página de login, mensagem genérica, logout, timeout de 15 min, bloqueio do admin em ocorrências/medidas | António | Valdniro |
| — | Interface de gestão de utilizadores (proposta) | António | Valdniro |
| #9 | Tipos de medida disciplinares no script SQL (advertência verbal, advertência escrita, tarefa educativa, suspensão, outra) | Josemar | Valdniro |
| #7, #8, #9 | Front-end ligado à API real (alunos, ocorrências, medidas, menu por perfil) | Valdniro | António |
| #10 | Interface do histórico do aluno | Valdniro | António |
| — | Instruções de execução no README | Valdniro | Josemar |
| — | Publicação online | Valdniro | António |

## Daily Scrum
<!-- Formato: Fiz · Vou fazer · Impedimentos. Uma linha por pessoa, no próprio dia. -->

### 10/12
- **António:** …
- **Josemar:** …
- **Valdniro:** Fiz: testei localmente o PR #36 (base de dados criada com o script, aplicação a arrancar); encontrei e corrigi o erro que impedia qualquer login (401 — perfil carregado fora de transação, commit 93467f0); merge dos PRs #32 a #36; tags sprint-3 e sprint-4 · Vou fazer: ligar o front-end à API real e ao login; página do histórico do aluno; instruções de execução no README · Impedimentos: Nenhum

### 11/12
- **António:** …
- **Josemar:** …
- **Valdniro:** …

### 12/12
- **António:** …
- **Josemar:** …
- **Valdniro:** …

### 13/12
- **António:** …
- **Josemar:** Fiz: apliquei as correções pedidas na revisão (tipos de medida 3 a 7 no script SQL; autoria de ocorrências e medidas pelo utilizador autenticado; validações nos serviços; 8 testes unitários em MedidaServiceTest; README e relatório de testes atualizados); mudei a palavra-passe do Postgres; testei localmente com PostgreSQL 18, com resultados no relatório de testes · Vou fazer: abrir o Pull Request de fix/josemar-correcoes-sprint5 e pedir revisão ao Valdniro · Impedimentos: os tipos de medida 3 a 7 não estavam na main, porque estavam num ramo sem merge; o formulário da página Medidas ainda não foi verificado
- **Valdniro:** …

## Sprint Review (13/12/2026)
- Objetivo da Sprint: …
- O que foi feito: …
- Itens Done: …
- Itens que voltam ao Product Backlog: …
- Feedback do Product Owner: …

## Retrospetiva (13/12/2026)
- **Correu bem:** …
- **A melhorar:** …
- **As ações da Sprint 4 foram cumpridas?** …

## Medidas de fluxo
| Medida | Valor |
|---|---|
| Throughput (itens de produto concluídos) | … |
| Cycle time médio | … dias |
| Work item age no fim da sprint | … |
| WIP no fim da sprint | … |

## Contribuições
| Membro | Contribuição | Issue / PR |
|---|---|---|
| António Nangikola | … | … |
| Josemar Da Silva | … | … |
| Valdniro Albino | … | … |
