# Sprint 1 (ciclo 2) — 25/12 a 28/12/2026

## Objetivo da Sprint
Reforçar a segurança e a integridade dos dados: proteger as operações contra CSRF e XSS, bloquear de imediato utilizadores desativados, proteger os identificadores nos pedidos e validar as permissões de cada perfil, com testes de segurança.
<!-- Retirado do Plano de Ação Scrum Replaneado (25/12/2026 a 10/01/2027). 25/12 é feriado: o arranque efetivo é a 26/12. -->

## Sprint Planning (26/12/2026)

### Itens escolhidos

| Issue | Parte | Responsável | Pontos | Revisor |
|---|---|---|---|---|
| — | Bloqueio imediato de utilizadores desativados | Josemar | 3 | Valdniro |
| — | Validação e proteção de IDs e regras de acesso | Josemar | 2 | Valdniro |
| — | Proteção CSRF | António | 2 | Josemar |
| #56 | Corrigir XSS no front-end | Valdniro | 3 | António |
| — | Testes de segurança e permissões | António | 3 | Josemar |
| — | Rever permissões e visibilidade de ações na interface | Valdniro | 2 | António |

Revisores segundo a rotação da Sprint 1 do plano. Issues em falta: a criar por cada responsável.

## Daily Scrum
<!-- Formato: Fiz · Vou fazer · Impedimentos. Uma linha por pessoa, no próprio dia. -->

### 26/12
- **António:** Fiz: implementei a criação do token CSRF e preparei a integração com JavaScript · Vou fazer: integrar e testar a proteção nas páginas da aplicação · Impedimentos: nenhum( registado à 27/12 )
- **Josemar:** Fiz: publiquei no ramo `fix/sprint1-seguranca-integridade` e abri o PR #55, com o bloqueio imediato de utilizadores desativados (3 pts; `AtivoUserFilter` com 401 e invalidação da sessão), alterações em `SecurityConfig`, bloqueio da auto-desativação e validação de utilizador ativo em `OcorrenciaService` e `MedidaService`; iniciei a proteção de identificadores (2 pts); `MedidaServiceTest` 8/8. Vou fazer: apoiar a integração e os testes de segurança (27–28/12), rever PRs segundo a rotação e apoiar o fecho de `sprints/ciclo-2/sprint-1.md` e a tag `c2-sprint-1`. Impedimentos: nenhum.
- **Valdniro:** Fiz: corrigi o XSS no front-end — o esc() não escapava aspas, o que permitia injetar atributos HTML através do nome do aluno; passou a escapar & < > " ' nos 6 ficheiros JS e protegi os valores que entravam sem escape; testei com nomes maliciosos inseridos na BD local (issue #56, PR #57) · Vou fazer: rever as permissões e a visibilidade das ações na interface por perfil · Impedimentos: issues do ciclo 2 e sprints no campo de iteração do quadro ainda por criar

### 27/12
- **António:** Fiz: preparei testes de segurança e autorização por perfil · Vou fazer: executar os testes, corrigir os erros que encontrar e rever o código · Impedimentos: nenhum
- **Josemar:** Fiz: fechei tecnicamente a issue #60 com rastreabilidade ao PR #55 (MERGED), validei em localhost:8080 e repus coordenador@caderneta.ao para ativo = true no PostgreSQL 18, fiz a revisão comentada do PR #62 e alinhei o quadro com lembrete no Google Tasks · Vou fazer: confirmar aprovação externa e executar squash merge do PR #62, fechar/verificar a issue #61, validar permissões finais e conduzir a Sprint Review e Retrospective da Sprint 1 (sprints/ciclo-2/sprint-1.md e tag c2-sprint-1) · Impedimentos: proteção de branch na main exige 1 review externo no PR #62; sem status checks automatizados e atenção a XSRF-TOKEN expirado em testes manuais com curl
- **Valdniro:** Fiz: recriei o campo Sprint do quadro (tinha sido apagado) com as iterações do ciclo 2 e criei o campo «Sprint (ciclo 1)» para manter o histórico; analisei as permissões por perfil na interface e levei ao PO a dúvida sobre o acesso do admin a alunos e turmas · Vou fazer: implementar a revisão das permissões e da visibilidade na interface · Impedimentos: campo Sprint do quadro apagado; à espera da resposta do PO sobre o acesso do admin.

