let meuId = null;

const mensagem = document.getElementById("mensagem");

function mostrarMensagem(texto, tipo = "success") {

    mensagem.textContent = texto;
    mensagem.className = "alert alert-" + tipo;
}

async function carregarPerfis() {

    const resposta = await fetch("/api/perfis");

        if (resposta.status === 401) {          // sessão expirada
        window.location.href = "/login.html";
        return;
    }
    if (resposta.status === 403) {          // sessão válida, mas sem permissão
        window.location.href = "/menu.html?semPermissao";
        return;
    }

    if (!resposta.ok) {
        throw new Error("Não foi possível carregar os perfis.");
    }

    const perfis = await resposta.json();

    const select = document.getElementById("perfilId");

    select.innerHTML = '<option value="">Selecione um perfil</option>';

    perfis.forEach(perfil => {

        const opcao = document.createElement("option");

        opcao.value = perfil.id;
        opcao.textContent = perfil.nome;

        select.appendChild(opcao);
    });
}

async function carregarUtilizadores() {

    const resposta = await fetch("/api/utilizadores");

        if (resposta.status === 401) {          // sessão expirada
        window.location.href = "/login.html";
        return;
    }
    if (resposta.status === 403) {          // sessão válida, mas sem permissão
        window.location.href = "/menu.html?semPermissao";
        return;
    }

    if (!resposta.ok) {
        throw new Error("Não foi possível carregar utilizadores.");
    }

    const utilizadores = await resposta.json();

    const tabela = document.getElementById("listaUtilizadores");

    tabela.replaceChildren();

    utilizadores.forEach(utilizador => {

        const linha = document.createElement("tr");

        const valores = [
            utilizador.id,
            utilizador.nome,
            utilizador.email,
            utilizador.perfil?.nome || "",
            utilizador.ativo ? "Ativo" : "Desativado"
        ];

        valores.forEach(valor => {
            const celula = document.createElement("td");
            celula.textContent = valor;
            linha.appendChild(celula);
        });

        const acao = document.createElement("td");

        if (utilizador.ativo && utilizador.id !== meuId) {

            const botao = document.createElement("button");

            botao.textContent = "Desativar";
            botao.className = "btn btn-danger btn-sm";

            botao.addEventListener("click", () => {
                desativarUtilizador(utilizador.id);
            });

            acao.appendChild(botao);

        } else {
            acao.textContent = utilizador.id === meuId ? "A sua conta" : "Sem ações";
        }

        linha.appendChild(acao);
        tabela.appendChild(linha);
    });
}

document.getElementById("formUtilizador")
    .addEventListener("submit", async event => {

        event.preventDefault();

        const dados = {
            nome: document.getElementById("nome").value,
            email: document.getElementById("email").value,
            password: document.getElementById("password").value,
            perfilId: Number(document.getElementById("perfilId").value)
        };

        try {

            const resposta = await fetch("/api/utilizadores", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(dados)
            });

            if (!resposta.ok) {
                throw new Error("Não foi possível criar o utilizador.");
            }

            mostrarMensagem("Utilizador criado com sucesso.");

            event.target.reset();

            await carregarUtilizadores();

        } catch (erro) {

            mostrarMensagem(erro.message, "danger");
        }
    });

async function desativarUtilizador(id) {

    if (!confirm("Tens a certeza de que pretendes desativar este utilizador?")) {
        return;
    }

    try {

        const resposta = await fetch(
            `/api/utilizadores/${id}/desativar`,
            { method: "PATCH" }
        );

        if (!resposta.ok) {
            throw new Error("Não foi possível desativar o utilizador.");
        }

        mostrarMensagem("Utilizador desativado com sucesso.");

        await carregarUtilizadores();

    } catch (erro) {

        mostrarMensagem(erro.message, "danger");
    }
}

async function terminarSessao() {

    await fetch("/api/auth/logout", {
        method: "POST"
    });

    window.location.href = "/login.html";
}

document.getElementById("btnLogout")
    .addEventListener("click", terminarSessao);

async function iniciar() {

    try {
        const sessao = await fetch("/api/auth/me");

        if (!sessao.ok) {
            window.location.href = "/login.html";
            return;
        }

        const utilizador = await sessao.json();
                meuId = utilizador.id;

        if (utilizador.perfil !== "ADMINISTRADOR") {
            window.location.href = "/menu.html";
            return;
        }

        await carregarPerfis();
        await carregarUtilizadores();

    } catch (erro) {

        mostrarMensagem(erro.message, "danger");
    }
}

iniciar();