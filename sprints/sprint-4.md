# Sprint 4 — 06/12 a 09/12/2026

## Objetivo da Sprint
Ter as funcionalidades essenciais a funcionar localmente: entrada por perfil, gestão de turmas e alunos, registo de ocorrências com vários alunos e medidas, com interfaces ligadas à API.
<!-- A confirmar pela equipa (António facilita) -->

## Sprint Planning (06/12/2026)
- Base: Plano de atividades de codificação e integração (António, 07/12)
- Itens que transitam da Sprint 3 por não estarem Done: #6, #7, #8

### Itens escolhidos

| Issue | Parte | Responsável | Revisor |
|---|---|---|---|
| — | Estrutura da base de dados (script SQL completo) | Josemar | Valdniro |
| #7 | Turmas e alunos — API | Josemar | Valdniro |
| #8 | Ocorrências com vários alunos — API | Josemar | Valdniro |
| #9 | Medidas — API | Josemar | Valdniro |
| #6 | Autenticação e acesso por perfil | António | Josemar |
| #10 | Histórico do aluno | António | Josemar |
| #7 | Interface de alunos (front-end) | Valdniro | António |
| #8 | Interface de ocorrências (front-end) | Valdniro | António |
| — | Integração e responsividade | Valdniro | António |

<!-- Revisores: a Sprint 4 repete a rotação da Sprint 2 -->

### Decisão técnica (08/12)
A interface passa de Thymeleaf (decisão 12) para HTML + CSS + JavaScript a consumir a API REST já desenvolvida, para aproveitar o backend feito e reduzir o risco no prazo.

## Daily Scrum
<!-- Formato: Fiz · Vou fazer · Impedimentos. Uma linha por pessoa, no próprio dia. -->

### 06/12
- **António:** …
- **Josemar:** …
- **Valdniro:** Fiz: nada no projeto · Vou fazer: rever as branches de código do Josemar · Impedimentos: o código da base de dados ainda não estava no GitHub (registado a 08/12)

### 07/12
- **António:** …
- **Josemar:** …
- **Valdniro:** Fiz: revisão das branches de código do Josemar (problemas encontrados: palavra-passe no repositório, script SQL sem tabelas, sem segurança); merge dos PRs das dailies e das correções · Vou fazer: estudar as interfaces e preparar o front-end · Impedimentos: script SQL sem as tabelas, a aplicação não arranca localmente (registado a 08/12)

### 08/12
- **António:** …
- **Josemar:** …
- **Valdniro:** Fiz: decisão do front-end com HTML/JavaScript a consumir a API; levantamento das dependências do front-end face ao backend e ao login, enviado ao grupo; tag sprint-2; registo do fecho da Sprint 3; repositório clonado e branch feat/front-alunos criada · Vou fazer: página de listagem e pesquisa de alunos e formulário de novo aluno · Impedimentos: aguardo o script SQL com as tabelas e o PR do Josemar

### 09/12
- **António:** …
- **Josemar:** …
- **Valdniro:** Fiz: páginas do front-end com dados fictícios — lista e pesquisa de alunos, novo aluno, registo de ocorrência com vários alunos e pessoas externas, menu por perfil e medidas com filtro por papel; PR do front-end aberto para revisão · Vou fazer: ligar as páginas à API quando a base de dados arrancar; integração com o login do António; instruções de execução no README · Impedimentos: o script SQL continua sem as tabelas, por isso a API não arranca localmente

## Sprint Review (09/12/2026)
- Objetivo da Sprint: …
- O que foi feito: …
- Itens Done: …
- Itens que voltam ao Product Backlog: …
- Feedback do Product Owner: …

## Retrospetiva (09/12/2026)
- **Correu bem:** …
- **A melhorar:** …
- **Ações para a Sprint 5:** …
- **As ações da Sprint 3 foram cumpridas?** …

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
