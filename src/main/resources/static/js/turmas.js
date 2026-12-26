// ---------- 1. Carregar e mostrar as turmas ----------
async function carregarTurmas() {
  try {
    const resposta = await fetch("/api/turmas");
    if (resposta.status === 401) { window.location.href = "/login.html"; return; }
    if (!resposta.ok) throw new Error("Erro " + resposta.status);
    mostrarTurmas(await resposta.json());
  } catch (erro) {
    mostrarMensagem("#mensagem", "Não foi possível carregar as turmas. Tente novamente.");
  }
}

function mostrarTurmas(turmas) {
  const tabela = document.querySelector("#tabela-turmas");
  tabela.innerHTML = "";

  if (turmas.length === 0) {
    tabela.innerHTML = `<tr><td colspan="4" class="text-muted">Ainda não há turmas registadas.</td></tr>`;
    return;
  }

  for (const t of turmas) {
    const detalhes = [t.curso, t.classe, t.turno].filter(Boolean).join(" · ") || "—";
    tabela.innerHTML += `
      <tr>
        <td>${esc(t.codigo)}</td>
        <td>${esc(t.nome)}</td>
        <td>${esc(t.anoLetivo)}</td>
        <td class="col-turma">${esc(detalhes)}</td>
      </tr>`;
  }
}

// ---------- 2. Guardar uma nova turma ----------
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

  const botao = evento.submitter;
  botao.disabled = true;                 // evita guardar duas vezes
  botao.textContent = "A guardar…";

  try {
    const resposta = await fetch("/api/turmas", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(turma),
    });
    if (resposta.status === 401) { window.location.href = "/login.html"; return; }
    if (resposta.status === 409) {
      mostrarMensagem("#mensagem", "Já existe uma turma com o código " + turma.codigo + ".");
      return;
    }
    if (!resposta.ok) {
      mostrarMensagem("#mensagem", "Não foi possível guardar a turma.");
      return;
    }
    document.querySelector("#form-turma").reset();
    mostrarMensagem("#sucesso", "Turma " + turma.codigo + " guardada.");
    carregarTurmas();
  } catch (erro) {
    mostrarMensagem("#mensagem", "Não foi possível ligar ao servidor. Tente novamente.");
  } finally {
    botao.disabled = false;
    botao.textContent = "Guardar turma";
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