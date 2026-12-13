package com.isptec.cadernetadigital.config;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.session.InvalidSessionStrategy;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                .sessionFixation(fixation -> fixation.migrateSession())
                .invalidSessionStrategy((request, response) -> {
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    response.setContentType("application/json");
                    response.setCharacterEncoding("UTF-8");
                    response.getWriter().write(
                        "{\"message\":\"Sessão expirada. Inicie sessão novamente.\"}"
                    );
                })
                .maximumSessions(1)
                .maxSessionsPreventsLogin(false)
            )

            .authorizeHttpRequests(auth -> auth

                // Recursos necessários para apresentar a página de login
                .requestMatchers(
                    "/",
                    "/login.html",
                    "/js/**",
                    "/css/**",
                    "/favicon.ico",
                    "/error"
                ).permitAll()

                // Login e sessão
                .requestMatchers("/login").permitAll()
                .requestMatchers("/api/auth/me").authenticated()

                // Responsáveis: qualquer utilizador autenticado
                .requestMatchers(
                    HttpMethod.GET,
                    "/api/utilizadores/responsaveis"
                ).authenticated()

                // O administrador não pode consultar nem gerir
                // ocorrências e medidas
                .requestMatchers(
                    "/api/ocorrencias/**",
                    "/api/ocorrencia-alunos/**",
                    "/api/ocorrencia-externos/**",
                    "/api/medidas/**"
                ).access((authentication, context) ->
                    new org.springframework.security.authorization
                        .AuthorizationDecision(
                            authentication.get().isAuthenticated()
                            &&
                            authentication.get().getAuthorities().stream()
                                .noneMatch(authority ->
                                    authority.getAuthority()
                                        .equals("ROLE_ADMINISTRADOR")
                                )
                        )
                )

                // Gestão de utilizadores e perfis só para administrador
                .requestMatchers(
                    "/api/utilizadores/**",
                    "/api/perfis/**",
                    "/utilizadores.html"
                ).hasRole("ADMINISTRADOR")

                .requestMatchers(
                     "/medidas.html",
                     "/ocorrencia-form.html"
                ).access((authentication, context) ->
                    new org.springframework.security.authorization.AuthorizationDecision(
                        authentication.get().isAuthenticated()
                        &&
                        authentication.get().getAuthorities().stream()
                            .noneMatch(authority ->
                                authority.getAuthority().equals("ROLE_ADMINISTRADOR")
                            )
                    )
                )
                // Restantes recursos necessitam de sessão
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
                .deleteCookies("JSESSIONID")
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