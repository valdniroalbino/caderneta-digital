const USAR_DADOS_FICTICIOS = false;

const ALUNOS_FICTICIOS = [
  { id: 1, numeroProcesso: "1001", nome: "Ana Silva",  turma: { nome: "T3" } },
  { id: 2, numeroProcesso: "1002", nome: "Beto Costa", turma: { nome: "M3" } },
];
const TIPOS_FICTICIOS = [
  { id: 1, nome: "Agressão física" },
  { id: 2, nome: "Agressão verbal ou ameaça" },
  { id: 3, nome: "Indisciplina na sala" },
];

let todosOsAlunos = [];
const alunosEnvolvidos = [];   // [{ aluno, papel }]
const externos = [];           // [{ nome, funcao, papel }]

// ---------- 1. Carregar as listas (alunos e tipos) ----------
async function carregarListas() {
  let tipos = TIPOS_FICTICIOS;
  todosOsAlunos = ALUNOS_FICTICIOS;

  if (!USAR_DADOS_FICTICIOS) {
    try {
      const [respAlunos, respTipos] = await Promise.all([
        fetch("/api/alunos"),
        fetch("/api/tipos-ocorrencia"),
      ]);
      if (respAlunos.status === 401) { window.location.href = "/login"; return; }
      todosOsAlunos = (await respAlunos.json()).filter(a => a.ativo !== false);
      tipos = await respTipos.json();
    } catch (erro) {
      mostrarErro("Não foi possível carregar os alunos e os tipos de ocorrência.");
      return;
    }
  }

  const selectAluno = document.querySelector("#aluno");
  for (const aluno of todosOsAlunos) {
    const turma = aluno.turma ? aluno.turma.nome : "sem turma";
    selectAluno.innerHTML += `<option value="${aluno.id}">${aluno.nome} (${aluno.numeroProcesso} · ${turma})</option>`;
  }

  const selectTipo = document.querySelector("#tipo");
  for (const tipo of tipos) {
    selectTipo.innerHTML += `<option value="${tipo.id}">${tipo.nome}</option>`;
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
        <span>${e.aluno.nome} — <strong>${nomePapel(e.papel)}</strong></span>
        <button type="button" class="btn btn-sm btn-outline-danger"
                aria-label="Remover ${e.aluno.nome}" onclick="removerAluno(${indice})">✕</button>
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
        <span>${e.nome}${e.funcao ? " (" + e.funcao + ")" : ""} — <strong>${nomePapel(e.papel)}</strong></span>
        <button type="button" class="btn btn-sm btn-outline-danger"
                aria-label="Remover ${e.nome}" onclick="removerExterno(${indice})">✕</button>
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

  if (USAR_DADOS_FICTICIOS) {
    alert(`Ocorrência guardada (modo de teste) com ${alunosEnvolvidos.length} aluno(s) e ${externos.length} pessoa(s) externa(s).`);
    window.location.href = "alunos.html";
    return;
  }

  try {
    // Passo 1: saber quem está autenticado e criar a ocorrência
    const eu = await (await fetch("/api/auth/me")).json();
    const resposta = await fetch(`/api/ocorrencias?tipoOcorrenciaId=${dados.tipoId}&registadoPorId=${eu.id}`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({
        gravidade: dados.gravidade,
        descricao: dados.descricao,
        local: dados.local,
        ocorridoEm: `${dados.data}T${dados.hora}:00`,
      }),
    });
    if (resposta.status === 401) { window.location.href = "/login"; return; }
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

    window.location.href = "alunos.html";
  } catch (erro) {
    mostrarErro(erro.message || "Não foi possível ligar ao servidor. Tente novamente.");
  }
});

// ---------- Funções auxiliares ---------

// Lê a mensagem de erro do back-end (JSON) ou devolve uma genérica
async function lerErro(resposta, generica) {
  try {
    const erro = await resposta.json();
    return erro.message || generica;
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

carregarListas();