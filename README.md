# Caderneta Digital do Coordenador de Turno

Engenharia de Software I — Lab #02 · ISPTEC 2026/2027 · Turma: M3

Sistema web para o coordenador de turno registar ocorrências disciplinares com um ou mais alunos, aplicar e acompanhar medidas, e consultar o histórico de cada aluno.

## Membros
- António Nangikola — 20240694 (Scrum Master)
- Josemar Da Silva — 20240610 (Product Owner)
- Valdniro Albino — 20241757 (Developer)

## Links
- Repositório: https://github.com/valdniroalbino/caderneta-digital
- Quadro GitHub Projects: https://github.com/users/valdniroalbino/projects/2/views/1
- Processo: [processo.md](processo.md)
- Histórias de utilizador: [docs/historias-de-utilizador.md](docs/historias-de-utilizador.md)
- Sprints: [Sprint 1](sprints/sprint-1.md) · [Sprint 2](sprints/sprint-2.md) · [Sprint 3](sprints/sprint-3.md) · [Sprint 4](sprints/sprint-4.md) · [Sprint 5](sprints/sprint-5.md)
- Protótipo (Figma): [Caderneta Digital — Protótipo](https://www.figma.com/design/tsI5EslQHSbocWi5M5lh0m/Caderneta-Digital-%E2%80%94-Prot%C3%B3tipo)
- Versão publicada: [https://caderneta-digital.onrender.com/login.html](https://caderneta-digital.onrender.com/login.html) (plano gratuito: depois de 15 min sem uso, o primeiro acesso demora cerca de 1 minuto)

## Tecnologias
- **Back-end:** Java 17+, Spring Boot 3.4 (Web, Data JPA, Security), Maven
- **Base de dados:** PostgreSQL
- **Front-end:** HTML, CSS e JavaScript a consumir a API REST, com Bootstrap 5

## Como executar localmente

### 1. Pré-requisitos
| Ferramenta | Versão | Confirmar com |
|---|---|---|
| Java (JDK) | 17 ou superior | `java -version` |
| Maven | 3.9 ou superior | `mvn -v` |
| PostgreSQL | 14 ou superior | `psql --version` |
| Git | qualquer | `git --version` |

### 2. Obter o código
```bash
git clone https://github.com/valdniroalbino/caderneta-digital.git
cd caderneta-digital
```

### 3. Criar a base de dados
```bash
createdb caderneta_digital
psql -d caderneta_digital -f Base-dados/Base-de-dados.sql
```
O script cria as tabelas e insere os perfis, os tipos de ocorrência e os tipos de medida.

> A aplicação liga-se com o utilizador `postgres` em `localhost:5432` (ver `src/main/resources/application.properties`).

### 4. Definir as variáveis de ambiente
Nenhuma palavra-passe fica no repositório. Antes de arrancar, no mesmo terminal:

```bash
export DB_PASSWORD='a-palavra-passe-do-postgres'
export ADMIN_EMAIL='admin@caderneta.ao'
export ADMIN_PASSWORD='uma-palavra-passe-forte'
```

| Variável | Para quê | Obrigatória |
|---|---|---|
| `DB_PASSWORD` | Palavra-passe do utilizador `postgres` | Sim |
| `ADMIN_EMAIL` | Email do administrador criado no primeiro arranque | Só no primeiro arranque |
| `ADMIN_PASSWORD` | Palavra-passe desse administrador | Só no primeiro arranque |

> No Windows (PowerShell), use `$env:DB_PASSWORD='...'` em vez de `export`.

### 5. Arrancar a aplicação
```bash
mvn spring-boot:run
```
Quando aparecer `Started CadernetaDigitalApplication`, abra **http://localhost:8080/login.html** e entre com o email e a palavra-passe do administrador. O acesso é por formulário de login, com sessão de 15 minutos.

> Se o navegador mostrar `{"message":"Sessão expirada..."}` em vez da página de login, é um cookie de sessão antigo (por exemplo, depois de reiniciar a aplicação). Use uma janela anónima ou apague o cookie `JSESSIONID`.

### 6. Criar um coordenador de turno
O administrador só gere utilizadores; ocorrências, alunos e medidas são do coordenador. Para criar um coordenador:

1. Entre em **http://localhost:8080/login.html** como administrador.
2. Abra **http://localhost:8080/utilizadores.html** e crie um utilizador com o perfil **Coordenador**.
3. Termine a sessão do administrador e entre com a conta do coordenador.

## Estrutura do projeto
```
Base-dados/                     script SQL da base de dados
docs/                           histórias de utilizador
sprints/                        planeamento, dailies, review e retrospetiva de cada sprint
src/main/java/.../controller    endpoints da API REST
src/main/java/.../service       regras de negócio
src/main/java/.../entity        entidades JPA (tabelas)
src/main/java/.../config        segurança e criação do administrador
src/main/resources/static       front-end (páginas HTML, js/, css/)
```

## Páginas
| Página | O que faz |
|---|---|
| `menu.html` | Menu inicial, com os cartões do perfil de quem entrou |
| `alunos.html` | Lista e pesquisa de alunos; editar, desativar e reativar |
| `aluno-form.html` | Criar ou editar aluno |
| `turmas.html` | Lista e criação de turmas |
| `ocorrencia-form.html` | Registar ocorrência com vários alunos e pessoas externas |
| `medidas.html` | Aplicar medidas e acompanhar o estado |
| `historico.html` | Histórico do aluno, com filtro por período |

## Publicação online
- **Aplicação:** Render (Web Service com Docker, região Frankfurt), a partir do `Dockerfile` na raiz.
- **Base de dados:** Neon (PostgreSQL gerido, região Frankfurt), criada com `Base-dados/Base-de-dados.sql`.
- **Configuração:** por variáveis de ambiente definidas no Render, nunca no repositório:
  `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, `DB_PASSWORD`, `ADMIN_EMAIL`, `ADMIN_PASSWORD`, `SPRING_JPA_SHOW_SQL`.
- **Credenciais de demonstração:** enviadas ao professor por email (não estão no repositório).