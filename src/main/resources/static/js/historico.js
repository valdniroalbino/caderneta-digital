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
    mostrarOcorrencias(filtrarPorPeriodo(ocorrencias));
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
            <span>
              ${badgeEstado(m.estado)}
              ${emAtraso(m) ? `<span class="badge text-bg-danger">Em atraso</span>` : ""}
            </span>
          </li>`).join("")}
        </ul>`;

    contentor.innerHTML += `
      <div class="card mb-3">
        <div class="card-header d-flex justify-content-between align-items-center flex-wrap gap-2">
          <span><strong>${formatarDataHora(o.ocorridoEm)}</strong> · ${esc(o.tipo)}</span>
          <span>${badgeGravidade(o.gravidade)} <span class="badge text-bg-light border">${esc(nomePapel(o.papel))}</span>
            <button type="button" class="btn btn-sm btn-outline-dark ms-2" data-editar="${o.id}">Editar</button></span>
        </div>
        <div class="card-body">
          <form class="form-editar border rounded p-3 mb-3" data-id="${o.id}" hidden novalidate>
            <div class="row g-2">
              <div class="col-12 col-md-4">
                <label for="ed-data-${o.id}" class="form-label">Data</label>
                <input id="ed-data-${o.id}" type="date" class="form-control" value="${o.ocorridoEm.substring(0, 10)}" required>
              </div>
              <div class="col-6 col-md-3">
                <label for="ed-hora-${o.id}" class="form-label">Hora</label>
                <input id="ed-hora-${o.id}" type="time" class="form-control" value="${o.ocorridoEm.substring(11, 16)}" required>
              </div>
              <div class="col-6 col-md-5">
                <label for="ed-local-${o.id}" class="form-label">Local</label>
                                <input id="ed-local-${o.id}" class="form-control" value="${esc(o.local || "")}" maxlength="150" required>
              </div>
            </div>
            <p class="erro-editar text-danger small mt-2 mb-2" role="alert"></p>
            <button type="submit" class="btn btn-sm btn-dark">Guardar alterações</button>
            <button type="button" class="btn btn-sm btn-outline-secondary ms-2" data-cancelar="${o.id}">Cancelar</button>
          </form>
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

  mostrarOcorrencias(filtrarPorPeriodo(ocorrencias));
});

document.querySelector("#btn-limpar").addEventListener("click", () => {
  document.querySelector("#form-filtro").reset();
  mostrarMensagem("");
  mostrarOcorrencias(ocorrencias);
});

// ---------- 4. Editar local, data e hora de uma ocorrência ----------
const contentorOcorrencias = document.querySelector("#lista-ocorrencias");

// Botões Editar e Cancelar de cada cartão (um só listener para todos)
contentorOcorrencias.addEventListener("click", (evento) => {
  const editar = evento.target.closest("[data-editar]");
  const cancelar = evento.target.closest("[data-cancelar]");
  if (editar) {
    const form = contentorOcorrencias.querySelector(`form[data-id="${editar.dataset.editar}"]`);
    form.hidden = false;
    form.querySelector("input").focus();
  } else if (cancelar) {
    const form = contentorOcorrencias.querySelector(`form[data-id="${cancelar.dataset.cancelar}"]`);
    form.reset();          // volta aos valores originais
    form.hidden = true;
  }
});

// Guardar as alterações de uma ocorrência
contentorOcorrencias.addEventListener("submit", async (evento) => {
  const form = evento.target.closest("form.form-editar");
  if (!form) return;
  evento.preventDefault();

  const id = form.dataset.id;
  const data = form.querySelector(`#ed-data-${id}`).value;     // "AAAA-MM-DD"
  const hora = form.querySelector(`#ed-hora-${id}`).value;     // "HH:MM"
  const local = form.querySelector(`#ed-local-${id}`).value.trim();
  const erro = form.querySelector(".erro-editar");
  erro.textContent = "";
  mostrarSucesso("");

  if (!data || !hora || !local) {
    erro.textContent = "Preencha a data, a hora e o local.";
    return;
  }
  const ocorridoEm = `${data}T${hora}:00`;
  if (new Date(ocorridoEm) > new Date()) {
    erro.textContent = "A data e a hora não podem ser no futuro.";
    return;
  }

  const botao = form.querySelector('button[type="submit"]');
  botao.disabled = true;               // evita guardar duas vezes
  botao.textContent = "A guardar…";

  try {
    const resposta = await fetch(`/api/ocorrencias/${id}`, {
      method: "PUT",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ local, ocorridoEm }),   // só os campos que mudam
    });
    if (resposta.status === 401) { window.location.href = "/login.html"; return; }
    if (resposta.status === 403) { window.location.href = "/menu.html?semPermissao"; return; }
    if (!resposta.ok) {
      const corpo = await resposta.json().catch(() => ({}));
      erro.textContent = resposta.status === 400 && corpo.message
        ? corpo.message
        : "Não foi possível guardar as alterações.";
      return;
    }
    await carregarHistorico();          // volta a desenhar com os dados novos
    mostrarSucesso("Ocorrência atualizada.");
  } catch (e) {
    erro.textContent = "Não foi possível ligar ao servidor. Tente novamente.";
  } finally {
    botao.disabled = false;
    botao.textContent = "Guardar alterações";
  }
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

// Data de hoje no fuso horário local, no formato AAAA-MM-DD
function hojeLocal() {
  const d = new Date();
  return `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, "0")}-${String(d.getDate()).padStart(2, "0")}`;
}

// Em atraso = ainda pendente e a data limite já passou (mesma regra da página das medidas)
function emAtraso(m) {
  return m.estado === "pendente" && m.dataLimite && m.dataLimite < hojeLocal();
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

function mostrarSucesso(texto) {
  document.querySelector("#sucesso").textContent = texto;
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

// Aplica o período que está nos campos do filtro (campo vazio = sem limite).
// Compara só a parte da data (os 10 primeiros caracteres de "2026-12-11T12:30:00")
function filtrarPorPeriodo(lista) {
  const inicio = document.querySelector("#dataInicio").value;
  const fim = document.querySelector("#dataFim").value;
  return lista.filter(o => {
    const dia = o.ocorridoEm.substring(0, 10);
    return (!inicio || dia >= inicio) && (!fim || dia <= fim);
  });
}

carregarHistorico();