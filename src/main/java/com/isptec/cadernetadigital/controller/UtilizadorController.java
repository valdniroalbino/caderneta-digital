package com.isptec.cadernetadigital.controller;

import com.isptec.cadernetadigital.entity.Utilizador;
import com.isptec.cadernetadigital.service.UtilizadorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/utilizadores")
public class UtilizadorController {

    private final UtilizadorService utilizadorService;

    public UtilizadorController(UtilizadorService utilizadorService) {
        this.utilizadorService = utilizadorService;
    }

    @GetMapping
    public List<Utilizador> listar() {
        return utilizadorService.listarTodos();
    }

    @PostMapping
    public ResponseEntity<?> criar(@RequestBody Utilizador utilizador, @RequestParam Long perfilId) {
        try {
            Utilizador criado = utilizadorService.criar(utilizador, perfilId);
            return ResponseEntity.status(HttpStatus.CREATED).body(criado);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }
}
