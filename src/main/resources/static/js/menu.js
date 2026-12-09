const USAR_DADOS_FICTICIOS = true;

// Muda para "ADMIN" para testares o que o administrador vê
const UTILIZADOR_FICTICIO = { nome: "Coordenador", perfil: "COORDENADOR" };

async function carregarMenu() {
  let utilizador = UTILIZADOR_FICTICIO;

  if (!USAR_DADOS_FICTICIOS) {
    try {
      const resposta = await fetch("/api/me");   // endpoint a combinar com o António
      if (resposta.status === 401) { window.location.href = "/login"; return; }
      utilizador = await resposta.json();
    } catch (erro) {
      window.location.href = "/login";
      return;
    }
  }

  document.querySelector("#saudacao").textContent = "Olá, " + utilizador.nome;

  // Mostra só os cartões do perfil
  const eAdmin = utilizador.perfil === "ADMIN";
  document.querySelectorAll(".so-admin").forEach(el => el.hidden = !eAdmin);
  document.querySelectorAll(".so-coordenador").forEach(el => el.hidden = eAdmin);
}

carregarMenu();