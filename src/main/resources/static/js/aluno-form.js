// Esta página serve para criar E para editar:
//   aluno-form.html        → novo aluno  (POST)
//   aluno-form.html?id=4   → editar o aluno 4 (PUT)
const alunoId = new URLSearchParams(window.location.search).get("id");
const emEdicao = alunoId !== null;

// ---------- 1. Preparar a página ----------
async function iniciar() {
  await carregarTurmas();          // primeiro as turmas, para depois se poder selecionar a do aluno
  if (emEdicao) await carregarAluno();
}

async function carregarTurmas() {
  try {
    const resposta = await fetch("/api/turmas");
    if (resposta.status === 401) { window.location.href = "/login.html"; return; }
    const turmas = await resposta.json();
    const select = document.querySelector("#turma");
    for (const turma of turmas) {
      if (!turma.ativa) continue; 
      select.innerHTML += `<option value="${turma.id}">${esc(turma.nome)}</option>`;
    }
  } catch (erro) {
    mostrarErro("Não foi possível carregar as turmas.");
  }
}

// Só em edição: vai buscar o aluno e preenche o formulário
async function carregarAluno() {
  document.querySelector("h1").textContent = "Editar aluno";
  document.title = "Editar aluno — Caderneta Digital";
  try {
    const resposta = await fetch(`/api/alunos/${alunoId}`);
    if (resposta.status === 404) { mostrarErro("Aluno não encontrado."); return; }
    const aluno = await resposta.json();
    document.querySelector("#numeroProcesso").value = aluno.numeroProcesso;
    document.querySelector("#nome").value = aluno.nome;
    document.querySelector("#dataNascimento").value = aluno.dataNascimento || "";
    if (aluno.turma) garantirOpcaoTurma(aluno.turma);
    document.querySelector("#turma").value = aluno.turma ? aluno.turma.id : "";
  } catch (erro) {
    mostrarErro("Não foi possível carregar o aluno.");
  }
}

// ---------- 2. Ao carregar em Guardar ----------
document.querySelector("#form-aluno").addEventListener("submit", async (evento) => {
  evento.preventDefault();   // impede o browser de recarregar a página

  const numeroProcesso = document.querySelector("#numeroProcesso").value.trim();
  const nome = document.querySelector("#nome").value.trim();
  const dataNascimento = document.querySelector("#dataNascimento").value; // "AAAA-MM-DD"
  const turmaId = document.querySelector("#turma").value;

  // Campos vazios: diz exatamente o que falta
  const emFalta = [];
  if (!numeroProcesso) emFalta.push("N.º de processo");
  if (!nome) emFalta.push("Nome");
  if (!dataNascimento) emFalta.push("Data de nascimento");
  if (!turmaId) emFalta.push("Turma");
  if (emFalta.length > 0) {
    mostrarErro("Preencha os campos obrigatórios: " + emFalta.join(", ") + ".");
    return;
  }

  // Formato de cada campo
  if (!/^\d+$/.test(numeroProcesso)) {
    mostrarErro("O n.º de processo só pode ter algarismos.");
    return;
  }
  if (!/^[A-Za-zÀ-ÿ' -]{3,}$/.test(nome)) {
    mostrarErro("O nome só pode ter letras e espaços (mínimo 3 caracteres).");
    return;
  }
  if (new Date(dataNascimento) > new Date()) {
    mostrarErro("A data de nascimento não pode ser no futuro.");
    return;
  }

  // Criar → POST /api/alunos   ·   Editar → PUT /api/alunos/{id}
  const url = emEdicao ? `/api/alunos/${alunoId}?turmaId=${turmaId}` : `/api/alunos?turmaId=${turmaId}`;
  const metodo = emEdicao ? "PUT" : "POST";

  try {
    const resposta = await fetch(url, {
      method: metodo,
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ numeroProcesso, nome, dataNascimento }),
    });
    if (resposta.status === 401) { window.location.href = "/login.html"; return; }
    if (resposta.status === 409) {
      mostrarErro("Já existe um aluno com o n.º de processo " + numeroProcesso + ".");
      return;
    }

    if (resposta.status === 400) {
      const erro = await resposta.json().catch(() => ({}));
      mostrarErro(erro.message || "Dados inválidos.");
      return;
    }
    
    if (!resposta.ok) {
      mostrarErro("Não foi possível guardar o aluno.");
      return;
    }
    window.location.href = "alunos.html";
  } catch (erro) {
    mostrarErro("Não foi possível ligar ao servidor. Tente novamente.");
  }
});

// ---------- Funções auxiliares ----------
function mostrarErro(texto) {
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

iniciar();

// Em edição, se o aluno está numa turma desativada, ela não veio na lista: junta-a só para este aluno
function garantirOpcaoTurma(turma) {
  const select = document.querySelector("#turma");
  if (select.querySelector(`option[value="${turma.id}"]`)) return;   // já existe: não duplica
  select.innerHTML += `<option value="${turma.id}">${esc(turma.nome)} (desativada)</option>`;
}