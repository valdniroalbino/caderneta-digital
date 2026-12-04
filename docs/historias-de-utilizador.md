# Histórias de utilizador — Produto mínimo

> Elaborado por Valdniro Albino (Sprint 2), com apoio de IA na redacção. Revisto com as decisões do Product Owner (Josemar Da Silva) de 29/11 e de 02/12.
> Fontes: pedidos do coordenador e cenários do enunciado do Lab #02; actores e perfis (António, 28/11); requisitos funcionais e não funcionais (Josemar, 29/11); respostas do Product Owner (Josemar, 02/12).
> Cada história corresponde a **uma issue** com a etiqueta `produto-mínimo` (#6 a #10). As linhas marcadas com 🆕 foram acrescentadas com as decisões de 02/12.

## Decisões do Product Owner que afectam as histórias

| Data | Questão | Decisão |
|---|---|---|
| 29/11 | O Administrador faz parte do produto mínimo? | Sim, só para gerir contas e perfis. Não vê ocorrências, medidas nem históricos. |
| 29/11 | Que perfis consultam o histórico? | Só o coordenador de turno, para todos os alunos. |
| 02/12 | Gravidade da ocorrência | Leve, grave e muito grave (valores fixos). |
| 02/12 | Tipos de ocorrência e de medida | Tabelas na base de dados, com lista inicial. |
| 02/12 | Papel do aluno na ocorrência | Autor, vítima ou testemunha. Pessoas externas: interveniente ou testemunha. |
| 02/12 | Quem recebe medida | Só o autor recebe medida disciplinar; a vítima só recebe medida de apoio; a testemunha não recebe. |
| 02/12 | Responsável pela medida | Sempre um utilizador do sistema. |
| 02/12 | Perfil Direcção | Fora do produto mínimo. |
| 02/12 | Fim de sessão | Aos 15 minutos sem actividade. |
| 02/12 | Estados da medida | Pendente, cumprida e não cumprida (três estados). |

## Pontos ainda em aberto

| # | Ponto | Porquê |
|---|---|---|
| A4 | Pesquisa de ocorrências (RF14) | Resolvido a 04/12: criada a issue «Pesquisar e filtrar ocorrências», no «Não planeado», a ordenar pelo PO. |
| A5 | Lista inicial de tipos de ocorrência | A confirmar com o coordenador (ponto do PO, 02/12). |

---

## #6 — Entrar no sistema com acesso por perfil

**Como** coordenador de turno ou administrador, **quero** entrar no sistema com o meu utilizador e palavra-passe, **para** aceder apenas às funções do meu perfil.

**Critérios de aceitação:**

1. Com utilizador e palavra-passe válidos, o utilizador entra e vê o menu do seu perfil.
2. Com dados errados, aparece a mensagem genérica «Utilizador ou palavra-passe incorretos. Verifique e tente novamente.», sem indicar qual dos campos falhou.
3. O perfil é verificado no servidor: um utilizador não acede a uma página de outro perfil, mesmo escrevendo o endereço directamente.
4. O administrador cria, edita e desactiva contas, mas não vê ocorrências, medidas nem históricos.
5. A palavra-passe é guardada apenas em hash e nunca é mostrada nem guardada em texto legível.
6. O utilizador pode terminar a sessão a qualquer momento (botão «Sair»).
7. 🆕 A sessão termina automaticamente ao fim de 15 minutos sem actividade.
8. 🆕 Perfis do produto mínimo: administrador e coordenador. O perfil Direcção fica fora.

**Origem:** RF01–RF04, RNF08–RNF10 · P1 · Decisões do PO 6 e 8 (02/12)

## #7 — Gerir turmas e alunos

**Como** coordenador de turno, **quero** registar e organizar as turmas e os respectivos alunos, **para** ter num só sítio a identificação de cada aluno e a turma a que pertence.

**Critérios de aceitação:**

1. Uma turma tem nome, curso, classe e turno.
2. Um aluno tem número de processo, nome, data de nascimento e turma.
3. Cada aluno pertence a uma única turma (não se guarda o histórico de turmas — limitação do produto mínimo).
4. O coordenador pode criar, editar e consultar turmas e alunos.
5. Turmas e alunos não são apagados: são desactivados, para não se perder o histórico.
6. É possível procurar um aluno pelo nome ou pelo número de processo.
7. Não é possível registar dois alunos com o mesmo número de processo.
8. Todos os dados usados em testes e demonstrações são fictícios.

**Origem:** RF06–RF08, RNF11 · P2, P3

## #8 — Registar ocorrências com vários alunos

**Como** coordenador de turno, **quero** registar uma ocorrência com um ou mais alunos envolvidos, **para** ter um registo fiel do que aconteceu.

**Critérios de aceitação:**

1. Uma ocorrência pode ter um ou mais alunos, incluindo alunos de turmas diferentes.
2. 🆕 Cada aluno tem um papel na ocorrência: autor, vítima ou testemunha.
3. Campos da ocorrência: data, hora, local, tipo, gravidade e descrição.
4. 🆕 O tipo escolhe-se de uma lista (tabela na base de dados). Lista inicial: indisciplina na sala, desrespeito a professor ou funcionário, agressão física, agressão verbal ou ameaça, dano ao património escolar, posse de objecto proibido, outra.
5. 🆕 A gravidade escolhe-se entre: leve, grave, muito grave.
6. 🆕 Professores, funcionários e outras pessoas registam-se como texto (nome, função e papel: interveniente ou testemunha), sem conta no sistema.
7. Se faltar a descrição ou não houver pelo menos um aluno, a ocorrência não é guardada e aparece uma mensagem a dizer quais campos faltam.
8. 🆕 A ocorrência pode ser editada; fica registado quem a alterou e quando.
9. A ocorrência aparece no histórico de cada aluno envolvido.
10. Só o coordenador pode registar e editar ocorrências.

**Origem:** RF10–RF13, RNF15 · P5–P8 · Cenário 1 · Decisões do PO 1, 2 e 3 (02/12)

## #9 — Registar e acompanhar medidas aplicadas

**Como** coordenador de turno, **quero** registar as medidas aplicadas a cada aluno de uma ocorrência e acompanhar o seu cumprimento, **para** saber o que está pendente.

**Critérios de aceitação:**

1. Cada medida liga-se a uma ocorrência e a um aluno dessa ocorrência.
2. 🆕 Só o autor pode receber uma medida disciplinar. A vítima só pode receber uma medida de apoio (encaminhamento). A testemunha não recebe medida.
3. Campos: tipo de medida, descrição, responsável, data de início e prazo.
4. 🆕 O tipo escolhe-se de uma lista (tabela na base de dados): advertência verbal, advertência escrita, tarefa educativa, suspensão, encaminhamento, outra.
5. 🆕 O responsável é sempre um utilizador do sistema. Se for outra pessoa, indica-se na descrição.
6. Estados: pendente (valor inicial), cumprida ou não cumprida.
7. Cada mudança de estado fica registada, com quem a fez e quando.
8. As medidas aparecem no histórico do aluno, com o estado actual.
9. Só o coordenador pode registar medidas e mudar o seu estado.

**Origem:** RF15, RF16, RNF15 · P9, P10 · Cenário 2 · Decisões do PO 4 e 5 (02/12)

## #10 — Consultar o histórico do aluno

**Como** coordenador de turno, **quero** consultar o histórico individual de um aluno, **para** conhecer as ocorrências em que esteve envolvido e as medidas que lhe foram aplicadas antes de tomar decisões.

**Critérios de aceitação:**

1. O histórico mostra todas as ocorrências do aluno, da mais recente para a mais antiga.
2. Para cada ocorrência, mostra as medidas aplicadas ao aluno e o estado de cada uma.
3. É possível filtrar o histórico por período (data de início e data de fim).
4. Chega-se ao histórico a partir da procura do aluno pelo nome ou pelo número de processo.
5. Só o coordenador de turno pode ver o histórico, e vê o de todos os alunos.

**Origem:** RF18 · P14 · Cenário 2

> O texto oficial dos critérios está nas issues #6 a #10; este ficheiro é o resumo.
