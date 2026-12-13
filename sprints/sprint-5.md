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
- **António:** Fiz: revi a implementação da autenticação e do histórico individual dos alunos; identifiquei as pendências na associação das medidas às ocorrências e na disponibilização dos responsáveis; analisei as regras de acesso por perfil( dependências entre backend e frontend ) · Vou fazer: criar um endpoint que tem ligação entre os utilizadores e os responsáveis; implementar funcionalidades pendentes da autenticação e de ocorrências e medidas; página de login · Impedimentos: nenhum( registado à 13/12)
- **Josemar:** … Fiz: Avancei na documentação da arquitetura e do sistema (documentação técnica — visão geral do projeto, módulos, configuração e execução) e consolidei a estrutura e os relacionamentos do modelo de dados no esquema public da base caderneta_digital (tabelas, chaves primárias, chaves estrangeiras e regras de integridade).Farei: Concluir a revisão final da documentação técnica e do modelo de dados, e iniciar o relatório de testes com os cenários, critérios de validação e resultados iniciais. Impedimentos: Nenhum.
- **Valdniro:** Fiz: testei localmente o PR #36 (base de dados criada com o script, aplicação a arrancar); encontrei e corrigi o erro que impedia qualquer login (401 — perfil carregado fora de transação, commit 93467f0); merge dos PRs #32 a #36; tags sprint-3 e sprint-4 · Vou fazer: ligar o front-end à API real e ao login; página do histórico do aluno; instruções de execução no README · Impedimentos: Nenhum

### 11/12
- **António:** Fiz: criei a página de login e a página de gestão de utilizadores; identifiquei as alterações necessárias no histórico individual para associar cada medida à respectiva ocorrência; alterações necessárias para disponibilizar os responsáveis das medidas através de um endpoint específico · Vou fazer: testar o endpoint criado · Impedimentos: nenhum( registado à 13/12 )
- **Josemar:** … Fiz: Finalizei a documentação técnica e o modelo de dados, e concluí o relatório de testes com a consolidação dos casos de teste, resultados obtidos e pontos de validação pendentes.Farei: Prosseguir com as próximas entregas previstas do sprint, validações no ambiente e alinhamento de PRs / issues com a equipa.Impedimentos: Nenhum.
- **Valdniro:** (registado a 13/12) Fiz: liguei o front-end à API real (menu por perfil, alunos, ocorrências, medidas); ecrã de turmas; editar, desativar e reativar alunos; validações nos formulários (formato do n.º de processo, data de nascimento, duplicado 409); página do histórico do aluno com filtro por período; instruções de execução no README (PR #38 e #39) · Vou fazer: rever o PR #42 do António e integrar as correções do back-end · Impedimentos: endpoint de responsáveis e bloqueio do admin dependiam do #42

### 12/12
- **António:** Fiz: testei a endpoint GET /api/utilizadores/responsaveis · Vou fazer: testes gerais do projecto; conclusão do relatório; preparação para a entrega do projecto · Impedimentos: nenhum( registado à 13/12 )
- **Josemar:** … Fiz: Iniciei a validação técnica do projeto, acompanhei as atualizações da Sprint 5 no GitHub (PRs #37, #39, #41 e #42 e issues atribuídas) e preparei a revisão da documentação técnica, do modelo de dados e dos cenários de teste do relatório da Sprint 5. Farei: Concluir a revisão da documentação e dos testes, executar a compilação/verificação técnica do código Java com Maven e atualizar o estado dos casos de teste no relatório da Sprint 5.Impedimentos: Nenhum.
- **Valdniro:** (registado a 13/12) Fiz: revisão de código do PR #42 (resolvi o conflito no menu.js e identifiquei três pontos: admin vê o histórico, admin pode desativar-se, JSON "Sessão expirada"); correção da ordem das colunas apoio/ativo nos tipos de medida disciplinares (2a3fdfa); comecei os testes do #42 no browser; preparei um plano de testes dos fluxos para o António e o Josemar · Vou fazer: terminar os testes, integrar os PRs e corrigir o front-end depois do #42 · Impedimentos: o carregador do computador estragou a meio da manhã e só retomei a 13/12

### 13/12
- **António:** Fiz: testes no projecto; reportei erros aos membros do grupo · Vou fazer: fecho da Sprint 5 e entrega do projecto · Impedimentos: nenhum
- **Josemar:** Fiz: apliquei as c orreções pedidas na revisão (tipos de medida 3 a 7 no script SQL; autoria de ocorrências e medidas pelo utilizador autenticado; validações nos serviços; 8 testes unitários em MedidaServiceTest; README e relatório de testes atualizados); mudei a palavra-passe do Postgres; testei localmente com PostgreSQL 18, com resultados no relatório de testes · Vou fazer: abrir o Pull Request de fix/josemar-correcoes-sprint5 e pedir revisão ao Valdniro · Impedimentos: os tipos de medida 3 a 7 não estavam na main, porque estavam num ramo sem merge; o formulário da página Medidas ainda não foi verificado
- **Valdniro:** Fiz: revi e integrei os PRs #45, #44 e #43 (resolvendo os conflitos de documentação) e fechei o #41 (incluído no #45); correções do front-end no PR #46 (sessão e Sair em todas as páginas, redirecionamento para login.html, gravação dupla de ocorrências, mensagens de sucesso, XSS, responsável da medida) — CT-11 verificado; correções de segurança no PR #47 (admin bloqueado no histórico, login com cookie antigo) · Vou fazer: integrar #46 e #47 depois da revisão, fechar a Sprint 5 e preparar a defesa · Impedimentos: à espera de revisão do #46 e do #47

## Sprint Review (13/12/2026)
- Objetivo da Sprint: em parte foi cumprido( frontend ligado à API com login por perfil, conforme esperado )
- O que foi feito: README; lacunas da autenticação foram resolvidas
- Itens Done: #6 a #10, depois do merge #46 e #47
- Itens que voltam ao Product Backlog: de #19 à #22 e #25; sugestões das revisões
- Feedback do Product Owner: …

## Retrospetiva (13/12/2026)
- **Correu bem:** a integração acabou por estar completa e nas revisões de código surgiram erros reais antes de chegarem à main( login com 401, colunas apoio/ativo trocadas, admin a ver histórico); melhoria na segurança( autoria pela sessão, bloqueio por perfil, protecção contra XSS )
- **A melhorar:** o quadro não foi atualizado no tempo esperado; métricas de fluxo foram estimadas apenas, porque as PRs não estavam ligadas às issues.
- **As ações da Sprint 4 foram cumpridas?** ligar cada PR à sua respectiva issue( "Refs #n" ou "Closes #n" ); mover cartão no quadro ao abrir e ao integrar a PR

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
