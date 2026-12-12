const formulario = document.getElementById("loginForm");
const mensagem = document.getElementById("mensagem");

formulario.addEventListener("submit", async function (event) {

    event.preventDefault();

    mensagem.classList.add("d-none");

    const dados = new URLSearchParams();

    dados.append(
        "email",
        document.getElementById("email").value
    );

    dados.append(
        "password",
        document.getElementById("password").value
    );

    try {

        const resposta = await fetch("/login", {
            method: "POST",
            headers: {
                "Content-Type": "application/x-www-form-urlencoded"
            },
            body: dados.toString(),
            credentials: "same-origin"
        });

        if (resposta.ok) {
            window.location.href = "/menu.html";
            return;
        }

        mensagem.textContent =
            "Email ou palavra-passe inválidos.";

        mensagem.classList.remove("d-none");

    } catch (erro) {

        mensagem.textContent =
            "Não foi possível estabelecer ligação ao servidor.";

        mensagem.classList.remove("d-none");
    }
});