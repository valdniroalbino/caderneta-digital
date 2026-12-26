package com.isptec.cadernetadigital.controller;

import com.isptec.cadernetadigital.dto.CriarUtilizadorRequest;
import com.isptec.cadernetadigital.entity.Utilizador;
import com.isptec.cadernetadigital.service.UtilizadorService;
import com.isptec.cadernetadigital.dto.UtilizadorResponsavelDTO;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/utilizadores")
public class UtilizadorController {

    private final UtilizadorService utilizadorService;

    public UtilizadorController(
            UtilizadorService utilizadorService) {
        this.utilizadorService = utilizadorService;
    }

    @GetMapping
    public List<Utilizador> listar() {
        return utilizadorService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Utilizador> buscarPorId(
            @PathVariable Long id) {

        try {
            return ResponseEntity.ok(
                    utilizadorService.buscarPorId(id)
            );

        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> criar(
            @RequestBody CriarUtilizadorRequest dados) {

        try {

            Utilizador criado = utilizadorService.criar(dados);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(criado);

        } catch (IllegalArgumentException ex) {

            return ResponseEntity.badRequest()
                    .body(ex.getMessage());
        }
    }

    @GetMapping("/responsaveis")
    public List<UtilizadorResponsavelDTO> listarResponsaveis() {
        return utilizadorService.listarResponsaveis();
    }

    @PatchMapping("/{id}/desativar")
    public ResponseEntity<?> desativar(@PathVariable Long id) {

        try {
            return ResponseEntity.ok(
                    utilizadorService.desativar(id)
            );

        } catch (IllegalStateException ex) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(ex.getMessage());

        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }
}
