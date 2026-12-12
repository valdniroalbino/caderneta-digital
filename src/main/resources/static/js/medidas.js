const USAR_DADOS_FICTICIOS = false;

// ---------- Dados fictícios ----------
const OCORRENCIAS_FICTICIAS = [
  { id: 10, ocorridoEm: "2026-11-30T10:30:00", tipoOcorrencia: { nome: "Agressão física" } },
];
const VINCULOS_FICTICIOS = [   // aluno + papel em cada ocorrência
  { ocorrencia: { id: 10 }, aluno: { id: 1, nome: "Ana Silva" },  papel: "autor" },
  { ocorrencia: { id: 10 }, aluno: { id: 2, nome: "Beto Costa" }, papel: "vitima" },
  { ocorrencia: { id: 10 }, aluno: { id: 3, nome: "Carla Neto" }, papel: "testemunha" },
];
const TIPOS_MEDIDA_FICTICIOS = [
  { id: 1, nome: "Advertência verbal",  apoio: false },
  { id: 2, nome: "Advertência escrita", apoio: false },
  { id: 3, nome: "Tarefa educativa",    apoio: false },
  { id: 4, nome: "Suspensão",           apoio: false },
  { id: 5, nome: "Encaminhamento",      apoio: true },
];
const UTILIZADORES_FICTICIOS = [ { id: 1, nome: "Coordenador João" } ];
let MEDIDAS_FICTICIAS = [
  { id: 100, aluno: { nome: "Ana Silva" }, tipoMedida: { nome: "Advertência escrita" },
    dataLimite: "2026-12-07", estado: "pendente" },
];

let vinculos = [];
let tiposMedida = [];
let eu = null;   // utilizador autenticado

// ---------- 1. Carregar tudo ----------
async function carregarDados() {
  let ocorrencias = OCORRENCIAS_FICTICIAS;
  let utilizadores = UTILIZADORES_FICTICIOS;
  vinculos = VINCULOS_FICTICIOS;
  tiposMedida = TIPOS_MEDIDA_FICTICIOS;

  if (!USAR_DADOS_FICTICIOS) {
        try {
      // Quem está autenticado: serve para "alterado por" e como responsável de recurso
      const respEu = await fetch("/api/auth/me");
      if (respEu.status === 401) { window.location.href = "/login"; return; }
      eu = await respEu.json();

      const respostas = await Promise.all([
        fetch("/api/ocorrencias"),
        fetch("/api/ocorrencia-alunos"),
        fetch("/api/tipos-medida"),
      ]);
      [ocorrencias, vinculos, tiposMedida] = await Promise.all(respostas.map(r => r.json()));
      tiposMedida = tiposMedida.filter(t => t.ativo !== false);

      // Só o admin pode listar utilizadores (o coordenador recebe 403).
      // Nesse caso, o responsável é quem está autenticado.
      const respUtil = await fetch("/api/utilizadores");
      utilizadores = respUtil.ok ? await respUtil.json() : [eu];
    } catch (erro) {
      mostrarErro("#mensagem", "Não foi possível carregar os dados. Tente novamente.");
      return;
    }
  }

  const selectOcorrencia = document.querySelector("#ocorrencia");
  for (const o of ocorrencias) {
    selectOcorrencia.innerHTML += `<option value="${o.id}">${formatarData(o.ocorridoEm)} · ${o.tipoOcorrencia.nome}</option>`;
  }

  const selectResponsavel = document.querySelector("#responsavel");
  for (const u of utilizadores) {
    selectResponsavel.innerHTML += `<option value="${u.id}">${u.nome}</option>`;
  }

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
    selectAluno.innerHTML += `<option value="${v.aluno.id}" data-papel="${v.papel}" ${bloqueado}>${v.aluno.nome} (${nomePapel(v.papel)})${nota}</option>`;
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
    selectTipo.innerHTML += `<option value="${t.id}">${t.nome}</option>`;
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

  const ocorrenciaId = document.querySelector("#ocorrencia").value;
  const alunoId = document.querySelector("#aluno").value;
  const tipoMedidaId = document.querySelector("#tipoMedida").value;
  const responsavelId = document.querySelector("#responsavel").value;
  const prazo = document.querySelector("#prazo").value;
  const descricao = document.querySelector("#descricao").value.trim();

  const emFalta = [];
  if (!ocorrenciaId) emFalta.push("Ocorrência");
  if (!alunoId) emFalta.push("Aluno");
  if (!tipoMedidaId) emFalta.push("Tipo de medida");
  if (!responsavelId) emFalta.push("Responsável");
  if (!prazo) emFalta.push("Prazo");
  if (emFalta.length > 0) {
    mostrarErro("#mensagem", "Preencha os campos obrigatórios: " + emFalta.join(", ") + ".");
    return;
  }


  const hoje = new Date().toISOString().substring(0, 10);   // "AAAA-MM-DD"
  if (prazo < hoje) {
    mostrarErro("#mensagem", "O prazo não pode ser anterior a hoje.");
    return;
  }

  if (USAR_DADOS_FICTICIOS) {
    const aluno = vinculos.find(v => v.aluno.id === Number(alunoId)).aluno;
    const tipo = tiposMedida.find(t => t.id === Number(tipoMedidaId));
    MEDIDAS_FICTICIAS.push({ id: Date.now(), aluno, tipoMedida: tipo, dataLimite: prazo, estado: "pendente" });
    document.querySelector("#form-medida").reset();
    limparTipos("Escolha primeiro o aluno");
    mostrarErro("#mensagem", "");
    carregarMedidas();
    return;
  }

  try {
    const url = `/api/medidas?ocorrenciaId=${ocorrenciaId}&alunoId=${alunoId}&tipoMedidaId=${tipoMedidaId}&responsavelId=${responsavelId}`;
    const resposta = await fetch(url, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ descricao, dataInicio: hoje, dataLimite: prazo }),
    });
    if (resposta.status === 401) { window.location.href = "/login"; return; }
    if (!resposta.ok) { mostrarErro("#mensagem", await resposta.text() || "Não foi possível guardar a medida."); return; }
    document.querySelector("#form-medida").reset();
    limparTipos("Escolha primeiro o aluno");
    mostrarErro("#mensagem", "");
    carregarMedidas();
  } catch (erro) {
    mostrarErro("#mensagem", "Não foi possível ligar ao servidor. Tente novamente.");
  }
});

