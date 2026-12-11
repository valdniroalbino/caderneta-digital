// true = usa dados fictícios; false = usa a API do Josemar
const USAR_DADOS_FICTICIOS = false;

const ALUNOS_FICTICIOS = [
  { id: 1, numeroProcesso: "1001", nome: "Ana Silva",  turma: { nome: "T3" }, ativo: true },
  { id: 2, numeroProcesso: "1002", nome: "Beto Costa", turma: { nome: "M3" }, ativo: true },
  { id: 3, numeroProcesso: "1003", nome: "Carla Neto", turma: { nome: "T3" }, ativo: false },
];

let todosOsAlunos = [];   // guarda a lista completa, para a pesquisa filtrar

// 1. Vai buscar os alunos (fictícios ou à API)
async function carregarAlunos() {
  if (USAR_DADOS_FICTICIOS) {
    todosOsAlunos = ALUNOS_FICTICIOS;
  } else {
    try {
      const resposta = await fetch("/api/alunos");
      if (resposta.status === 401) { window.location.href = "/login"; return; }
      if (!resposta.ok) throw new Error("Erro " + resposta.status);
      todosOsAlunos = await resposta.json();
    } catch (erro) {
      document.querySelector("#mensagem").textContent =
        "Não foi possível carregar os alunos. Tente novamente.";
      return;
    }
  }
  mostrarAlunos(todosOsAlunos);
}

// 2. Desenha as linhas da tabela
function mostrarAlunos(alunos) {
  const tabela = document.querySelector("#tabela-alunos");
  tabela.innerHTML = "";

  if (alunos.length === 0) {
    tabela.innerHTML = `<tr><td colspan="5" class="text-muted">Nenhum aluno encontrado.</td></tr>`;
    return;
  }

  for (const aluno of alunos) {
    const estado = aluno.ativo
      ? `<span class="badge bg-success">Ativo</span>`
      : `<span class="badge bg-secondary">Inativo</span>`;

    tabela.innerHTML += `
      <tr>
        <td>${aluno.numeroProcesso}</td>
        <td>${aluno.nome}</td>
        <td class="col-turma">${aluno.turma ? aluno.turma.nome : "—"}</td>
        <td>${estado}</td>
        <td class="text-end">
          <a href="historico.html?alunoId=${aluno.id}" class="btn btn-sm btn-outline-dark">Ver histórico</a>
        </td>
      </tr>`;
  }
}

// 3. Pesquisa: filtra enquanto se escreve
document.querySelector("#pesquisa").addEventListener("input", (evento) => {
  const texto = evento.target.value.toLowerCase();
  const filtrados = todosOsAlunos.filter(aluno =>
    aluno.nome.toLowerCase().includes(texto) ||
    aluno.numeroProcesso.includes(texto)
  );
  mostrarAlunos(filtrados);
});

carregarAlunos();