### 28/12
- **António:** Fiz: testes de segurança, verificação das permissões e revi as alterações da Sprint 1(ciclo 2)  · Vou fazer: concluir os testes e realizar o fecho da Sprint 1 · Impedimentos: preciso da confirmação de que a PR #66 criada pelo Valdniro está pronta para assim aprovar.
- **Josemar:** (registado a 29/12) Fiz: Trabalhei no bloqueio de ROLE_ADMINISTRADOR (403) para as rotas de alunos e turmas (SecurityConfig.java, branch fix/c2-bloqueio-admin-alunos-turmas), recuperei a branch após o incidente do PR #68 (fechado) e abri o PR #69 (50c2755, MedidaServiceTest verde 8/8) · Vou fazer: Acompanhar a revisão e merge do PR #69 na main (verificando a ordem face a /api/alunos/*/historico), limpar a branch local e fechar o rastreamento do Ciclo 2 · Impedimentos: Nenhum
- **Valdniro:** Fiz: testei a revisão de permissões na interface (páginas sem permissão voltam ao menu com aviso, 401/403 tratados à parte, admin sem "Desativar" na própria conta) e marquei o PR #66 como pronto para revisão; a regra para o admin em alunos e turmas ficou decidida pelo PO (opção A) · Vou fazer: participar na Review e na Retrospetiva da Sprint 1 e criar a tag c2-sprint-1 · Impedimentos: o bloqueio do admin em alunos e turmas no back-end (item do Josemar) ainda não foi iniciado


## Sprint Review (28/12/2026)
- Objetivo da Sprint: melhorar a segurança da Caderneta Digital, reduzindo vulnerabilidades e reforçando os mecanismos de autenticação e autorização, de modo a garantir que cada utilizador aceda apenas aos recursos permitidos pelo seu perfil. 
- O que foi feito: XSS no front-end; permissões e visibilidade; implementação CSRF; bloqueio de utilizadores de imediato.
- Itens Done: #57, #59, #62, #66
- Itens que voltam ao Product Backlog: nenhum
- Feedback do Product Owner: …

## Retrospetiva (28/12/2026)
- **Correu bem:** PRs ligados às issues, com testes.
- **A melhorar:** Criar a issue antes de começar cada tarefa.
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
<<<<<<< HEAD
| António Nangikola | Implementação CSRF | #59 | revisão do #66 |
| Josemar Da Silva | Bloqueio de utilizadores desativados; Validação de IDs e acesso; Bloqueio ROLE_ADMINISTRADOR | #60; #69; #70 | revisão do #62 |
| Valdniro Albino | XSS; Permissões | #56/#57; #65/#66 | revisão do #55 |
=======
| António Nangikola | … | … | … |
| Josemar Da Silva | … | … | … |
| Valdniro Albino | … | … | … |

Josemar: Fiz: Trabalhei no bloqueio de ROLE_ADMINISTRADOR (403) para as rotas de alunos e turmas (SecurityConfig.java, branch fix/c2-bloqueio-admin-alunos-turmas), recuperei a branch apos o incidente do PR #68 (fechado) e abri o PR #69 (50c2755, MedidaServiceTest verde 8/8) · Vou fazer: Acompanhar a revisao e merge do PR #69 na main (verificando a ordem face a /api/alunos/*/historico), limpar a branch local e fechar o rastreamento do Ciclo 2 · Impedimentos: Nenhum
>>>>>>> cc5359c (docs(sprint-1): registar daily de 28/12 para Josemar)
