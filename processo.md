# Processo da equipa — Caderneta Digital do Coordenador de Turno

> Acordo de trabalho do grupo (resultados da Parte I do Lab #02). Todos o seguem durante o projecto.
> Cada secção é preenchida pelo responsável, num ramo e PR próprios (ex.: `docs/atividade-4`).
> Indicar sempre a fonte junto do resultado.

| Secção | Actividade | Responsável | Estado |
|---|---|---|---|
| Valores do grupo | 1 | Josemar | Feito |
| Equipa | 2 | António | Feito |
| Eventos | 3 | António e Valdniro | Feito |
| Objectivo do Produto e Definição de Pronto | 4 | Valdniro | feito |
| Regras do quadro | 5 | Josemar | Feito |
| Desafio a vigiar | 6 | Josemar | Feito |
| Como combinamos o Scrum e o Kanban | 7 | António | Feito |
| Ferramentas | 7 | António | Feito |
| Regras de uso da IA | 8 | António | Feito |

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
| Indivíduos e interacções mais do que processos e ferramentas | Cada item do Sprint Planning tem um responsável e um revisor diferentes, fazemos dailies no formato «Fiz · Vou fazer · Impedimentos» e os Pull Requests são revistos por outro membro da equipa. | O Git, os Pull Requests e o quadro do GitHub dão-nos uma forma comum de nos organizarmos e de deixar registo do que cada um fez. |
| Software em funcionamento mais do que documentação abrangente | Publicámos a aplicação online (Render e Neon) para a poder testar e mostrar a funcionar, e o relatório de testes só marca «Aprovado» o que foi mesmo executado. | Mantemos a documentação técnica, o modelo de dados e o relatório de testes na pasta `docs/`, porque explicam o sistema a quem o vai manter ou avaliar. |
| Colaboração com o cliente mais do que negociação contratual | Registámos as decisões do Product Owner (documento de respostas da Sprint 3) e a Sprint Review da Sprint 5 inclui o feedback do PO sobre o que aceita como Done. | As histórias de utilizador e a Definição de Pronto continuam escritas, para o PO e a equipa terem o mesmo entendimento do que é «pronto». |
| Responder à mudança mais do que seguir um plano | Na Sprint 5 mudámos o login de HTTP Basic para formulário com sessão, em vez de manter o que estava planeado antes. | O Objectivo da Sprint e o Sprint Planning continuam a dar direcção, e as mudanças entram pelo Product Backlog e pelo PO. |

**«Mais do que» não significa «em vez de»:** Valorizar o software em funcionamento mais do que a documentação não quer dizer deixar de documentar. Um exemplo do nosso projecto: a primeira versão do relatório de testes dava os tipos de medida 3 a 7 como presentes no script SQL, mas só existiam num ramo sem merge. Em vez de deitarmos o relatório fora, corrigimo-lo: passou a marcar «Aprovado» só o que foi corrido e a deixar «Não executado» o que não foi (por exemplo, o CT-02). A documentação ficou, mas ligada ao que está verificado.

**Fonte:** Manifesto para o Desenvolvimento Ágil de Software (2001), agilemanifesto.org.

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
| Sprint | Criar um incremento de valor e alcançar o objectivo da Sprint | Scrum Team | 1 mês | 4 dias  | Incremento do produto |
| Planeamento da Sprint (Sprint Planning) | Definir o que será desenvolvido e como será realizado | Scrum Team | 8 horas | 1 hora | Objectivo da Sprint e Sprint Backlog |
| Reunião diária (Daily Scrum) | Inspeccionar o progresso e adaptar o plano de trabalho | Developers | 15 minutos | 15 minutos | Plano de trabalho para o próximo dia |
| Revisão da Sprint (Sprint Review) | Inspeccionar o resultado da Sprint e avaliar adaptações necessárias | Scrum Team e stakeholders convidados | 4 horas | 30 minutos | Feedback e adaptções ao Product Backlog |
| Retrospectiva da Sprint (Sprint Retrospective) | Analisar o processo de trabalho e identficar melhorias | Scrum Team  | 3 horas | 30 min | Melhorias para a Sprint |

**Justificação das durações e adaptações:**
Como as nossas Sprints têm a duração de quatro dias reais, optámos por adaptar a duração e o formato dos eventos Scrum à realidade do projeto. Esta adaptação procura garantir que todos os eventos mantêm o seu propósito, sem comprometer o tempo disponível para o desenvolvimento da aplicação.

A Daily Scrum pode ser realizada através de um registo escrito no GitHub, permitindo que cada membro indique o trabalho realizado, o que pretende fazer e os impedimentos encontrados. As restantes reuniões devem ter uma duração adequada ao tempo disponível, mantendo a participação da Scrum Team e os respetivos objetivos.

As adaptações realizadas não eliminam os eventos Scrum, mas procuram adequar a sua execução à duração das nossas Sprints.

**Regra de revisão de código:** cada PR é aprovado pelo revisor da sprint (tabela do plano de acção) em até 3 horas; PRs de eventos são aprovados no próprio dia. Se o revisor não responder no prazo, o terceiro membro aprova.

**Fonte:**
Schwaber, K.; Sutherland, J. *The Scrum Guide*, 2020, secção «Scrum Events».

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

![Quadro Kanban da Sprint actual (GitHub Projects)](docs/quadro-kanban.png)

1. **Definir e visualizar o fluxo de trabalho:** o quadro do GitHub Projects («Caderneta Digital — Lab #02», vista «Sprint actual») mostra os itens da Sprint em cinco colunas, de «Não planeado» a «Concluído». Cada coluna tem a sua descrição escrita no cabeçalho, e cada item mostra o responsável.
2. **Gerir activamente os itens:** limitamos a 3 os itens em «Em curso», e o limite aparece no cabeçalho (`0 / 3`). Só começamos um item novo quando outro sai de «Em curso». A revisão tem coluna própria, por isso um PR à espera de revisão fica visível em «Em revisão» e não escondido em «Em curso». Um item parado é levantado no daily como impedimento.
3. **Melhorar o fluxo:** em cada retrospectiva revemos o quadro e o limite de WIP e ajustamos as regras.

### Colunas e significado
| Coluna | Um item está aqui quando… |
|---|---|
| Não planeado | Está ordenado por prioridade, mas ainda não foi escolhido para a Sprint. |
| Por fazer | Foi escolhido no planeamento da Sprint actual e está pronto a começar. |
| Em curso | Já começou: tem responsável e ramo criado (limite: 3). |
| Em revisão | Tem o PR aberto e está à espera de revisão. |
| Concluído | O PR foi aprovado e integrado na `main`, e cumpre a Definição de Pronto. |

### Limite de trabalho em curso

O limite de «Em curso» é 3 itens ao mesmo tempo, porque a equipa tem três membros, o que dá em média um item por pessoa. Evita começar muitas tarefas e não acabar nenhuma, e faz aparecer os problemas: se a coluna enche e nada sai, há algo parado ou bloqueado.

**Fonte:** Vacanti, D. e Coleman, J., *The Kanban Guide* (kanbanguides.org); GitHub Docs, «Customizing the board layout».

## Desafio a vigiar
<!--
Actividade 6 — Responsável: Josemar. Rever em TODAS as retrospectivas.
Entregar: 2 benefícios e 2 desafios do estudo + o desafio que esperamos
enfrentar e o que vamos fazer para o reduzir, citando o artigo.
Fonte: Ahmad, Markkula e Oivo (2013), SEAA
-->
**Benefícios relatados:** (1) melhor comunicação e coordenação na equipa; (2) melhor qualidade do software.

**Desafios relatados:** (1) dificuldade em gerir o limite de WIP; (2) falta de competências e de formação com o método.

**Desafio que vamos vigiar e como o reduzimos:** o limite de WIP e a disciplina de usar o quadro. Nas primeiras Sprints o quadro foi actualizado tarde e o desenvolvimento ficou concentrado na Sprint 5. Para o reduzir: mover o item de coluna no próprio dia em que muda de estado, olhar para o quadro em cada daily e rever o limite de 3 em cada retrospectiva.

**Revisões nas retrospectivas:**
| Sprint | Ponto de situação |
|---|---|
| 1 | Gestão de tempo e comunicação a melhorar; o primeiro dia sem avanço por questões curriculares. Não registou acções para a Sprint 2 e não menciona o WIP nem o quadro. |
| 2 | Correu melhor que a S1, com mais comunicação e entregas. Não registou nada a melhorar; a acção foi manter a dinâmica. O WIP e o quadro não foram discutidos. |
| 3 | Trabalho feito fora do GitHub e dois membros nas mesmas issues sem avisar, o que mostra que o quadro não reflectia o trabalho real. Acções: atribuir-se às issues no quadro antes de começar e registar a daily no próprio dia. |
| 4 | Gestão de tempo e interferências curriculares impediram cumprir prazos. A acção foi genérica (gerir melhor as atividades) e a retrospectiva não diz se as acções da S3 foram cumpridas. |
| 5 | Retrospectiva ainda por preencher. Segundo o ponto de situação do Valdniro, o desenvolvimento ficou concentrado nesta Sprint e o quadro foi actualizado tarde. No quadro, os 5 itens da Sprint (#6 a #10) estão em «Concluído», com «Em curso» a 0 / 3. A rever quando a retrospectiva for escrita. |

**Fonte:** Ahmad, M. O., Markkula, J. e Oivo, M. (2013). *Kanban in software development: A systematic literature review*. 39.ª Euromicro SEAA, Santander.

## Como combinamos o Scrum e o Kanban
<!--
Actividade 7 — Responsável: António
Entregar: tabela comparativa + texto: o que vem do Scrum, o que vem do Kanban
e como as medidas de fluxo apoiam os eventos (ex.: reunião diária, retrospectiva).
Fonte: The Kanban Guide for Scrum Teams; The Scrum Guide 2020; The Kanban Guide
-->
| Aspecto | Scrum | Kanban |
|---|---|---|
| Ritmo das entregas | Trabalho organizado em Sprints de duração fixa | Fluxo contínuo de trabalho e entrega |
| Responsabilidades | Define Scrum Master, Product Owner e Developers | Não exige responsabilidades específicas |
| Mudanças a meio do ciclo | As mudanças não devem comprometer o objectivo da Sprint | As tarefas podem ser introduzidas ou alteradas conforme a capacidade e as políticas de fluxo |
| Medidas usadas | Acompanhamento do progresso em direcção ao objectivo da Sprint | Lead Time, Cycle Time, Throughput e Work in Progess( WIP ) |

**A nossa combinação:**
No desenvolvimento da Caderneta Digital do Coordenador de Turno, combinamos Scrum e Kanban para organizar e acompanhar o trabalho da equipa.

Do Scrum, utilizamos as Sprints de duração fixa, os eventos, as responsabilidades e os objetivos de cada Sprint. Do Kanban, utilizamos o quadro visual no GitHub Projects para acompanhar o estado das tarefas, desde a sua seleção até à conclusão.

Esta combinação permite que a equipa mantenha um planeamento organizado e, ao mesmo tempo, tenha visibilidade sobre o fluxo de trabalho. As medidas de fluxo ajudam a identificar atrasos, acompanhar o tempo necessário para concluir tarefas e avaliar a produtividade da equipa.

Durante as Dailies, o quadro permite verificar o progresso e identificar impedimentos. Nas Retrospectives, as medidas de fluxo ajudam a identificar dificuldades e propor melhorias para as Sprints seguintes.
**Fonte:**
* SCHWABER, Ken; SUTHERLAND, Jeff. The Scrum Guide: The Definitive Guide to Scrum: The Rules of the Game. 2020.
* The Kanban Guide. 2020.
* The Kanban Guide for Scrum Teams. Scrum.org.

* Scrum Guide: https://scrumguides.org/scrum-guide.html⁠￼
* Kanban Guide: https://kanbanguides.org/⁠￼
* Kanban Guide for Scrum Teams: https://www.scrum.org/resources/kanban-guide-scrum-teams⁠￼

## Ferramentas
<!--
Actividade 7 — Responsável: António
Cada ferramenta adicional deve funcionar, ser usada por todos e ter evidência no relatório.
-->
| Ferramenta | Para que a usamos | Porquê |
|---|---|---|
| Git e GitHub | Controlo de versões, ramos, PRs e revisão | Obrigatório |
| GitHub Projects | Quadro Kanban | Obrigatório |
| Figma | Criação de protótipos das interfaces | Per mite visualizar e validar o design antes da implementação |
| Java | Linguagem de progamação | Permite desenvolver a lógica e as funcionalidades da aplicação |
| Spring Boot | Desenvolvimento de backend | Facilita a criação de serviços, APIs e integração com a base de dados |
| PostgreSQL |  Gestão da base de dados | Permite armazenar e organizar os dados de forma estruturada e persistente |
| Render| Hospedagem da aplicação | Permite disponibilizar a aplicação online |
| Neon | Hospedagem da base de dados PostgreSQL | Permite manter a base de dados acessível através da internet |

## Regras de uso da IA
<!--
Actividade 8 — Responsável: António
Entregar: ferramenta, data, pergunta («Quais são os papéis do Scrum e os seus
eventos?»), resposta, e pelo menos 1 diferença/omissão/termo desactualizado com
a secção do Guia que o comprova. Depois: como o grupo verifica código e texto da IA.
Fonte: The Scrum Guide 2020
-->
### Verificação de uma resposta de IA
- **Ferramenta:** - ChatGPT(OpenAI)
- **Data:** - 05/12
- **Pergunta:** - Quais são os papéis do Scrum e os seus eventos?
- **Resposta obtida:** - O Scrum Guide 2020 estabelece três responsabilidades principais na Scrum Team:

* Product Owner: responsável por maximizar o valor do produto e gerir eficazmente o Product Backlog.
* Scrum Master: responsável por estabelecer o Scrum e melhorar a eficácia da equipa.
* Developers: responsáveis por criar o incremento do produto em cada Sprint.

Os cinco eventos do Scrum são:

1. Sprint;
2. Sprint Planning;
3. Daily Scrum;
4. Sprint Review;
5. Sprint Retrospective.
- **Análise (com secção do Guia):** - Após a comparação da resposta da IA com o Scrum Guide 2020, verificámos que existe uma diferença na utilização da terminologia. A pergunta utiliza a palavra “papéis”, mas o Guia de 2020 utiliza o termo “responsabilidades” (accountabilities), destacando as responsabilidades de Product Owner, Scrum Master e Developers dentro da Scrum Team.

Relativamente aos eventos, a resposta apresenta corretamente os cinco eventos definidos pelo Guia. Assim, concluímos que a IA forneceu uma resposta essencialmente correta, mas que precisava de uma análise terminológica para garantir a utilização dos conceitos atualizados.

Fonte de verificação: The Scrum Guide 2020, secções “Scrum Team” e “Scrum Events”.

### Como verificamos o que a IA produz
A equipa utiliza a inteligência artificial como ferramenta de apoio à análise, programação e documentação. Contudo, nenhuma resposta produzida pela IA é aceite automaticamente. As informações são verificadas através de fontes oficiais e documentação técnica. O código sugerido é analisado, testado e revisto pelos membros da equipa antes de ser integrado no projeto. Cada membro deve compreender e conseguir explicar as partes do trabalho em que utilizou a IA.
**Fonte:**
