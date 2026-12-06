package com.isptec.cadernetadigital.controller;

import com.isptec.cadernetadigital.entity.OcorrenciaAluno;
import com.isptec.cadernetadigital.service.OcorrenciaAlunoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ocorrencia-alunos")
public class OcorrenciaAlunoController {

    private final OcorrenciaAlunoService service;

    public OcorrenciaAlunoController(OcorrenciaAlunoService service) {
        this.service = service;
    }

    @GetMapping
    public List<OcorrenciaAluno> listar() {
        return service.listarTodos();
    }

    @PostMapping
    public ResponseEntity<?> associar(@RequestParam Long ocorrenciaId,
                                      @RequestParam Long alunoId,
                                      @RequestParam String papel) {
        try {
            OcorrenciaAluno criado = service.associar(ocorrenciaId, alunoId, papel);
            return ResponseEntity.status(HttpStatus.CREATED).body(criado);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }
}
