let todosOsAlunos = [];
const alunosEnvolvidos = [];   // [{ aluno, papel }]
const externos = [];           // [{ nome, funcao, papel }]

// ---------- 1. Carregar as listas (alunos e tipos) ----------
async function carregarListas() {
  let tipos = [];
  try {
    const [respAlunos, respTipos] = await Promise.all([
      fetch("/api/alunos"),
      fetch("/api/tipos-ocorrencia"),
    ]);
    if (respAlunos.status === 401) { window.location.href = "/login.html"; return; }
    todosOsAlunos = (await respAlunos.json()).filter(a => a.ativo !== false);
    tipos = (await respTipos.json()).filter(t => t.ativo !== false);
  } catch (erro) {
    mostrarErro("Não foi possível carregar os alunos e os tipos de ocorrência.");
    return;
  }

  const selectAluno = document.querySelector("#aluno");
  for (const aluno of todosOsAlunos) {
    const turma = aluno.turma ? aluno.turma.nome : "sem turma";
    selectAluno.innerHTML += `<option value="${aluno.id}">${esc(aluno.nome)} (${esc(aluno.numeroProcesso)} · ${esc(turma)})</option>`;
  }

  const selectTipo = document.querySelector("#tipo");
  for (const tipo of tipos) {
    selectTipo.innerHTML += `<option value="${tipo.id}">${esc(tipo.nome)}</option>`;
  }
}

// ---------- 2. Adicionar e remover alunos envolvidos ----------
document.querySelector("#btn-add-aluno").addEventListener("click", () => {
  const alunoId = Number(document.querySelector("#aluno").value);
  const papel = document.querySelector("#papelAluno").value;

  if (!alunoId) { mostrarErro("Escolha um aluno antes de adicionar."); return; }
  if (alunosEnvolvidos.some(e => e.aluno.id === alunoId)) {
    mostrarErro("Esse aluno já foi adicionado.");
    return;
  }

  const aluno = todosOsAlunos.find(a => a.id === alunoId);
  alunosEnvolvidos.push({ aluno, papel });
  mostrarErro("");
  desenharAlunos();
});

function desenharAlunos() {
  const lista = document.querySelector("#lista-alunos");
  lista.innerHTML = "";
  alunosEnvolvidos.forEach((e, indice) => {
    lista.innerHTML += `
      <li class="list-group-item d-flex justify-content-between align-items-center">
        <span>${esc(e.aluno.nome)} — <strong>${esc(nomePapel(e.papel))}</strong></span>
        <button type="button" class="btn btn-sm btn-outline-danger"
                aria-label="Remover ${esc(e.aluno.nome)}" onclick="removerAluno(${indice})">✕</button>
      </li>`;
  });
}

function removerAluno(indice) {
  alunosEnvolvidos.splice(indice, 1);
  desenharAlunos();
}

// ---------- 3. Adicionar e remover pessoas externas ----------
document.querySelector("#btn-add-externo").addEventListener("click", () => {
  const nome = document.querySelector("#nomeExterno").value.trim();
  const funcao = document.querySelector("#funcaoExterno").value.trim();
  const papel = document.querySelector("#papelExterno").value;

  if (!nome) { mostrarErro("Escreva o nome da pessoa antes de adicionar."); return; }

  externos.push({ nome, funcao, papel });
  document.querySelector("#nomeExterno").value = "";
  document.querySelector("#funcaoExterno").value = "";
  mostrarErro("");
  desenharExternos();
});

function desenharExternos() {
  const lista = document.querySelector("#lista-externos");
  lista.innerHTML = "";
  externos.forEach((e, indice) => {
    lista.innerHTML += `
      <li class="list-group-item d-flex justify-content-between align-items-center">
        <span>${esc(e.nome)}${e.funcao ? " (" + esc(e.funcao) + ")" : ""} — <strong>${esc(nomePapel(e.papel))}</strong></span>
        <button type="button" class="btn btn-sm btn-outline-danger"
                aria-label="Remover ${esc(e.nome)}" onclick="removerExterno(${indice})">✕</button>
      </li>`;
  });
}

function removerExterno(indice) {
  externos.splice(indice, 1);
  desenharExternos();
}

