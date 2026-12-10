package com.isptec.cadernetadigital.controller;

import com.isptec.cadernetadigital.entity.Perfil;
import com.isptec.cadernetadigital.service.PerfilService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/perfis")
public class PerfilController {

    private final PerfilService perfilService;

    public PerfilController(PerfilService perfilService) {
        this.perfilService = perfilService;
    }

    @GetMapping
    public List<Perfil> listar() {
        return perfilService.listarTodos();
    }

    @PostMapping
    public ResponseEntity<Perfil> criar(@RequestBody Perfil perfil) {
        return ResponseEntity.status(HttpStatus.CREATED).body(perfilService.criar(perfil));
    }
}
