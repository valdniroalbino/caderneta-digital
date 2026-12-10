# Sprint 3 — 02/12 a 05/12/2026

## Objetivo da Sprint
Ter a Caderneta Digital a funcionar localmente, com entrada por perfil, gestão de turmas e alunos e registo de ocorrências com vários alunos.
<!-- Confirmar ou ajustar o texto na Planning -->

## Sprint Planning (02/12/2026)
- Duração: 45 min
- Presentes: António Nangikola, Josemar Da Silva, Valdniro Albino
- Organizar novas tarefas na lista de produto, validar as prioridades com a equipa e definir as atividades de acordo com a capacidade de execução de cada membro.

### Itens escolhidos

| Issue | História | Responsável | Revisor |
|---|---|---|---|
| — | Estrutura inicial do projeto (Spring Boot + PostgreSQL) | Valdniro | Josemar |
| #6 | Entrar no sistema com acesso por perfil | Valdniro | Josemar |
| #7 | Gerir turmas e alunos | Josemar | … |
| #8 | Registar ocorrências com vários alunos | António | … |

<!-- Revisores: a Sprint 3 repete a rotação da Sprint 1 -->

### Fora desta sprint (ficam em "Não planeado")
- RF05 — alterar a própria palavra-passe
- RF17 — listar medidas pendentes ou em atraso
- Gestão dos tipos de ocorrência e de medida pelo administrador
- Pedidos posteriores: encarregados e contactos, relatórios, reuniões, notificações

## Decisões tomadas antes da sprint

### Decisões do Product Owner (02/12)
| # | Questão | Decisão |
|---|---|---|
| 1 | Gravidade | Leve, grave e muito grave (valores fixos) |
| 2 | Tipos de ocorrência | Tabela editável pelo administrador, com lista inicial |
| 3 | Papel do aluno | Autor, vítima ou testemunha (externos: interveniente ou testemunha) |
| 4 | Quem recebe medida | Só o autor; a vítima só recebe apoio; a testemunha não recebe |
| 5 | Responsável pela medida | Sempre um utilizador do sistema |
| 6 | Perfil Direção | Fora do produto mínimo |
| 7 | Vários coordenadores | Sim, todos veem todos os alunos |
| 8 | Fim de sessão | Aos 15 minutos sem atividade |
| 9 | Ordem dos posteriores | Encarregados e contactos → relatórios → reuniões → notificações |
| — | Propostas | RF05 e RF17 entram; RF24 fica de fora |

Confirmado também: testemunhas e intervenientes externos registados como texto; 6 tipos de medida; a ocorrência pode ser editada, com registo de quem alterou e quando; não se guarda o histórico de turmas do aluno (limitação do produto mínimo).

### Decisões da equipa
| # | Questão | Decisão |
|---|---|---|
| 11 | Tecnologia | Java 21 + Spring Boot 3 + PostgreSQL; publicação no Render + Neon |
| 12 | Interface | Thymeleaf (MVC numa só aplicação) |
| 12b | Tipos de ocorrência e de medida | Tabelas na base de dados |
| 13 | Definição de Pronto para código | Ver abaixo |
| 14 | Divisão | Ver a tabela de itens escolhidos |
| — | Coluna do quadro | "Lista do produto" passa a "Não planeado" (itens do Product Backlog ainda não escolhidos para uma sprint) |
| — | Dailies | Um abre o PR, os outros fazem commit na mesma branch; aprova quem não é autor |
| — | Revisores | A Sprint 3 repete a rotação da Sprint 1; a Sprint 4 repete a da Sprint 2 |

### Definição de Pronto (código)
- [ ] Compila e corre localmente
- [ ] Cumpre os critérios de aceitação da issue
- [ ] Pelo menos 1 teste unitário (JUnit) por serviço
- [ ] PR revisto e aprovado por 1 colega
- [ ] Sem palavras-passe ou chaves no repositório (variáveis de ambiente)
- [ ] README atualizado se mudar a forma de correr o projeto

## Daily Scrum
<!-- Formato: Fiz · Vou fazer · Impedimentos. Uma linha por pessoa, no próprio dia. -->

