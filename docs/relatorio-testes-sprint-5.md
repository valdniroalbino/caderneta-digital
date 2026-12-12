# Relatório de Testes — Sprint 5 (Caderneta Digital)

## 1. Objetivo e Escopo
Validar as alterações da Sprint 5 no **Caderneta Digital**, abrangendo:
- Atualização dos tipos de medida disciplinares (`3` a `7`) e sincronização da sequência `public.tipo_medida_id_seq` em `Base-dados/Base-de-dados.sql`.
- Integridade do esquema relacional e chaves estrangeiras em PostgreSQL 18.
- Compilação do projeto Spring Boot e fluxos funcionais de backend e interface estática.

## 2. Casos de Teste e Resultados

| ID | Cenário / Caso de Teste | Alvo | Resultado Esperado | Estado |
| :--- | :--- | :--- | :--- | :--- |
| `CT-01` | Inserção idempotente dos tipos de medida (`1` a `7`) e `setval` em `7` | `Base-dados/Base-de-dados.sql` | 7 registos presentes sem erro em reexecução (`ON CONFLICT DO NOTHING`) e próximo ID gerado = `8` | Validado no script SQL |
| `CT-02` | Integridade referencial em `medida.tipo_medida_id` | `medida_tipo_medida_id_fkey` (`NOT NULL`) | Rejeição de `tipo_medida_id` inexistente e aceitação de tipos válidos (`1`–`7`) | Definido no DDL (`NOT NULL` + `FK`) |
| `CT-03` | Compilação do código Java e testes (`mvn test-compile` / `mvn test`) | `pom.xml` / `src/main/java` | Compilação sem erros (50 ficheiros compilados em JDK 17 / Maven 3.10.0; 0 testes em `src/test/java`) | Aprovado (`BUILD SUCCESS`) |
| `CT-04` | Fluxos de alunos, turmas, ocorrências, medidas e histórico | Controllers/Services e `src/main/resources/static/` | Respostas HTTP adequadas (`200`/`201`/`400`/`404`) e persistência consistente | A executar com PostgreSQL ativo |

## 3. Observações e Próximos Passos
1. Aplicar `Base-dados/Base-de-dados.sql` no PostgreSQL 18 e executar a aplicação (`mvn spring-boot:run`) para validar os fluxos de `CT-04` ao vivo.
2. Submeter o Pull Request de `docs/sprint-5-documentacao-testes` (e o PR de `feat/sprint5-tipos-medida-disciplinares`, caso ainda esteja pendente) para revisão e merge na `main`.