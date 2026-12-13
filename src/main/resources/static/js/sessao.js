// Comum a todas as páginas (exceto o menu, que tem o seu próprio código):
//  1. mostra no topo o nome de quem está autenticado
//  2. faz o "Sair" funcionar (POST /api/auth/logout)
//  3. se a sessão já não for válida, leva para a página de login

async function iniciarSessao() {
  try {
    const resposta = await fetch("/api/auth/me", { credentials: "same-origin" });
    const utilizador = await resposta.json();          // falha se não vier JSON (ex.: página de login)
    document.querySelector("#saudacao").textContent = "Olá, " + utilizador.nome;
  } catch (erro) {
    window.location.href = "/login.html";
  }
}

async function sair(evento) {
  evento.preventDefault();
  try {
    await fetch("/api/auth/logout", { method: "POST", credentials: "same-origin" });
  } finally {
    window.location.href = "/login.html";
  }
}

document.querySelectorAll('a[href="/logout"]').forEach(link => link.addEventListener("click", sair));
iniciarSessao();