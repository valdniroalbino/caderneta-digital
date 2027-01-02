// Ocorrências: listar todas, das mais recentes para as mais antigas (RF14)

// ---------- 1. Carregar as ocorrências ----------
async function carregarOcorrencias() {
  try {
    const resposta = await fetch("/api/ocorrencias");
    if (resposta.status === 401) { window.location.href = "/login.html"; return; }
    if (resposta.status === 403) { window.location.href = "/menu.html?semPermissao"; return; }
    if (!resposta.ok) throw new Error("Erro " + resposta.status);

    const ocorrencias = await resposta.json();
    // Mais recente primeiro: "2027-01-02T10:00" > "2026-12-30T09:00" (texto ISO ordena como data)
    ocorrencias.sort((a, b) => b.ocorridoEm.localeCompare(a.ocorridoEm));
    mostrarOcorrencias(ocorrencias);
  } catch (erro) {
    document.querySelector("#mensagem").textContent =
      "Não foi possível carregar as ocorrências. Tente novamente.";
  }
}

// ---------- 2. Mostrar na tabela ----------
function mostrarOcorrencias(lista) {
  const tabela = document.querySelector("#tabela-ocorrencias");

  if (lista.length === 0) {
    tabela.innerHTML = `<tr><td colspan="5" class="text-muted">Sem ocorrências registadas.</td></tr>`;
    return;
  }

  tabela.innerHTML = lista.map(o => `
    <tr>
      <td class="text-nowrap">${formatarDataHora(o.ocorridoEm)}</td>
      <td>${esc(o.tipoOcorrencia ? o.tipoOcorrencia.nome : "—")}</td>
      <td>${badgeGravidade(o.gravidade)}</td>
      <td class="col-turma">${esc(o.local || "—")}</td>
      <td class="col-turma">${esc(o.registadoPor ? o.registadoPor.nome : "—")}</td>
    </tr>`).join("");
}

// ---------- 3. Funções auxiliares ----------
function badgeGravidade(g) {
  const cor = { leve: "text-bg-secondary", grave: "text-bg-warning", "muito grave": "text-bg-danger" }[g] || "text-bg-light";
  return `<span class="badge ${cor}">${esc(g)}</span>`;
}

function formatarDataHora(texto) {
  const [ano, mes, dia] = texto.substring(0, 10).split("-");
  return `${dia}/${mes}/${ano} ${texto.substring(11, 16)}`;
}

function esc(texto) {
  return String(texto ?? "")
    .replace(/&/g, "&amp;").replace(/</g, "&lt;").replace(/>/g, "&gt;")
    .replace(/"/g, "&quot;").replace(/'/g, "&#39;");
}

carregarOcorrencias();