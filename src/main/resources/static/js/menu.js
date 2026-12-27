async function carregarMenu() {
    try {
        const resposta = await fetch("/api/auth/me", {
            credentials: "same-origin"
        });
        if (resposta.status === 401) {
            window.location.href = "/login.html?expired";
            return;
        }
        if (!resposta.ok) {
            throw new Error("Falha ao consultar sessão.");
        }
        const utilizador = await resposta.json();

        document.querySelector("#saudacao").textContent =
            "Olá, " + utilizador.nome;
//mostra apenas os cartões do perfil 
        const eAdmin =
            utilizador.perfil.toUpperCase() === "ADMINISTRADOR";

        document.querySelectorAll(".so-admin").forEach(elemento => {
            elemento.hidden = !eAdmin;
        });

        document.querySelectorAll(".so-coordenador").forEach(elemento => {
            elemento.hidden = eAdmin;
        });

    } catch (erro) {

        window.location.href = "/login.html";
    }
}

async function terminarSessao() {
    try {
        const resposta = await fetch("/api/auth/logout", {
            method: "POST",
            credentials: "same-origin"
        });
        if (resposta.ok) {
            window.location.href = "/login.html";
        }
    } catch (erro) {
        alert("Não foi possível terminar a sessão.");
    }
}

document.addEventListener("DOMContentLoaded", () => {
    carregarMenu();
        if (new URLSearchParams(window.location.search).has("semPermissao")) {
        document.getElementById("avisoPermissao").hidden = false;
    }
    const botaoLogout = document.getElementById("btnLogout");
    if (botaoLogout) {
        botaoLogout.addEventListener("click", terminarSessao);
    }
});