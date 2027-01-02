package com.isptec.cadernetadigital.config;

import com.isptec.cadernetadigital.security.CsrfCookieFilter;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfFilter;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        CookieCsrfTokenRepository csrfRepository =
                CookieCsrfTokenRepository.withHttpOnlyFalse();

        http
            .csrf(csrf -> csrf
                .csrfTokenRepository(csrfRepository)
                // O JavaScript lê o cookie XSRF-TOKEN e envia o valor
                // no cabeçalho X-XSRF-TOKEN.
                .csrfTokenRequestHandler(new CsrfTokenRequestAttributeHandler())
            )
            .addFilterAfter(new CsrfCookieFilter(), CsrfFilter.class)

            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                .sessionFixation(fixation -> fixation.migrateSession())
                .maximumSessions(1)
                .maxSessionsPreventsLogin(false)
            )

                        // Sem permissão: a API responde 403 em JSON; as páginas voltam ao menu com aviso
            .exceptionHandling(excecoes -> excecoes
                .accessDeniedHandler((request, response, accessDeniedException) -> {
                    if (request.getRequestURI().startsWith("/api/")) {
                        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                        response.setContentType("application/json");
                        response.setCharacterEncoding("UTF-8");
                        response.getWriter().write("{\"message\":\"Não tem permissão para esta operação.\"}");
                    } else {
                        response.sendRedirect("/menu.html?semPermissao");
                    }
                })
            )

            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/", "/login.html", "/js/**", "/css/**",
                    "/favicon.ico", "/error"
                ).permitAll()

                .requestMatchers("/login").permitAll()
                .requestMatchers("/api/auth/me").authenticated()

                .requestMatchers(HttpMethod.GET, "/api/utilizadores/responsaveis")
                    .authenticated()

                // Administrador não consulta nem gere ocorrências/medidas.
                .requestMatchers(
                    "/api/ocorrencias/**",
                    "/api/ocorrencia-alunos/**",
                    "/api/ocorrencia-externos/**",
                    "/api/medidas/**",
                    "/api/alunos/*/historico"
                ).access((authentication, context) ->
                    new org.springframework.security.authorization.AuthorizationDecision(
                        authentication.get().isAuthenticated()
                        && authentication.get().getAuthorities().stream()
                            .noneMatch(a -> a.getAuthority().equals("ROLE_ADMINISTRADOR"))
                    )
                )

                .requestMatchers(
                    "/api/alunos/**",
                    "/api/turmas/**"
                ).access((authentication, context) ->
                    new org.springframework.security.authorization.AuthorizationDecision(
                        authentication.get().isAuthenticated()
                        && authentication.get().getAuthorities().stream()
                            .noneMatch(a -> a.getAuthority().equals("ROLE_ADMINISTRADOR"))
                    )
                )

                .requestMatchers(
                    "/alunos.html",
                    "/aluno-form.html",
                    "/turmas.html"
                ).access((authentication, context) ->
                    new org.springframework.security.authorization.AuthorizationDecision(
                        authentication.get().isAuthenticated()
                        && authentication.get().getAuthorities().stream()
                            .noneMatch(a -> a.getAuthority().equals("ROLE_ADMINISTRADOR"))
                    )
                )
                .requestMatchers(
                    "/api/utilizadores/**",
                    "/api/perfis/**",
                    "/utilizadores.html"
                ).hasRole("ADMINISTRADOR")

                .requestMatchers(
                    "/medidas.html",
                    "/ocorrencia-form.html",
                    "/ocorrencias.html",
                    "/historico.html"
                ).access((authentication, context) ->
                    new org.springframework.security.authorization.AuthorizationDecision(
                        authentication.get().isAuthenticated()
                        && authentication.get().getAuthorities().stream()
                            .noneMatch(a -> a.getAuthority().equals("ROLE_ADMINISTRADOR"))
                    )
                )

                .anyRequest().authenticated()
            )

            .formLogin(form -> form
                .loginPage("/login.html")
                .loginProcessingUrl("/login")
                .usernameParameter("email")
                .passwordParameter("password")
                .successHandler((request, response, authentication) -> {
                    response.setStatus(HttpServletResponse.SC_OK);
                    response.setContentType("application/json");
                    response.getWriter().write(
                        "{\"message\":\"Autenticação efetuada com sucesso.\"}"
                    );
                })
                .failureHandler((request, response, exception) -> {
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    response.setContentType("application/json");
                    response.getWriter().write(
                        "{\"message\":\"Email ou palavra-passe inválidos.\"}"
                    );
                })
                .permitAll()
            )

            .logout(logout -> logout
                .logoutUrl("/api/auth/logout")
                .invalidateHttpSession(true)
                .clearAuthentication(true)
                .deleteCookies("JSESSIONID", "XSRF-TOKEN")
                .logoutSuccessHandler((request, response, authentication) -> {
                    response.setStatus(HttpServletResponse.SC_OK);
                    response.setContentType("application/json");
                    response.getWriter().write(
                        "{\"message\":\"Sessão terminada com sucesso.\"}"
                    );
                })
            );

        return http.build();
    }
}