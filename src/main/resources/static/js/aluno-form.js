const USAR_DADOS_FICTICIOS = true;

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
  const turmaId = document.querySelector("#turma").value;

  // Validação: diz exatamente o que falta
  const emFalta = [];
  if (!numeroProcesso) emFalta.push("N.º de processo");
  if (!nome) emFalta.push("Nome");
  if (!turmaId) emFalta.push("Turma");
  if (emFalta.length > 0) {
    mostrarErro("Preencha os campos obrigatórios: " + emFalta.join(", ") + ".");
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
      body: JSON.stringify({ numeroProcesso, nome }),
    });
    if (resposta.status === 401) { window.location.href = "/login"; return; }
    if (!resposta.ok) {
      const texto = await resposta.text();   // a mensagem de erro do Josemar
      mostrarErro(texto || "Não foi possível guardar o aluno.");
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