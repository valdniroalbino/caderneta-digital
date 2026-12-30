// Turmas: listar, criar, editar e desativar/reativar

let turmasCarregadas = [];   // última lista vinda da API (para preencher o formulário ao editar)
let idEmEdicao = null;       // null = a criar; número = a editar essa turma

// ---------- 1. Carregar e mostrar as turmas ----------
async function carregarTurmas() {
  try {
    const resposta = await fetch("/api/turmas");
    if (resposta.status === 401) { window.location.href = "/login.html"; return; }
    if (resposta.status === 403) { window.location.href = "/menu.html?semPermissao"; return; }
    if (!resposta.ok) throw new Error("Erro " + resposta.status);
    turmasCarregadas = await resposta.json();
    mostrarTurmas(turmasCarregadas);
  } catch (erro) {
    mostrarMensagem("#mensagem", "Não foi possível carregar as turmas. Tente novamente.");
  }
}

function mostrarTurmas(turmas) {
  const tabela = document.querySelector("#tabela-turmas");
  tabela.innerHTML = "";

  if (turmas.length === 0) {
    tabela.innerHTML = `<tr><td colspan="6" class="text-muted">Ainda não há turmas registadas.</td></tr>`;
    return;
  }

  for (const t of turmas) {
    const detalhes = [t.curso, t.classe, t.turno].filter(Boolean).join(" · ") || "—";
    const estado = t.ativa
      ? `<span class="badge bg-success">Ativa</span>`
      : `<span class="badge bg-secondary">Inativa</span>`;
    const botaoEstado = t.ativa
      ? `<button class="btn btn-sm btn-outline-danger" data-acao="estado" data-id="${t.id}" data-ativa="false">Desativar</button>`
      : `<button class="btn btn-sm btn-outline-success" data-acao="estado" data-id="${t.id}" data-ativa="true">Reativar</button>`;

    tabela.innerHTML += `
      <tr>
        <td>${esc(t.codigo)}</td>
        <td>${esc(t.nome)}</td>
        <td>${esc(t.anoLetivo)}</td>
        <td class="col-turma">${esc(detalhes)}</td>
        <td>${estado}</td>
        <td class="text-end text-nowrap">
          <button class="btn btn-sm btn-outline-dark" data-acao="editar" data-id="${t.id}">Editar</button>
          ${botaoEstado}
        </td>
      </tr>`;
  }
}

// ---------- 2. Botões da tabela (Editar / Desativar / Reativar) ----------
document.querySelector("#tabela-turmas").addEventListener("click", (evento) => {
  const botao = evento.target.closest("button[data-acao]");
  if (!botao) return;
  const id = Number(botao.dataset.id);

  if (botao.dataset.acao === "editar") {
    entrarEmEdicao(id);
  } else if (botao.dataset.acao === "estado") {
    alterarEstado(id, botao.dataset.ativa === "true", botao);
  }
});

function entrarEmEdicao(id) {
  const t = turmasCarregadas.find((turma) => turma.id === id);
  if (!t) return;

  idEmEdicao = id;
  document.querySelector("#codigo").value = t.codigo ?? "";
  document.querySelector("#nome").value = t.nome ?? "";
  document.querySelector("#anoLetivo").value = t.anoLetivo ?? "";
  document.querySelector("#curso").value = t.curso ?? "";
  document.querySelector("#classe").value = t.classe ?? "";
  document.querySelector("#turno").value = t.turno ?? "";

  document.querySelector("#titulo-form").textContent = "Editar turma " + t.codigo;
  document.querySelector("#botao-guardar").textContent = "Guardar alterações";
  document.querySelector("#cancelar-edicao").hidden = false;
  mostrarMensagem("#mensagem", "");
  mostrarMensagem("#sucesso", "");
  document.querySelector("#codigo").focus();   // leva o foco ao formulário (teclado e ecrãs pequenos)
}

function sairDaEdicao() {
  idEmEdicao = null;
  document.querySelector("#form-turma").reset();
  document.querySelector("#titulo-form").textContent = "Nova turma";
  document.querySelector("#botao-guardar").textContent = "Guardar turma";
  document.querySelector("#cancelar-edicao").hidden = true;
}

