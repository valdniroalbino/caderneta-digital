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
- **Josemar:** … Fiz: Implementei na base de dados caderneta_digital (PostgreSQL 18.6, schema public) e respetiva camada aplicacional o registo das medidas educativas e disciplinares aplicadas, estruturando a tabela de catálogo tipo_medida (2 registos) e a entidade medida associada à ocorrencia e ao aluno (incluindo os campos tipo_medida_id, responsavel_id, alterado_por, estado, data_limite, observacoes, atualizado_em, descricao e data_inicio), bem como a verificação das chaves primárias (id), das restrições FOREIGN KEY e das regras de integridade referencial (ON UPDATE / ON DELETE). Farei: Implementar e validar amanhã (Dia 7) o acompanhamento e atualização do estado/evolução das medidas aplicadas (prazos, responsáveis, auditoria de alterações e integração com ocorrências e alunos). Impedimentos: Nenhum
- **Valdniro:** Fiz: nada no projeto · Vou fazer: rever as branches de código do Josemar · Impedimentos: o código da base de dados ainda não estava no GitHub (registado a 08/12)

### 07/12
- **António:** …
- **Josemar:** … Fiz: Implementei, validei e testei o acompanhamento das medidas aplicadas na base de dados caderneta_digital (PostgreSQL 18.6, schema public) e camadas associadas, cobrindo o controlo de estado, data_limite, data_inicio, responsavel_id, alterado_por, atualizado_em, observacoes e descricao na tabela medida em articulação com tipo_medida (2 registos), ocorrencia, ocorrencia_aluno e aluno, bem como a integridade das chaves primárias (id), das 13 restrições FOREIGN KEY e das regras ON UPDATE / ON DELETE. Farei: Dar seguimento às próximas etapas do planeamento e revisão final das entregas. Impedimentos: Nenhum
- **Valdniro:** Fiz: revisão das branches de código do Josemar (problemas encontrados: palavra-passe no repositório, script SQL sem tabelas, sem segurança); merge dos PRs das dailies e das correções · Vou fazer: estudar as interfaces e preparar o front-end · Impedimentos: script SQL sem as tabelas, a aplicação não arranca localmente (registado a 08/12)

### 08/12
- **António:** …
- **Josemar:** … Fiz: Executei testes integrados e revir o fluxo completo entre ocorrências, alunos e medidas aplicadas na base de dados caderneta_digital (PostgreSQL 18.6, schema public) e camadas associadas, verificando a coerência entre tipo_ocorrencia, ocorrencia, ocorrencia_aluno (com papel), ocorrencia_externo, tipo_medida e medida (incluindo estado, data_limite, data_inicio, responsavel_id, alterado_por, atualizado_em, observacoes e descricao), bem como a integridade referencial das chaves primárias (id), das 13 restrições FOREIGN KEY e das regras ON UPDATE / ON DELETE. Farei: Concluir amanhã (Dia 9) os ajustes finais identificados nos testes, a consolidação da documentação/limpeza de pendências no GitHub e a preparação do fecho da etapa. Impedimentos: Nenhum
- **Valdniro:** Fiz: decisão do front-end com HTML/JavaScript a consumir a API; levantamento das dependências do front-end face ao backend e ao login, enviado ao grupo; tag sprint-2; registo do fecho da Sprint 3; repositório clonado e branch feat/front-alunos criada · Vou fazer: página de listagem e pesquisa de alunos e formulário de novo aluno · Impedimentos: aguardo o script SQL com as tabelas e o PR do Josemar

### 09/12
- **António:** …
- **Josemar:** … Fiz: Apliquei os ajustes finais decorrentes dos testes e revisões de código, validei novamente a consistência dos dados e da integridade referencial na base caderneta_digital (PostgreSQL 18.6, schema public) nas 10 tabelas e 13 restrições FOREIGN KEY, e consolidei o estado das tarefas. Farei: Avançar para o planeamento e arranque da próxima fase/sprint da Caderneta Digital, finalizar documentação técnica, modelo de dados e relatório de testes. Impedimentos: Nenhum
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