// ---------- 5. Lista de medidas, com o estado editável ----------
async function carregarMedidas() {
  let medidas = MEDIDAS_FICTICIAS;

  if (!USAR_DADOS_FICTICIOS) {
    try {
      const resposta = await fetch("/api/medidas");
      medidas = await resposta.json();
    } catch (erro) {
      mostrarErro("#mensagem-lista", "Não foi possível carregar as medidas.");
      return;
    }
  }

  const tabela = document.querySelector("#tabela-medidas");
  tabela.innerHTML = "";
  if (medidas.length === 0) {
    tabela.innerHTML = `<tr><td colspan="4" class="text-muted">Ainda não há medidas registadas.</td></tr>`;
    return;
  }

  for (const m of medidas) {
    tabela.innerHTML += `
      <tr>
        <td>${m.aluno.nome}</td>
        <td>${m.tipoMedida.nome}</td>
        <td class="col-turma">${m.dataLimite ? formatarData(m.dataLimite) : "—"}</td>
        <td>
          <select class="form-select form-select-sm" aria-label="Estado da medida de ${m.aluno.nome}"
                  onchange="mudarEstado(${m.id}, this.value)">
            <option value="pendente"     ${m.estado === "pendente" ? "selected" : ""}>Pendente</option>
            <option value="cumprida"     ${m.estado === "cumprida" ? "selected" : ""}>Cumprida</option>
            <option value="nao_cumprida" ${m.estado === "nao_cumprida" ? "selected" : ""}>Não cumprida</option>
          </select>
        </td>
      </tr>`;
  }
}

async function mudarEstado(id, estado) {
  if (USAR_DADOS_FICTICIOS) {
    MEDIDAS_FICTICIAS.find(m => m.id === id).estado = estado;
    return;
  }
  try {
        const resposta = await fetch(`/api/medidas/${id}/estado?estado=${estado}&alteradoPorId=${eu.id}`, { method: "PATCH" });
    if (!resposta.ok) mostrarErro("#mensagem-lista", await resposta.text());
  } catch (erro) {
    mostrarErro("#mensagem-lista", "Não foi possível mudar o estado. Tente novamente.");
  }
}

// ---------- Funções auxiliares ----------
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

carregarDados();