document.querySelector("#cancelar-edicao").addEventListener("click", () => {
  sairDaEdicao();
  mostrarMensagem("#mensagem", "");
});

async function alterarEstado(id, ativa, botao) {
  const t = turmasCarregadas.find((turma) => turma.id === id);
  const acao = ativa ? "reativar" : "desativar";
  if (!confirm(`Quer ${acao} a turma ${t ? t.codigo : ""}?`)) return;

  botao.disabled = true;
  try {
    const resposta = await fetch(`/api/turmas/${id}/estado?ativa=${ativa}`, { method: "PATCH" });
    if (resposta.status === 401) { window.location.href = "/login.html"; return; }
    if (resposta.status === 403) { window.location.href = "/menu.html?semPermissao"; return; }
    if (!resposta.ok) {
      mostrarMensagem("#mensagem", "Não foi possível " + acao + " a turma.");
      return;
    }
    mostrarMensagem("#sucesso", "Turma " + (t ? t.codigo : "") + (ativa ? " reativada." : " desativada."));
    carregarTurmas();
  } catch (erro) {
    mostrarMensagem("#mensagem", "Não foi possível ligar ao servidor. Tente novamente.");
  } finally {
    botao.disabled = false;
  }
}

// ---------- 3. Guardar (criar ou editar) ----------
document.querySelector("#form-turma").addEventListener("submit", async (evento) => {
  evento.preventDefault();
  mostrarMensagem("#mensagem", "");
  mostrarMensagem("#sucesso", "");

  const turma = {
    codigo: document.querySelector("#codigo").value.trim().toUpperCase(),
    nome: document.querySelector("#nome").value.trim(),
    anoLetivo: document.querySelector("#anoLetivo").value.trim(),
    curso: document.querySelector("#curso").value.trim() || null,
    classe: document.querySelector("#classe").value.trim() || null,
    turno: document.querySelector("#turno").value || null,
  };

  // Campos obrigatórios (NOT NULL na base de dados)
  const emFalta = [];
  if (!turma.codigo) emFalta.push("Código");
  if (!turma.nome) emFalta.push("Nome");
  if (!turma.anoLetivo) emFalta.push("Ano letivo");
  if (emFalta.length > 0) {
    mostrarMensagem("#mensagem", "Preencha os campos obrigatórios: " + emFalta.join(", ") + ".");
    return;
  }

  // Ano letivo no formato 2026/2027, com anos seguidos
  const ano = turma.anoLetivo.match(/^(\d{4})\/(\d{4})$/);
  if (!ano || Number(ano[2]) !== Number(ano[1]) + 1) {
    mostrarMensagem("#mensagem", "O ano letivo deve ter o formato 2026/2027.");
    return;
  }

  const aEditar = idEmEdicao !== null;
  const url = aEditar ? `/api/turmas/${idEmEdicao}` : "/api/turmas";
  const botao = document.querySelector("#botao-guardar");
  const textoOriginal = botao.textContent;
  botao.disabled = true;                 // evita guardar duas vezes
  botao.textContent = "A guardar…";

  try {
    const resposta = await fetch(url, {
      method: aEditar ? "PUT" : "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(turma),
    });
    if (resposta.status === 401) { window.location.href = "/login.html"; return; }
    if (resposta.status === 403) { window.location.href = "/menu.html?semPermissao"; return; }
    if (resposta.status === 409) {
      mostrarMensagem("#mensagem", "Já existe uma turma com o código " + turma.codigo + ".");
      return;
    }
    if (!resposta.ok) {
      mostrarMensagem("#mensagem", "Não foi possível guardar a turma.");
      return;
    }
    mostrarMensagem("#sucesso", "Turma " + turma.codigo + (aEditar ? " atualizada." : " guardada."));
    sairDaEdicao();
    carregarTurmas();
  } catch (erro) {
    mostrarMensagem("#mensagem", "Não foi possível ligar ao servidor. Tente novamente.");
  } finally {
    botao.disabled = false;
    if (botao.textContent === "A guardar…") botao.textContent = textoOriginal;
  }
});

// ---------- Funções auxiliares ----------
function mostrarMensagem(seletor, texto) {
  document.querySelector(seletor).textContent = texto;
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

carregarTurmas();