### 02/12
- **António:** Fiz: Analisei as decisões do PO e da equipa para a Sprint 3; Identifiquei as alterações necessárias na issue #8; Analisei as novas tarefas a adicionar à lista de produto. · Vou fazer: Registar as decisões no GitHub e organizar as issues no "Não planeado". · Impedimentos: Nenhum.
- **Josemar:** - Fiz:  Resolvi os 8 pontos da atualização para a Sprint 3 da Caderneta Digital, desde a implementação do novo modelo de dados (com papéis de ocorrência e regras de apoio) e ajustes documentais nos requisitos e respostas do PO até à definição técnica da base de dados, configuração de segurança e Spring Boot, alinhamento da equipa, ordenação das issues no quadro Kanban e submissão do modelo via Pull Request no GitHub — compilando tudo no resumo da sprint. Criei e populei a base caderneta_digital no PostgreSQL 18 (validando os tipos iniciais em tipo_ocorrencia), guardei o script em Base-dados/Base-de-dados.sql, criei o src/main/resources/application.properties (ddl-auto=validate) e fiz o commit inicial no ramo feat/sprint3-bd-turmas. Farei: Avançar amanhã (03/12) na implementação das entidades, camadas e controladores da gestão de turmas e alunos em Java com Spring Boot, mantendo o alinhamento da equipa e o acompanhamento pelo quadro Kanban / Pull Requests. Impedimentos: Nenhum

- **Valdniro:** Fiz: lista de dúvidas para o PO e propostas da equipa (tecnologia, interface, DoD para código, divisão da Sprint 3); revisão do modelo de dados e das respostas do PO; criação do sprint-3.md com as decisões · Vou fazer: atualizar os critérios das issues #6, #8 e #9 e criar as issues novas (RF05, RF17, gestão de tipos, pedidos posteriores) · Impedimentos: nenhum

### 03/12
- **António:** Fiz: trabalhei na documentação do projeto, na secção da equipa e dos eventos · Vou fazer: concluir a tabela dos eventos Scrum e justificar e justificar as adaptações feitas pela equipa · Impedimentos: nenhum (registado a 06/12)
- **Josemar:** … Fiz: Dei seguimento à tarefa de implementar a estrutura da base de dados e a gestão de turmas sobre a base caderneta_digital no PostgreSQL (schema public, 10 tabelas — perfil, utilizador, turma, aluno, tipo_ocorrencia, ocorrencia, ocorrencia_aluno, ocorrencia_externo, tipo_medida, medida — e 13 restrições FOREIGN KEY com regras de integridade referencial e ON UPDATE / ON DELETE), avançando na estruturação e implementação das entidades, camadas e controladores da gestão de turmas e alunos em Java com Spring Boot. Farei: Consolidar as restantes entregas previstas da Sprint 3 (validação/refinamento da gestão de turmas e alunos, regras e testes associadas às ocorrências/medidas e sincronização final no ramo/PR). Impedimentos: Nenhum
- **Valdniro:** Fiz: verifiquei as issues #6, #8 e #9, atualizadas pelo Josemar com as decisões do PO · Vou fazer: criar as issues novas e preparar o ambiente para o código · Impedimentos: nenhum (registado a 04/12)

### 04/12
- **António:** Fiz: Organizei a documentação sobre a combinação de Scrum e Kanban, ferramentas e utilização de IA · Vou fazer: Rever e concluir as secções atribuídas no processo.md · Impedimentos: Nenhum (registado 06/12)
- **Josemar:** … Fiz: Implementei na base de dados caderneta_digital (PostgreSQL 18.6, schema public) e respetiva camada aplicacional o registo de ocorrências e as relações com alunos — abrangendo o catálogo tipo_ocorrencia (8 registos), a tabela ocorrencia (com tipo_ocorrencia_id, gravidade, descricao, registado_por, alterado_por, ocorrido_em, alterado_em e local), a associação ocorrencia_aluno (ligando ocorrencia a aluno com o papel do aluno) e ocorrencia_externo (ligando intervenientes externos com papel, observacoes e contacto), bem como o alinhamento das chaves primárias (id), restrições FOREIGN KEY e regras de integridade ON UPDATE / ON DELETE. Farei: Executar e validar amanhã (Dia 5) os testes de criação, associação e integridade do registo de ocorrências e relações com alunos, bem como a articulação com medida / tipo_medida. Impedimentos: Nenhum
- **Valdniro:** Fiz: verificação do repositório e levantamento das lacunas das Sprints 1 a 3, com as tarefas distribuídas por membro; criação da issue "Pesquisar e filtrar ocorrências" (RF14) · Vou fazer: correções das Sprints 1 e 2, histórias de utilizador em docs/ e preparação do ambiente Spring Boot · Impedimentos: aguardo o push da branch da base de dados do Josemar

