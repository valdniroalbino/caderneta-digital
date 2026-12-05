# Processo da equipa — Caderneta Digital do Coordenador de Turno

> Acordo de trabalho do grupo (resultados da Parte I do Lab #02). Todos o seguem durante o projecto.
> Cada secção é preenchida pelo responsável, num ramo e PR próprios (ex.: `docs/atividade-4`).
> Indicar sempre a fonte junto do resultado.

| Secção | Actividade | Responsável | Estado |
|---|---|---|---|
| Valores do grupo | 1 | Josemar | Por fazer |
| Equipa | 2 | António | Por fazer |
| Eventos | 3 | António e Valdniro | Por fazer |
| Objectivo do Produto e Definição de Pronto | 4 | Valdniro | feito |
| Regras do quadro | 5 | Josemar | Por fazer |
| Desafio a vigiar | 6 | Josemar | Por fazer |
| Como combinamos o Scrum e o Kanban | 7 | António | Por fazer |
| Ferramentas | 7 | António | Por fazer |
| Regras de uso da IA | 8 | António | Por fazer |

---

## Valores do grupo
<!--
Actividade 1 — Responsável: Josemar
Entregar: tabela com 4 linhas (um valor do Manifesto por linha) + 1 parágrafo
a explicar, com um dos exemplos, porque «mais do que» não significa «em vez de».
Fonte: agilemanifesto.org
-->
| Valor do Manifesto Ágil | Decisão concreta do grupo | O que continua a ter valor no lado direito |
|---|---|---|
| Indivíduos e interacções mais do que processos e ferramentas | | |
| Software em funcionamento mais do que documentação abrangente | | |
| Colaboração com o cliente mais do que negociação contratual | | |
| Responder à mudança mais do que seguir um plano | | |

**«Mais do que» não significa «em vez de»:**

**Fonte:**

## Equipa
<!--
Actividade 2 — Responsável: António
Entregar: tabela (membro, responsabilidade, tarefas concretas no projecto) +
1 parágrafo: o que muda por o Scrum Guide 2020 falar em responsabilidades
(accountabilities) e não em papéis.
Fonte: The Scrum Guide 2020, secção «Scrum Team»
-->
| Membro | Responsabilidade | Tarefas concretas no projecto |
|---|---|---|
| António Nangikola | Scrum Master | Facilitar os eventos Scrum, acompanhar o quadro Kanban, organizar as Dailies, acompanhar Sprints, apoiar a equipa na remoção de impedimentos e garantir a atualização da documentação do processo. |
| Josemar Da Silva | Product Owner | Gerir e priorizar o Product Backlog, esclarecer os requisitos, definir as prioridades do produto e validar se as funcionalidades desenvolvidas correspondem às necessidades do projecto. |
| Valdniro Albino | Developer | Participar na análise, modelação, desenvolvimento, testes e integração da aplicação, apoiar as decisões técnicas e colaborar na implementação das funcionalidades. |

**Responsabilidades vs papéis:**
No Scrum, o Scrum Guide 2020 utiliza o termo responsabilidades (accountabilities) em vez de papéis (roles). Esta escolha destaca que cada membro da Scrum Team possui responsabilidades específicas pelas quais deve responder, e não apenas uma posição ou função dentro da equipa. No nosso projeto, António assume a responsabilidade de Scrum Master, Josemar assume a responsabilidade de Product Owner e Valdniro integra os Developers. Apesar desta distribuição, todos os membros colaboram para alcançar os objetivos do produto, partilhando a responsabilidade pelo desenvolvimento e pela qualidade da solução.

**Fonte:**
Fonte: SCHWABER, Ken; SUTHERLAND, Jeff. The Scrum Guide: The Definitive Guide to Scrum: The Rules of the Game. Novembro de 2020, secção “Scrum Team”. 
## Eventos
<!--
Actividade 3 — Responsáveis: António e Valdniro
Entregar: tabela dos 5 eventos + justificação das durações escolhidas e das
adaptações (ex.: reunião diária escrita; revisão e retrospectiva na mesma sessão).
Lembrar: sprints de 4 dias reais (2 semanas simuladas).
Fonte: The Scrum Guide 2020, secção «Scrum Events»
-->
| Evento | Propósito | Quem participa | Duração máx. no Guia (sprint de 1 mês) | Duração escolhida | O que sai do evento |
|---|---|---|---|---|---|
| Sprint | | | | | |
| Planeamento da Sprint (Sprint Planning) | | | | | |
| Reunião diária (Daily Scrum) | | | | | |
| Revisão da Sprint (Sprint Review) | | | | | |
| Retrospectiva da Sprint (Sprint Retrospective) | | | | | |

**Justificação das durações e adaptações:**

**Regra de revisão de código:** cada PR é aprovado pelo revisor da sprint (tabela do plano de acção) em até 3 horas; PRs de eventos são aprovados no próprio dia. Se o revisor não responder no prazo, o terceiro membro aprova.

**Fonte:**

## Objectivo do Produto e Definição de Pronto
<!--
Actividade 4 — Responsável: Valdniro
Entregar: os 3 textos + explicação (com base no Guia) de porque cada artefacto
tem um compromisso e o que acontece a um item que não cumpre a Definição de Pronto.
Fonte: The Scrum Guide 2020, secção «Scrum Artifacts»
-->
### Objectivo do Produto
Disponibilizar aos coordenadores de turno de uma escola do ensino médio industrial uma aplicação web responsiva que centralize, num único sítio, os dados dos alunos, das turmas, das ocorrências e das medidas aplicadas, substituindo cadernos e folhas dispersas e permitindo consultar rapidamente o histórico de qualquer aluno.

### Objectivo da Sprint 1
Estabelecer o acordo de trabalho da equipa (processo.md) e a base de colaboração no GitHub (repositório e quadro públicos, com as cinco sprints), para que, a partir da Sprint 2, o trabalho sobre o produto possa ser planeado, acompanhado e revisto de forma transparente.

### Definição de Pronto
Um item só está pronto quando:
1. Cumpre todos os critérios de aceitação da sua issue.
2. Foi feito num ramo próprio e juntado à main por um pedido de integração que fecha a issue («Closes #n»).
3. O pedido de integração foi revisto e aprovado por um membro que não é o autor.
4. Código: a aplicação executa localmente sem erros seguindo o README e os testes da funcionalidade passam.
5. Interface: funciona no computador e no telemóvel, tem etiquetas nos campos, pode ser usada só com o teclado e tem contraste suficiente.
6. Usa apenas dados fictícios.
7. Documentação: indica as fontes e o uso de IA, se houve.
8. A issue está na coluna «Concluído» do quadro.

### Porque cada artefacto tem um compromisso
Segundo o Scrum Guide 2020, cada artefacto tem um compromisso que lhe dá transparência e foco e serve de referência para medir o progresso:
- **Lista do Produto → Objectivo do Produto:** dá a direcção de longo prazo e permite decidir a ordem dos itens.
- **Lista da Sprint → Objectivo da Sprint:** dá foco à sprint e deixa flexibilidade nas tarefas, desde que o objectivo se mantenha.
- **Incremento → Definição de Pronto:** define a qualidade mínima de tudo o que é entregue; só o que a cumpre conta como incremento.

### Item que não cumpre a Definição de Pronto
Não faz parte do incremento: não pode ser apresentado na Revisão da Sprint nem entregue. Volta à Lista do Produto, onde o Product Owner decide de novo a sua posição. Não existe «quase pronto», e a equipa não baixa a Definição de Pronto para o item passar.
**Fonte:**
Schwaber, K.; Sutherland, J. *The Scrum Guide*, 2020, secção «Scrum Artifacts». Rascunho redigido com apoio de IA (Claude) e revisto pela equipa.
## Eventos
<!--
Actividade 3 — Responsáveis: António e Valdniro
Entregar: tabela dos 5 eventos + justificação das durações escolhidas e das
adaptações (ex.: reunião diária escrita; revisão e retrospectiva na mesma sessão).
Lembrar: sprints de 4 dias reais (2 semanas simuladas).
Fonte: The Scrum Guide 2020, secção «Scrum Events»
-->
| Evento | Propósito | Quem participa | Duração máx. no Guia (sprint de 1 mês) | Duração escolhida | O que sai do evento |
|---|---|---|---|---|---|
| Sprint | | | | | |
| Planeamento da Sprint (Sprint Planning) | | | | | |
| Reunião diária (Daily Scrum) | | | | | |
| Revisão da Sprint (Sprint Review) | | | | | |
| Retrospectiva da Sprint (Sprint Retrospective) | | | | | |

**Justificação das durações e adaptações:**

**Regra de revisão de código:** cada PR é aprovado pelo revisor da sprint (tabela do plano de acção) em até 3 horas; PRs de eventos são aprovados no próprio dia. Se o revisor não responder no prazo, o terceiro membro aprova.

**Fonte:**

## Objectivo do Produto e Definição de Pronto
<!--
Actividade 4 — Responsável: Valdniro
Entregar: os 3 textos + explicação (com base no Guia) de porque cada artefacto
tem um compromisso e o que acontece a um item que não cumpre a Definição de Pronto.
Fonte: The Scrum Guide 2020, secção «Scrum Artifacts»
-->
### Objectivo do Produto
Disponibilizar aos coordenadores de turno de uma escola do ensino médio industrial uma aplicação web responsiva que centralize, num único sítio, os dados dos alunos, das turmas, das ocorrências e das medidas aplicadas, substituindo cadernos e folhas dispersas e permitindo consultar rapidamente o histórico de qualquer aluno.

### Objectivo da Sprint 1
Estabelecer o acordo de trabalho da equipa (processo.md) e a base de colaboração no GitHub (repositório e quadro públicos, com as cinco sprints), para que, a partir da Sprint 2, o trabalho sobre o produto possa ser planeado, acompanhado e revisto de forma transparente.

### Definição de Pronto
Um item só está pronto quando:
1. Cumpre todos os critérios de aceitação da sua issue.
2. Foi feito num ramo próprio e juntado à main por um pedido de integração que fecha a issue («Closes #n»).
3. O pedido de integração foi revisto e aprovado por um membro que não é o autor.
4. Código: a aplicação executa localmente sem erros seguindo o README e os testes da funcionalidade passam.
5. Interface: funciona no computador e no telemóvel, tem etiquetas nos campos, pode ser usada só com o teclado e tem contraste suficiente.
6. Usa apenas dados fictícios.
7. Documentação: indica as fontes e o uso de IA, se houve.
8. A issue está na coluna «Concluído» do quadro.

### Porque cada artefacto tem um compromisso
Segundo o Scrum Guide 2020, cada artefacto tem um compromisso que lhe dá transparência e foco e serve de referência para medir o progresso:
- **Lista do Produto → Objectivo do Produto:** dá a direcção de longo prazo e permite decidir a ordem dos itens.
- **Lista da Sprint → Objectivo da Sprint:** dá foco à sprint e deixa flexibilidade nas tarefas, desde que o objectivo se mantenha.
- **Incremento → Definição de Pronto:** define a qualidade mínima de tudo o que é entregue; só o que a cumpre conta como incremento.

### Item que não cumpre a Definição de Pronto
Não faz parte do incremento: não pode ser apresentado na Revisão da Sprint nem entregue. Volta à Lista do Produto, onde o Product Owner decide de novo a sua posição. Não existe «quase pronto», e a equipa não baixa a Definição de Pronto para o item passar.
**Fonte:**
Schwaber, K.; Sutherland, J. *The Scrum Guide*, 2020, secção «Scrum Artifacts». Rascunho redigido com apoio de IA (Claude) e revisto pela equipa.

## Regras do quadro
<!--
Actividade 5 — Responsável: Josemar
Entregar: imagem do quadro + as 3 práticas do Kanban e como aparecem no quadro +
descrição das colunas (o que significa um item estar em cada uma) +
justificação do limite de trabalho em curso (WIP) da coluna «Em curso».
Fonte: The Kanban Guide; GitHub Docs «Customizing the board layout»
-->
### Práticas do Kanban no quadro

### Colunas e significado
| Coluna | Um item está aqui quando… |
|---|---|
| Por fazer | |
| Em curso | |
| Concluído | |

### Limite de trabalho em curso

**Fonte:**

## Desafio a vigiar
<!--
Actividade 6 — Responsável: Josemar. Rever em TODAS as retrospectivas.
Entregar: 2 benefícios e 2 desafios do estudo + o desafio que esperamos
enfrentar e o que vamos fazer para o reduzir, citando o artigo.
Fonte: Ahmad, Markkula e Oivo (2013), SEAA
-->
**Benefícios relatados:**

**Desafios relatados:**

**Desafio que vamos vigiar e como o reduzimos:**

**Revisões nas retrospectivas:**
| Sprint | Ponto de situação |
|---|---|
| 1 | |
| 2 | |
| 3 | |
| 4 | |
| 5 | |

**Fonte:**

## Como combinamos o Scrum e o Kanban
<!--
Actividade 7 — Responsável: António
Entregar: tabela comparativa + texto: o que vem do Scrum, o que vem do Kanban
e como as medidas de fluxo apoiam os eventos (ex.: reunião diária, retrospectiva).
Fonte: The Kanban Guide for Scrum Teams; The Scrum Guide 2020; The Kanban Guide
-->
| Aspecto | Scrum | Kanban |
|---|---|---|
| Ritmo das entregas | | |
| Responsabilidades | | |
| Mudanças a meio do ciclo | | |
| Medidas usadas | | |

**A nossa combinação:**

**Fonte:**

## Ferramentas
<!--
Actividade 7 — Responsável: António
Cada ferramenta adicional deve funcionar, ser usada por todos e ter evidência no relatório.
-->
| Ferramenta | Para que a usamos | Porquê |
|---|---|---|
| Git e GitHub | Controlo de versões, ramos, PRs e revisão | Obrigatório |
| GitHub Projects | Quadro Kanban | Obrigatório |
| | | |

## Regras de uso da IA
<!--
Actividade 8 — Responsável: António
Entregar: ferramenta, data, pergunta («Quais são os papéis do Scrum e os seus
eventos?»), resposta, e pelo menos 1 diferença/omissão/termo desactualizado com
a secção do Guia que o comprova. Depois: como o grupo verifica código e texto da IA.
Fonte: The Scrum Guide 2020
-->
### Verificação de uma resposta de IA
- **Ferramenta:**
- **Data:**
- **Pergunta:** Quais são os papéis do Scrum e os seus eventos?
- **Resposta obtida:**
- **Análise (com secção do Guia):**

### Como verificamos o que a IA produz

**Fonte:**
