const USAR_DADOS_FICTICIOS = false;

const TURMAS_FICTICIAS = [
  { id: 1, nome: "T3" },
  { id: 2, nome: "M3" },
];

// 1. Preenche a lista de turmas
async function carregarTurmas() {
  let turmas = TURMAS_FICTICIAS;

  if (!USAR_DADOS_FICTICIOS) {
    try {
      const resposta = await fetch("/api/turmas");
      if (resposta.status === 401) { window.location.href = "/login"; return; }
      turmas = await resposta.json();
    } catch (erro) {
      mostrarErro("Não foi possível carregar as turmas.");
      return;
    }
  }

  const select = document.querySelector("#turma");
  for (const turma of turmas) {
    select.innerHTML += `<option value="${turma.id}">${turma.nome}</option>`;
  }
}

// 2. Ao carregar em Guardar
document.querySelector("#form-aluno").addEventListener("submit", async (evento) => {
  evento.preventDefault();   // impede o browser de recarregar a página

  const numeroProcesso = document.querySelector("#numeroProcesso").value.trim();
  const nome = document.querySelector("#nome").value.trim();
  const dataNascimento = document.querySelector("#dataNascimento").value; // "AAAA-MM-DD"
  const turmaId = document.querySelector("#turma").value;

  // 1. Campos vazios: diz exatamente o que falta
  const emFalta = [];
  if (!numeroProcesso) emFalta.push("N.º de processo");
  if (!nome) emFalta.push("Nome");
  if (!dataNascimento) emFalta.push("Data de nascimento");
  if (!turmaId) emFalta.push("Turma");
  if (emFalta.length > 0) {
    mostrarErro("Preencha os campos obrigatórios: " + emFalta.join(", ") + ".");
    return;
  }

  // 2. Formato de cada campo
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

  if (USAR_DADOS_FICTICIOS) {
    alert("Aluno guardado (modo de teste).");
    window.location.href = "alunos.html";
    return;
  }

  try {
    const resposta = await fetch(`/api/alunos?turmaId=${turmaId}`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ numeroProcesso, nome, dataNascimento }),
    });
    if (resposta.status === 401) { window.location.href = "/login"; return; }
    if (resposta.status === 409) {
      mostrarErro("Já existe um aluno com o n.º de processo " + numeroProcesso + ".");
      return;
    }
    if (!resposta.ok) {
      let texto = "Não foi possível guardar o aluno.";
      try {
        const erro = await resposta.json();      // o back-end responde em JSON
        if (erro.message) texto = erro.message;  // usa só a mensagem, não o JSON todo
      } catch (e) { /* resposta sem JSON: fica a mensagem genérica */ }
      mostrarErro(texto);
      return;
    }
    window.location.href = "alunos.html";
  } catch (erro) {
    mostrarErro("Não foi possível ligar ao servidor. Tente novamente.");
  }
});

function mostrarErro(texto) {
  document.querySelector("#mensagem").textContent = texto;
}

carregarTurmas();