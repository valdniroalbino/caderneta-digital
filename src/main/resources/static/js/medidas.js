let vinculos = [];      // aluno + papel em cada ocorrência
let tiposMedida = [];

// ---------- 1. Carregar tudo ----------
async function carregarDados() {
  let ocorrencias = [];
  let eu = null;
  try {
    const respEu = await fetch("/api/auth/me");
    if (respEu.status === 401) { window.location.href = "/login.html"; return; }
    eu = await respEu.json();

    const respostas = await Promise.all([
      fetch("/api/ocorrencias"),
      fetch("/api/ocorrencia-alunos"),
      fetch("/api/tipos-medida"),
    ]);
    [ocorrencias, vinculos, tiposMedida] = await Promise.all(respostas.map(r => r.json()));
    tiposMedida = tiposMedida.filter(t => t.ativo !== false);
  } catch (erro) {
    mostrarErro("#mensagem", "Não foi possível carregar os dados. Tente novamente.");
    return;
  }

  const selectOcorrencia = document.querySelector("#ocorrencia");
  for (const o of ocorrencias) {
    selectOcorrencia.innerHTML += `<option value="${o.id}">${formatarData(o.ocorridoEm)} · ${esc(o.tipoOcorrencia.nome)}</option>`;
  }

  // O responsável é sempre quem regista a medida (decidido no servidor, a partir da sessão).
  // O campo fica só a mostrar essa informação.
  const selectResponsavel = document.querySelector("#responsavel");
  selectResponsavel.innerHTML = `<option>${esc(eu.nome)}</option>`;
  selectResponsavel.disabled = true;
  selectResponsavel.insertAdjacentHTML("afterend",
    `<div class="form-text">A medida fica sob a responsabilidade de quem a regista.</div>`);

  carregarMedidas();
}

// ---------- 2. Ao escolher a ocorrência: mostra só os alunos dessa ocorrência ----------
document.querySelector("#ocorrencia").addEventListener("change", (evento) => {
  const ocorrenciaId = Number(evento.target.value);
  const selectAluno = document.querySelector("#aluno");
  selectAluno.innerHTML = `<option value="">Escolha o aluno</option>`;

  const daOcorrencia = vinculos.filter(v => v.ocorrencia.id === ocorrenciaId);
  for (const v of daOcorrencia) {
    // A testemunha aparece, mas não se pode escolher (critério 2 da #9)
    const bloqueado = v.papel === "testemunha" ? "disabled" : "";
    const nota = v.papel === "testemunha" ? " — não recebe medida" : "";
    selectAluno.innerHTML += `<option value="${v.aluno.id}" data-papel="${esc(v.papel)}" ${bloqueado}>${esc(v.aluno.nome)} (${esc(nomePapel(v.papel))})${nota}</option>`;
  }

  selectAluno.disabled = !ocorrenciaId;
  limparTipos("Escolha primeiro o aluno");
});

// ---------- 3. Ao escolher o aluno: filtra os tipos pelo papel ----------
document.querySelector("#aluno").addEventListener("change", (evento) => {
  const opcao = evento.target.selectedOptions[0];
  const papel = opcao ? opcao.dataset.papel : "";
  if (!papel) { limparTipos("Escolha primeiro o aluno"); return; }

  // Autor: tipos disciplinares e de apoio · Vítima: só tipos de apoio
  const permitidos = papel === "vitima" ? tiposMedida.filter(t => t.apoio) : tiposMedida;

  const selectTipo = document.querySelector("#tipoMedida");
  selectTipo.innerHTML = `<option value="">Escolha o tipo</option>`;
  for (const t of permitidos) {
    selectTipo.innerHTML += `<option value="${t.id}">${esc(t.nome)}</option>`;
  }
  selectTipo.disabled = false;
  document.querySelector("#ajuda-tipo").textContent =
    papel === "vitima" ? "Vítima: só pode receber medidas de apoio." : "";
});

function limparTipos(texto) {
  const selectTipo = document.querySelector("#tipoMedida");
  selectTipo.innerHTML = `<option value="">${texto}</option>`;
  selectTipo.disabled = true;
  document.querySelector("#ajuda-tipo").textContent = "";
}

