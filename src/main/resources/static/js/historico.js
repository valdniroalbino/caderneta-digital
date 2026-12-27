// historico.html?alunoId=4  → histórico do aluno 4
const alunoId = new URLSearchParams(window.location.search).get("alunoId");

let ocorrencias = [];        // vêm da API já ordenadas da mais recente para a mais antiga
let medidasPorOcorrencia = {};  // { idOcorrencia: [medidas...] }

// ---------- 1. Carregar o histórico ----------
async function carregarHistorico() {
  if (!alunoId) { mostrarMensagem("Nenhum aluno escolhido. Volte à lista de alunos."); return; }

  try {
    // O histórico (António) traz o aluno, as ocorrências e as medidas.
    // As medidas do histórico não dizem a que ocorrência pertencem,
    // por isso vamos também a /api/medidas buscar essa ligação.
    const [respHistorico, respMedidas] = await Promise.all([
      fetch(`/api/alunos/${alunoId}/historico`),
      fetch("/api/medidas"),
    ]);
    if (respHistorico.status === 401) { window.location.href = "/login.html"; return; }
    if (respHistorico.status === 404) { mostrarMensagem("Aluno não encontrado."); return; }
    if (!respHistorico.ok) throw new Error("Erro " + respHistorico.status);

    const historico = await respHistorico.json();
    const todasAsMedidas = respMedidas.ok ? await respMedidas.json() : [];

    document.querySelector("#dados-aluno").textContent =
      `${historico.nomeAluno} · n.º de processo ${historico.numeroProcesso}`;

    // id da medida → id da ocorrência
    const ocorrenciaDaMedida = {};
    for (const m of todasAsMedidas) ocorrenciaDaMedida[m.id] = m.ocorrencia.id;

    // Agrupa as medidas do aluno pela ocorrência a que pertencem
    medidasPorOcorrencia = {};
    for (const m of historico.medidas) {
      const idOcorrencia = ocorrenciaDaMedida[m.id];
      (medidasPorOcorrencia[idOcorrencia] ??= []).push(m);
    }

    ocorrencias = historico.ocorrencias;
    mostrarOcorrencias(ocorrencias);
  } catch (erro) {
    mostrarMensagem("Não foi possível carregar o histórico. Tente novamente.");
  }
}

// ---------- 2. Desenhar as ocorrências e as respetivas medidas ----------
function mostrarOcorrencias(lista) {
  const contentor = document.querySelector("#lista-ocorrencias");
  contentor.innerHTML = "";

  document.querySelector("#resumo").textContent =
    lista.length === 1 ? "1 ocorrência" : `${lista.length} ocorrências`;

  if (lista.length === 0) {
    contentor.innerHTML = `<p class="text-muted">Sem ocorrências neste período.</p>`;
    return;
  }

  for (const o of lista) {
    const medidas = medidasPorOcorrencia[o.id] || [];

    const linhasMedidas = medidas.length === 0
      ? `<p class="text-muted mb-0">Sem medidas aplicadas a este aluno nesta ocorrência.</p>`
      : `<ul class="list-group">${medidas.map(m => `
          <li class="list-group-item d-flex justify-content-between align-items-center flex-wrap gap-2">
            <span>
              <strong>${esc(m.tipoMedida)}</strong>
              ${m.descricao ? " — " + esc(m.descricao) : ""}
              <br><small class="text-muted">Prazo: ${m.dataLimite ? formatarData(m.dataLimite) : "—"}</small>
            </span>
            ${badgeEstado(m.estado)}
          </li>`).join("")}
        </ul>`;

    contentor.innerHTML += `
      <div class="card mb-3">
        <div class="card-header d-flex justify-content-between align-items-center flex-wrap gap-2">
          <span><strong>${formatarDataHora(o.ocorridoEm)}</strong> · ${esc(o.tipo)}</span>
          <span>${badgeGravidade(o.gravidade)} <span class="badge text-bg-light border">${esc(nomePapel(o.papel))}</span></span>
        </div>
        <div class="card-body">
          <p class="mb-1"><span class="text-muted">Local:</span> ${esc(o.local || "—")}</p>
          <p class="mb-3">${esc(o.descricao || "")}</p>
          <h2 class="h6">Medidas</h2>
          ${linhasMedidas}
        </div>
      </div>`;
  }
}

// ---------- 3. Filtro por período ----------
document.querySelector("#form-filtro").addEventListener("submit", (evento) => {
  evento.preventDefault();
  const inicio = document.querySelector("#dataInicio").value;   // "AAAA-MM-DD" ou ""
  const fim = document.querySelector("#dataFim").value;

  if (inicio && fim && inicio > fim) {
    mostrarMensagem("A data inicial não pode ser posterior à data final.");
    return;
  }
  mostrarMensagem("");

  // Compara só a parte da data (os 10 primeiros caracteres de "2026-12-11T12:30:00")
  const filtradas = ocorrencias.filter(o => {
    const dia = o.ocorridoEm.substring(0, 10);
    return (!inicio || dia >= inicio) && (!fim || dia <= fim);
  });
  mostrarOcorrencias(filtradas);
});

document.querySelector("#btn-limpar").addEventListener("click", () => {
  document.querySelector("#form-filtro").reset();
  mostrarMensagem("");
  mostrarOcorrencias(ocorrencias);
});

// ---------- Funções auxiliares ----------
function badgeGravidade(g) {
  const cor = { leve: "text-bg-secondary", grave: "text-bg-warning", "muito grave": "text-bg-danger" }[g] || "text-bg-light";
  return `<span class="badge ${cor}">${esc(g)}</span>`;
}

function badgeEstado(e) {
  const info = {
    pendente: ["text-bg-warning", "Pendente"],
    cumprida: ["text-bg-success", "Cumprida"],
    nao_cumprida: ["text-bg-danger", "Não cumprida"],
  }[e] || ["text-bg-light", e];
  return `<span class="badge ${info[0]}">${esc(info[1])}</span>`;
}

function nomePapel(papel) {
  return { autor: "Autor", vitima: "Vítima", testemunha: "Testemunha" }[papel] || papel;
}

function formatarData(texto) {
  const [ano, mes, dia] = texto.substring(0, 10).split("-");
  return `${dia}/${mes}/${ano}`;
}

function formatarDataHora(texto) {
  return formatarData(texto) + " " + texto.substring(11, 16);
}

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

carregarHistorico();