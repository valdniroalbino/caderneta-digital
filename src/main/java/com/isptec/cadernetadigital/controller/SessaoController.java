package com.isptec.cadernetadigital.controller;

import com.isptec.cadernetadigital.entity.Utilizador;
import com.isptec.cadernetadigital.repository.UtilizadorRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class SessaoController {

    private final UtilizadorRepository utilizadorRepository;

    public SessaoController(
            UtilizadorRepository utilizadorRepository) {
        this.utilizadorRepository = utilizadorRepository;
    }

    @GetMapping("/me")
    public ResponseEntity<?> utilizadorAtual(
            Authentication authentication) {

        Utilizador utilizador = utilizadorRepository
                .findByEmail(authentication.getName())
                .orElseThrow();

        return ResponseEntity.ok(
            Map.of(
                "id", utilizador.getId(),
                "nome", utilizador.getNome(),
                "email", utilizador.getEmail(),
                "perfil", utilizador.getPerfil().getNome(),
                "ativo", utilizador.getAtivo()
            )
        );
    }
}