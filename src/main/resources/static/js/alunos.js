let todosOsAlunos = [];   // guarda a lista completa, para a pesquisa filtrar

// ---------- 1. Vai buscar os alunos à API ----------
async function carregarAlunos() {
  try {
    const resposta = await fetch("/api/alunos");
    if (resposta.status === 401) { window.location.href = "/login.html"; return; }
    if (!resposta.ok) throw new Error("Erro " + resposta.status);
    todosOsAlunos = await resposta.json();
  } catch (erro) {
    mostrarMensagem("Não foi possível carregar os alunos. Tente novamente.");
    return;
  }
  aplicarPesquisa();
}

// ---------- 2. Desenha as linhas da tabela ----------
function mostrarAlunos(alunos) {
  const tabela = document.querySelector("#tabela-alunos");
  tabela.innerHTML = "";

  if (alunos.length === 0) {
    tabela.innerHTML = `<tr><td colspan="5" class="text-muted">Nenhum aluno encontrado.</td></tr>`;
    return;
  }

  for (const aluno of alunos) {
    const estado = aluno.ativo
      ? `<span class="badge bg-success">Ativo</span>`
      : `<span class="badge bg-secondary">Inativo</span>`;

    // Ativo → pode desativar · Inativo → pode reativar
    const botaoEstado = aluno.ativo
      ? `<button class="btn btn-sm btn-outline-danger" onclick="mudarAtivo(${aluno.id}, false)">Desativar</button>`
      : `<button class="btn btn-sm btn-outline-success" onclick="mudarAtivo(${aluno.id}, true)">Reativar</button>`;

    tabela.innerHTML += `
      <tr>
        <td>${esc(aluno.numeroProcesso)}</td>
        <td>${esc(aluno.nome)}</td>
        <td class="col-turma">${aluno.turma ? esc(aluno.turma.nome) : "—"}</td>
        <td>${estado}</td>
        <td class="text-end text-nowrap">
          <a href="historico.html?alunoId=${aluno.id}" class="btn btn-sm btn-outline-dark">Ver histórico</a>
          <a href="aluno-form.html?id=${aluno.id}" class="btn btn-sm btn-outline-dark">Editar</a>
          ${botaoEstado}
        </td>
      </tr>`;
  }
}

// ---------- 3. Pesquisa: filtra enquanto se escreve ----------
function aplicarPesquisa() {
  const texto = document.querySelector("#pesquisa").value.toLowerCase();
  const filtrados = todosOsAlunos.filter(aluno =>
    aluno.nome.toLowerCase().includes(texto) ||
    aluno.numeroProcesso.includes(texto)
  );
  mostrarAlunos(filtrados);
}

document.querySelector("#pesquisa").addEventListener("input", aplicarPesquisa);

// ---------- 4. Desativar / reativar ----------
async function mudarAtivo(id, ativo) {
  const aluno = todosOsAlunos.find(a => a.id === id);
  const acao = ativo ? "reativar" : "desativar";
  if (!confirm(`Quer ${acao} o aluno ${aluno.nome}?`)) return;   // pede confirmação

  try {
    // Desativar tem endpoint próprio; reativar usa a edição (PUT) com ativo = true
    const resposta = ativo
      ? await fetch(`/api/alunos/${id}`, {
          method: "PUT",
          headers: { "Content-Type": "application/json" },
          body: JSON.stringify({ ativo: true }),
        })
      : await fetch(`/api/alunos/${id}/desativar`, { method: "PATCH" });

    if (resposta.status === 401) { window.location.href = "/login.html"; return; }
    if (!resposta.ok) { mostrarMensagem(`Não foi possível ${acao} o aluno.`); return; }

    aluno.ativo = ativo;      // atualiza a lista em memória
    mostrarMensagem("");
    aplicarPesquisa();        // redesenha mantendo o texto da pesquisa
  } catch (erro) {
    mostrarMensagem("Não foi possível ligar ao servidor. Tente novamente.");
  }
}

// ---------- Funções auxiliares ----------
function mostrarMensagem(texto) {
  document.querySelector("#mensagem").textContent = texto;
}

// Escapa caracteres especiais antes de pôr texto dentro de HTML (evita XSS)
function esc(texto) {
  return String(texto ?? "")
    .replace(/&/g, "&amp;")
    .replace(/</g, "&lt;")
    .replace(/>/g, "&gt;")
    .replace(/"/g, "&quot;")
    .replace(/'/g, "&#39;");
}

carregarAlunos();