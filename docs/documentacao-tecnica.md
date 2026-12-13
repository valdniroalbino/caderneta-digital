# Documentação Técnica — Caderneta Digital (Sprint 5)

## 1. Visão Geral e Arquitetura
O **Caderneta Digital** é uma aplicação web desenvolvida em **Java** com **Spring Boot** e persistência relacional em **PostgreSQL 18**, estruturada numa arquitetura em camadas para gerir utilizadores, perfis, turmas, alunos, ocorrências, medidas e histórico escolar.

### Estrutura de Pacotes (`src/main/java/com/isptec/cadernetadigital`)
- `config/`: configurações de segurança (`SecurityConfig`) e inicialização administrativa (`AdminBootstrap`).
- `controller/`: controladores REST (`AlunoController`, `TurmaController`, `UtilizadorController`, `PerfilController`, `SessaoController`, `OcorrenciaController`, `OcorrenciaAlunoController`, `OcorrenciaExternoController`, `MedidaController`, `TipoMedidaController`, `TipoOcorrenciaController`, `HistoricoAlunoController`).
- `service/`: lógica de negócio e validações (`AlunoService`, `TurmaService`, `UtilizadorService`, `PerfilService`, `AutenticacaoService`, `OcorrenciaService`, `OcorrenciaAlunoService`, `OcorrenciaExternoService`, `MedidaService`, `TipoMedidaService`, `TipoOcorrenciaService`, `HistoricoAlunoService`).
- `repository/`: repositórios Spring Data / JPA (`AlunoRepository`, `TurmaRepository`, `UtilizadorRepository`, `PerfilRepository`, `OcorrenciaRepository`, `OcorrenciaAlunoRepository`, `OcorrenciaExternoRepository`, `MedidaRepository`, `TipoMedidaRepository`, `TipoOcorrenciaRepository`).
- `entity/`: entidades JPA (`Aluno`, `Turma`, `Utilizador`, `Perfil`, `Ocorrencia`, `OcorrenciaAluno`, `OcorrenciaExterno`, `Medida`, `TipoMedida`, `TipoOcorrencia`).
- `dto/`: objetos de transferência de dados (`CriarUtilizadorRequest`, `HistoricoAlunoDTO`).
- `exception/`: tratamento centralizado de exceções (`GlobalExceptionHandler`).

### Frontend Estático (`src/main/resources/static/`)
- Páginas HTML: `menu.html`, `alunos.html`, `aluno-form.html`, `turmas.html`, `ocorrencia-form.html`, `medidas.html`, `historico.html`.
- Scripts e estilos: `js/menu.js`, `js/alunos.js`, `js/aluno-form.js`, `js/turmas.js`, `js/ocorrencia-form.js`, `js/medidas.js`, `js/historico.js`, `css/estilo.css`.

## 2. Principais Módulos e Endpoints REST
- **Alunos (`/api/alunos`)**: consulta, registo, edição e gestão de estado/ativação de alunos e respetiva turma.
- **Turmas (`/api/turmas`)**: consulta e gestão de turmas, suportando a interface `turmas.html` / `js/turmas.js`.
- **Ocorrências e Intervenientes (`/api/ocorrencias`, `/api/ocorrencia-alunos`, `/api/ocorrencia-externos`)**: registo e consulta de ocorrências e respetivos alunos ou intervenientes externos.
- **Medidas e Tipos (`/api/medidas`, `/api/tipos-medida`, `/api/tipos-ocorrencia`)**: registo e consulta de medidas aplicadas e catálogos de tipos de ocorrência e medida (incluindo os tipos disciplinares adicionados na Sprint 5).
- **Histórico do Aluno (`/api/alunos/{id}/historico`)**: consolidação de ocorrências e medidas por aluno, consumida por `historico.html` / `js/historico.js`.
- **Utilizadores, Perfis e Sessão (`/api/utilizadores`, `/api/utilizadores/responsaveis`, `/api/perfis`, `/api/auth/me`, `/api/auth/logout`)**: gestão de utilizadores, perfis e controlo de sessão/permissões.
## 3. Configuração, Compilação e Execução
1. **Base de dados**: restaurar o esquema e dados iniciais em PostgreSQL 18 a partir de `Base-dados/Base-de-dados.sql` e configurar a ligação em `src/main/resources/application.properties`.
2. **Compilação**: `.\mvnw.cmd test-compile`
3. **Execução**: `.\mvnw.cmd spring-boot:run`