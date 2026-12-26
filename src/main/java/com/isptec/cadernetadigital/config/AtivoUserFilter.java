package com.isptec.cadernetadigital.config;

import com.isptec.cadernetadigital.repository.UtilizadorRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class AtivoUserFilter extends OncePerRequestFilter {

    private final UtilizadorRepository utilizadorRepository;

    public AtivoUserFilter(UtilizadorRepository utilizadorRepository) {
        this.utilizadorRepository = utilizadorRepository;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getServletPath();
        return path.equals("/")
                || path.equals("/login.html")
                || path.equals("/login")
                || path.equals("/favicon.ico")
                || path.equals("/error")
                || path.startsWith("/css/")
                || path.startsWith("/js/");
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && auth.getName() != null
                && !"anonymousUser".equals(auth.getPrincipal())) {

            boolean ativo = utilizadorRepository.findByEmail(auth.getName())
                    .map(u -> Boolean.TRUE.equals(u.getAtivo()))
                    .orElse(false);

            if (!ativo) {
                SecurityContextHolder.clearContext();
                HttpSession session = request.getSession(false);
                if (session != null) {
                    session.invalidate();
                }
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json");
                response.getWriter().write("{\"message\":\"Conta inativa ou revogada.\"}");
                return;
            }
        }

        filterChain.doFilter(request, response);
    }
}
