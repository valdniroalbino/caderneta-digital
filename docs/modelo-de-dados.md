# Especificação do Modelo de Dados — Caderneta Digital (Sprint 5)

## 1. Visão Geral do Esquema (`public`)
O modelo relacional encontra-se definido em `Base-dados/Base-de-dados.sql` (PostgreSQL 18), composto por **10 tabelas** principais, sequências `BIGINT` (`id_seq`), restrições `UNIQUE` e **13 restrições de chave estrangeira (`FOREIGN KEY`)** que asseguram a integridade referencial entre utilizadores, turmas, alunos, ocorrências e medidas.

## 2. Entidades e Relacionamentos
- **`perfil`** (`id`, `nome`): perfis de acesso do sistema (ex.: `Diretor de Turma`).
- **`utilizador`**: contas de utilizadores do sistema, associadas a um `perfil` e usadas no registo de ocorrências e medidas.
- **`turma`**: turmas escolares às quais os alunos são associados.
- **`aluno`**: dados dos alunos, com ligação a `turma` (`turma_id`) e controlo de estado (`ativo`).
- **`tipo_ocorrencia`**: catálogo de categorias/tipos de ocorrências.
- **`ocorrencia`**: registo de ocorrências escolares, ligado a `tipo_ocorrencia` e ao utilizador que registou.
- **`ocorrencia_aluno`**: tabela associativa entre `ocorrencia` e `aluno`.
- **`ocorrencia_externo`**: registo de intervenientes externos associados a uma `ocorrencia`.
- **`tipo_medida`** (`id`, `nome`, `ativo`, `pedagogica`): catálogo de tipos de medida aplicáveis, referenciado por `medida.tipo_medida_id` através da restrição `medida_tipo_medida_id_fkey` (`NOT NULL`).
- **`medida`**: medidas pedagógicas ou disciplinares aplicadas, ligadas a `ocorrencia`, `aluno`, `utilizador` e `tipo_medida`.

## 3. Atualização da Sprint 5 em `public.tipo_medida`
Na Sprint 5, o seed inicial de `public.tipo_medida` foi alargado para contemplar medidas disciplinares além das pedagógicas, mantendo idempotência com `ON CONFLICT DO NOTHING` e atualizando a sequência `public.tipo_medida_id_seq`:

| ID | Nome | Estado / Categoria na Sprint 5 |
| :--- | :--- | :--- |
| `1` | `Encaminhamento` | Mantido do seed existente (`true, true`) |
| `2` | `Acompanhamento pedagogico` | Mantido do seed existente (`true, true`) |
| `3` | `Advertência verbal` | Adicionado na Sprint 5 (`true, false`) |
| `4` | `Advertência escrita` | Adicionado na Sprint 5 (`true, false`) |
| `5` | `Tarefa educativa` | Adicionado na Sprint 5 (`true, false`) |
| `6` | `Suspensão` | Adicionado na Sprint 5 (`true, false`) |
| `7` | `Outra` | Adicionado na Sprint 5 (`true, false`) |

- **Sincronização da sequência**: `SELECT pg_catalog.setval('public.tipo_medida_id_seq', 7, true);` garante que novas inserções automáticas geram IDs a partir de `8` sem conflito de chave primária.