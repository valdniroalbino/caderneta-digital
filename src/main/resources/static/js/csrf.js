
 // Protecção CSRF para os pedidos feitos pelo frontend.
 // O servidor cria o cookie XSRF-TOKEN. Para operações que alteram
 // dados, este script envia o mesmo valor no cabeçalho X-XSRF-TOKEN.
 
(function () {
    "use strict";

    const metodosSeguros = new Set(["GET", "HEAD", "OPTIONS", "TRACE"]);
    const fetchOriginal = window.fetch.bind(window);

    function lerCookie(nome) {
        const prefixo = nome + "=";
        const partes = document.cookie ? document.cookie.split(";") : [];

        for (const parte of partes) {
            const cookie = parte.trim();
            if (cookie.startsWith(prefixo)) {
                return decodeURIComponent(cookie.substring(prefixo.length));
            }
        }
        return null;
    }

    window.fetch = function (input, init = {}) {
        const opcoes = { ...init };
        const metodo = (opcoes.method || (input instanceof Request ? input.method : "GET"))
            .toUpperCase();

        // A aplicação usa sessões/cookies da mesma origem.
        if (!opcoes.credentials) {
            opcoes.credentials = "same-origin";
        }

        if (!metodosSeguros.has(metodo)) {
            const token = lerCookie("XSRF-TOKEN");

            if (token) {
                const cabecalhos = new Headers(
                    opcoes.headers || (input instanceof Request ? input.headers : undefined)
                );
                cabecalhos.set("X-XSRF-TOKEN", token);
                opcoes.headers = cabecalhos;
            }
        }

        return fetchOriginal(input, opcoes);
    };
})();