// ---------- 4. Guardar a medida ----------
document.querySelector("#form-medida").addEventListener("submit", async (evento) => {
  evento.preventDefault();
  mostrarErro("#mensagem", "");
  mostrarSucesso("");

  const ocorrenciaId = document.querySelector("#ocorrencia").value;
  const alunoId = document.querySelector("#aluno").value;
  const tipoMedidaId = document.querySelector("#tipoMedida").value;
  const prazo = document.querySelector("#prazo").value;
  const descricao = document.querySelector("#descricao").value.trim();

  const emFalta = [];
  if (!ocorrenciaId) emFalta.push("Ocorrência");
  if (!alunoId) emFalta.push("Aluno");
  if (!tipoMedidaId) emFalta.push("Tipo de medida");
  if (!prazo) emFalta.push("Prazo");
  if (emFalta.length > 0) {
    mostrarErro("#mensagem", "Preencha os campos obrigatórios: " + emFalta.join(", ") + ".");
    return;
  }

  const hoje = hojeLocal();
  if (prazo < hoje) {
    mostrarErro("#mensagem", "O prazo não pode ser anterior a hoje.");
    return;
  }

  const botao = evento.submitter;
  botao.disabled = true;               // evita gravar duas vezes
  botao.textContent = "A guardar…";

  try {
    // O responsável é definido pelo servidor (utilizador autenticado)
    const url = `/api/medidas?ocorrenciaId=${ocorrenciaId}&alunoId=${alunoId}&tipoMedidaId=${tipoMedidaId}`;
    const resposta = await fetch(url, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ descricao, dataInicio: hoje, dataLimite: prazo }),
    });
    if (resposta.status === 401) { window.location.href = "/login.html"; return; }
    if (!resposta.ok) {
      mostrarErro("#mensagem", await lerErro(resposta, "Não foi possível guardar a medida."));
      return;
    }
    document.querySelector("#form-medida").reset();
    document.querySelector("#aluno").disabled = true;
    limparTipos("Escolha primeiro o aluno");
    mostrarSucesso("Medida registada.");
    carregarMedidas();
  } catch (erro) {
    mostrarErro("#mensagem", "Não foi possível ligar ao servidor. Tente novamente.");
  } finally {
    botao.disabled = false;
    botao.textContent = "Guardar medida";
  }
});

// ---------- 5. Lista de medidas, com o estado editável ----------
async function carregarMedidas() {
  let medidas = [];
  try {
    const resposta = await fetch("/api/medidas");
    medidas = await resposta.json();
  } catch (erro) {
    mostrarErro("#mensagem-lista", "Não foi possível carregar as medidas.");
    return;
  }

  const tabela = document.querySelector("#tabela-medidas");
  tabela.innerHTML = "";
  if (medidas.length === 0) {
    tabela.innerHTML = `<tr><td colspan="4" class="text-muted">Ainda não há medidas registadas.</td></tr>`;
    return;
  }

  for (const m of medidas) {
    tabela.innerHTML += `
      <tr class="${emAtraso(m) ? "table-danger" : ""}">
        <td>${esc(m.aluno.nome)}</td>
        <td>${esc(m.tipoMedida.nome)}</td>
        <td class="col-turma">${m.dataLimite ? formatarData(m.dataLimite) : "—"}</td>
        <td>
          <select class="form-select form-select-sm" aria-label="Estado da medida de ${esc(m.aluno.nome)}"
                  onchange="mudarEstado(${m.id}, this.value)">
            <option value="pendente"     ${m.estado === "pendente" ? "selected" : ""}>Pendente</option>
            <option value="cumprida"     ${m.estado === "cumprida" ? "selected" : ""}>Cumprida</option>
            <option value="nao_cumprida" ${m.estado === "nao_cumprida" ? "selected" : ""}>Não cumprida</option>
          </select>
          ${emAtraso(m) ? `<span class="badge text-bg-danger mt-1">Em atraso</span>` : ""}
        </td>
      </tr>`;
  }
}

async function mudarEstado(id, estado) {
  mostrarErro("#mensagem-lista", "");
  try {
    // Quem altera é definido pelo servidor (utilizador autenticado)
    const resposta = await fetch(`/api/medidas/${id}/estado?estado=${estado}`, { method: "PATCH" });
    if (resposta.status === 401) { window.location.href = "/login.html"; return; }
    if (!resposta.ok) mostrarErro("#mensagem-lista", await lerErro(resposta, "Não foi possível mudar o estado."));
    else await carregarMedidas();   // atualiza a etiqueta "Em atraso"
  } catch (erro) {
    mostrarErro("#mensagem-lista", "Não foi possível mudar o estado. Tente novamente.");
  }
}

// ---------- Funções auxiliares ----------

// Data de hoje no fuso horário local, no formato AAAA-MM-DD
function hojeLocal() {
  const d = new Date();
  return `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, "0")}-${String(d.getDate()).padStart(2, "0")}`;
}

// Em atraso = ainda pendente e a data limite já passou (o próprio dia ainda conta como dentro do prazo)
function emAtraso(m) {
  return m.estado === "pendente" && m.dataLimite && m.dataLimite < hojeLocal();
}

// Lê a mensagem de erro do back-end (JSON ou texto) ou devolve uma genérica
async function lerErro(resposta, generica) {
  try {
    const texto = await resposta.text();
    try { return JSON.parse(texto).message || generica; } catch (e) { return texto || generica; }
  } catch (e) {
    return generica;
  }
}

function formatarData(texto) {
  const [ano, mes, dia] = texto.substring(0, 10).split("-");
  return `${dia}/${mes}/${ano}`;
}

function nomePapel(papel) {
  return { autor: "Autor", vitima: "Vítima", testemunha: "Testemunha" }[papel] || papel;
}

function mostrarErro(seletor, texto) {
  document.querySelector(seletor).textContent = texto;
}

// Caixa verde de sucesso, criada por cima do botão
function mostrarSucesso(texto) {
  let caixa = document.querySelector("#sucesso");
  if (!caixa) {
    caixa = document.createElement("div");
    caixa.id = "sucesso";
    caixa.className = "alert alert-success";
    caixa.setAttribute("role", "status");
    document.querySelector("#mensagem").insertAdjacentElement("afterend", caixa);
  }
  caixa.textContent = texto;
  caixa.hidden = !texto;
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

carregarDados();