### 05/12
- **António:** Fiz: - · Vou fazer: Autenticação por passwords · Impedimentos: Aguardando o push de Josemar e o PR da base de dados (registado a 08/12)
- **Josemar:** … Fiz: Testei e validei o registo de ocorrências e as relações com alunos na base caderneta_digital (PostgreSQL 18.6, schema public), verificando o funcionamento de tipo_ocorrencia, ocorrencia, ocorrencia_aluno (incluindo o papel na relação entre ocorrencia e aluno) e ocorrencia_externo, a ligação com medida e tipo_medida (2 registos) e o comportamento das chaves primárias (id), das 13 restrições FOREIGN KEY e das regras ON UPDATE / ON DELETE. Farei: Prosseguir com as próximas entregas previstas no planeamento. Impedimentos: Nenhum
- **Valdniro:** Fiz: nada no projeto (dia dedicado a outras cadeiras) · Vou fazer: rever os PRs pendentes e preparar o front-end · Impedimentos: aguardo o push e o PR da base de dados do Josemar (registado a 08/12)

## Sprint Review (05/12/2026)
> Não houve reunião a 05/12. Revisão registada a 08/12 por Valdniro, com base no estado do repositório e do quadro, e confirmada pela equipa através da aprovação deste PR.

- **Objetivo da Sprint:** não atingido. A aplicação não ficou a funcionar localmente a partir da `main`.
- **O que foi feito:**
  - Decisões do PO e da equipa registadas neste ficheiro (02/12)
  - Critérios das issues #6, #8 e #9 atualizados com as decisões do PO
  - Novas issues no Product Backlog: RF05, RF17, gestão de tipos, pedidos posteriores e RF14
  - Modelo de dados atualizado e respostas do PO (Josemar)
  - Histórias de utilizador em `docs/` e correções das Sprints 1 e 2 (Valdniro)
  - Documentação das secções Equipa, Eventos, Scrum + Kanban, Ferramentas e IA iniciada (António)
  - Código da base de dados, turmas, alunos, ocorrências e medidas em branches (`feat/sprint3-bd-turmas-alunos`, `feat/sprint3-ocorrencias-medidas`), sem PR
- **Itens Done:** nenhum item de produto. O código não entrou na `main` nem cumpre a Definição de Pronto: não há PR revisto, a palavra-passe está no repositório e o script SQL não tem as tabelas.
- **Itens que voltam ao Product Backlog:** #6, #7 e #8 transitam para a Sprint 4.
- **Feedback do Product Owner:** …

## Retrospetiva (05/12/2026)
> Registada a 08/12 por Valdniro e confirmada pela equipa através da aprovação deste PR.

- **Correu bem:**
  - Todas as dúvidas foram esclarecidas e registadas antes de começar o código
  - O PO respondeu às questões e manteve as issues atualizadas
  - O Product Backlog ficou completo e ordenado
- **A melhorar:**
  - Trabalho feito em branches locais e no WhatsApp sem entrar no GitHub por PR
  - Dois membros trabalharam nas mesmas issues sem avisar
  - Dailies em falta ou registadas com atraso
  - O plano de 07/12 mudou as responsabilidades sem atualizar a Planning
- **Ações para a Sprint 4:**
  1. Todo o código entra por PR revisto até ao fim do dia em que é feito
  2. Cada um atribui-se às suas issues no quadro antes de começar
  3. A daily é registada no próprio dia

## Medidas de fluxo
| Medida | Valor |
|---|---|
| Throughput (itens de produto concluídos) | 0 |
| Cycle time médio | — (nenhum item concluído) |
| Work item age no fim da sprint | #6, #7 e #8: 4 dias em curso (02/12 a 05/12) |
| WIP no fim da sprint | 3 itens em curso, todos transitam para a Sprint 4 |

## Contribuições
| Membro | Contribuição | Issue / PR |
|---|---|---|
| António Nangikola | Revisão de lacunas das Sprints 1 a 3; Acompanhamento da documentação | … |
| Josemar Da Silva | … | … |
| Valdniro Albino | Registo das decisões do PO e da equipa no sprint-3.md; lista de dúvidas para o PO; verificação das issues #6, #8 e #9; criação da issue RF14; levantamento das lacunas das Sprints 1 a 3; correções das Sprints 1 e 2; histórias de utilizador em docs/; registo da revisão e da retrospetiva | PR #23, #26, #27; issue RF14 | Valdniro Albino | … | … |