// ---------- 4. Guardar ----------
document.querySelector("#form-ocorrencia").addEventListener("submit", async (evento) => {
  evento.preventDefault();
  mostrarSucesso("");

  const dados = {
    data: document.querySelector("#data").value,
    hora: document.querySelector("#hora").value,
    local: document.querySelector("#local").value.trim(),
    tipoId: document.querySelector("#tipo").value,
    gravidade: document.querySelector("#gravidade").value,
    descricao: document.querySelector("#descricao").value.trim(),
  };

  // Validação: lista exatamente o que falta (critério 7 da #8)
  const emFalta = [];
  if (alunosEnvolvidos.length === 0) emFalta.push("pelo menos um aluno");
  if (!dados.data) emFalta.push("Data");
  if (!dados.hora) emFalta.push("Hora");
  if (!dados.local) emFalta.push("Local");
  if (!dados.tipoId) emFalta.push("Tipo");
  if (!dados.gravidade) emFalta.push("Gravidade");
  if (!dados.descricao) emFalta.push("Descrição");
  if (emFalta.length > 0) {
    mostrarErro("Preencha os campos obrigatórios: " + emFalta.join(", ") + ".");
    return;
  }

  // Evita gravar duas vezes com duplo clique
  const botao = evento.submitter;
  botao.disabled = true;
  botao.textContent = "A guardar…";

  try {
    // Passo 1: criar a ocorrência (quem regista é definido pelo servidor, a partir da sessão)
    const resposta = await fetch(`/api/ocorrencias?tipoOcorrenciaId=${dados.tipoId}`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({
        gravidade: dados.gravidade,
        descricao: dados.descricao,
        local: dados.local,
        ocorridoEm: `${dados.data}T${dados.hora}:00`,
      }),
    });
    if (resposta.status === 401) { window.location.href = "/login.html"; return; }
    if (!resposta.ok) { mostrarErro(await lerErro(resposta, "Não foi possível guardar a ocorrência.")); return; }
    const ocorrencia = await resposta.json();

    // Passo 2: associar cada aluno com o seu papel
    for (const e of alunosEnvolvidos) {
      const r = await fetch(
        `/api/ocorrencia-alunos?ocorrenciaId=${ocorrencia.id}&alunoId=${e.aluno.id}&papel=${e.papel}`,
        { method: "POST" });
      if (!r.ok) throw new Error(`Falhou ao associar ${e.aluno.nome}: ` + await lerErro(r, "erro no servidor."));
    }

    // Passo 3: registar cada pessoa externa
    for (const e of externos) {
      const r = await fetch(`/api/ocorrencia-externos?ocorrenciaId=${ocorrencia.id}`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ nome: e.nome, papel: e.papel, observacoes: e.funcao }),
      });
      if (!r.ok) throw new Error(`Falhou ao registar ${e.nome}: ` + await lerErro(r, "erro no servidor."));
    }

    // Sucesso: mensagem clara e formulário limpo para a próxima ocorrência
    const n = alunosEnvolvidos.length;
    mostrarSucesso(`Ocorrência registada com ${n} aluno(s)` +
      (externos.length ? ` e ${externos.length} pessoa(s) externa(s).` : "."));
    document.querySelector("#form-ocorrencia").reset();
    alunosEnvolvidos.length = 0;
    externos.length = 0;
    desenharAlunos();
    desenharExternos();
    mostrarErro("");
    window.scrollTo({ top: 0, behavior: "smooth" });
  } catch (erro) {
    mostrarErro(erro.message || "Não foi possível ligar ao servidor. Tente novamente.");
  } finally {
    botao.disabled = false;
    botao.textContent = "Guardar";
  }
});

// ---------- Funções auxiliares ----------

// Lê a mensagem de erro do back-end (JSON ou texto) ou devolve uma genérica
async function lerErro(resposta, generica) {
  try {
    const texto = await resposta.text();
    try { return JSON.parse(texto).message || generica; } catch (e) { return texto || generica; }
  } catch (e) {
    return generica;
  }
}

function nomePapel(papel) {
  return { autor: "Autor", vitima: "Vítima", testemunha: "Testemunha", interveniente: "Interveniente" }[papel] || papel;
}

function mostrarErro(texto) {
  document.querySelector("#mensagem").textContent = texto;
}

// Caixa verde de sucesso, criada por cima do formulário
function mostrarSucesso(texto) {
  let caixa = document.querySelector("#sucesso");
  if (!caixa) {
    caixa = document.createElement("div");
    caixa.id = "sucesso";
    caixa.className = "alert alert-success";
    caixa.setAttribute("role", "status");
    const form = document.querySelector("#form-ocorrencia");
    form.parentNode.insertBefore(caixa, form);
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

carregarListas();