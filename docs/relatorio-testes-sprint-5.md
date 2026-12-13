# Relatório de Testes — Sprint 5 (Caderneta Digital)

## 1. Objetivo e Escopo
Validar as alterações da Sprint 5 no **Caderneta Digital**, abrangendo:
- Atualização dos tipos de medida disciplinares (`3` a `7`) e sincronização da sequência `public.tipo_medida_id_seq` em `Base-dados/Base-de-dados.sql`.
- Integridade do esquema relacional e chaves estrangeiras em PostgreSQL 18.
- Compilação do projeto Spring Boot e fluxos funcionais de backend e interface estática.

## 2. Casos de Teste e Resultados

Testes executados em 13/12/2026, no ramo `fix/josemar-correcoes-sprint5`, com PostgreSQL 18.6 e a aplicação a correr em `localhost:8081`. Os pedidos à API foram feitos a partir da consola do navegador, com a sessão do coordenador.

| ID | Cenário / Caso de Teste | Resultado Esperado | Estado e resultado observado |
| :--- | :--- | :--- | :--- |
| `CT-01` | Tipos de medida (`1` a `7`) após recriar a base de dados com `Base-dados/Base-de-dados.sql` | 7 registos, tipos `1` e `2` com `apoio = true` e `3` a `7` com `apoio = false` | **Aprovado.** Script executado sem nenhuma linha `ERROR`; `select id, nome, apoio from tipo_medida` devolveu 7 linhas com os valores esperados. A reexecução do script e o próximo ID (`8`) não foram verificados. |
| `CT-02` | Integridade referencial em `medida.tipo_medida_id` | Rejeição de `tipo_medida_id` inexistente | **Não executado.** Apenas verificado no DDL (`NOT NULL` + `FK`). |
| `CT-03` | Compilação e testes unitários (`mvn test`) | `BUILD SUCCESS` | **Aprovado.** 8 testes, 0 falhas, 0 erros (`MedidaServiceTest`). |
| `CT-04` | Registo de ocorrência com um autor e uma vítima | Ocorrência gravada, com `registado_por` igual ao id do utilizador autenticado | **Aprovado.** `registado_por = 2` (coordenador) nas ocorrências gravadas; `ocorrencia_aluno` com os papéis `autor` e `vitima`. |
| `CT-05` | Medida disciplinar (tipo `3`) ao autor | `201` | **Aprovado.** `201`, `responsavel` = coordenador autenticado. |
| `CT-06` | Medida disciplinar (tipo `3`) à vítima | `400` com mensagem sobre medida disciplinar | **Aprovado.** `400`: "Medida disciplinar nao permitida para aluno com papel 'vitima' na ocorrencia." |
| `CT-07` | Medida de apoio (tipo `1`) à vítima | `201` | **Aprovado.** `201`. |
| `CT-08` | Medida com prazo anterior a hoje | `400` | **Aprovado.** `400`: "O prazo nao pode ser anterior a hoje." |
| `CT-09` | Autoria das medidas | `responsavel_id` igual ao id do coordenador | **Aprovado.** `select id, aluno_id, tipo_medida_id, estado, responsavel_id from medida` devolveu 2 linhas, ambas com `responsavel_id = 2`. |
| `CT-10` | Acesso por perfil: coordenador a `/api/utilizadores` | `403` | **Aprovado.** `403` observado na consola do navegador. |
| `CT-11` | Formulário da página Medidas (interface) | Medida gravada ao submeter | **Não verificado.** Ainda não ficou nenhuma medida gravada pelo formulário. Os casos `CT-05` a `CT-08` foram feitos diretamente à API. |

## 3. Defeitos conhecidos e observações
1. **Login com cookie antigo (defeito conhecido).** Depois de reiniciar a aplicação, se o navegador mantiver um cookie de sessão antigo, `login.html` devolve o JSON `{"message":"Sessão expirada. Inicie sessão novamente."}` em vez de abrir. Contorno: janela anónima ou apagar o cookie `JSESSIONID`.
2. **Formulário de ocorrência.** Depois de gravar, a página volta à lista de alunos, sem mensagem de confirmação visível. Para confirmar a gravação foi preciso consultar a base de dados.
3. **Front-end e autoria.** `medidas.js` ainda envia `responsavelId` e `alteradoPorId`. O servidor ignora-os e usa o utilizador autenticado, por isso não há efeito.

## 4. Próximos passos
1. Verificar o formulário da página Medidas (`CT-11`) e a rejeição de `tipo_medida_id` inexistente (`CT-02`).
2. Abrir o Pull Request de `fix/josemar-correcoes-sprint5` e pedir revisão ao Valdniro.
