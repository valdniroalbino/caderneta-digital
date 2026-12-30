package com.isptec.cadernetadigital.controller;

import com.isptec.cadernetadigital.entity.Turma;
import com.isptec.cadernetadigital.service.TurmaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/turmas")
public class TurmaController {

    private final TurmaService turmaService;

    public TurmaController(TurmaService turmaService) {
        this.turmaService = turmaService;
    }

    @GetMapping
    public List<Turma> listar() {
        return turmaService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Turma> buscarPorId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(turmaService.buscarPorId(id));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Turma> criar(@RequestBody Turma turma) {
        Turma guardada = turmaService.criar(turma);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardada);
    }

        @PutMapping("/{id}")
    public Turma atualizar(@PathVariable Long id, @RequestBody Turma dados) {
        return turmaService.atualizar(id, dados);
    }

    @PatchMapping("/{id}/estado")
    public Turma alterarEstado(@PathVariable Long id, @RequestParam boolean ativa) {
        return turmaService.alterarEstado(id, ativa);
    }
}
