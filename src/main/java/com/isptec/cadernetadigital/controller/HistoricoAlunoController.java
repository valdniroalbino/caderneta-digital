package com.isptec.cadernetadigital.controller;

import com.isptec.cadernetadigital.dto.HistoricoAlunoDTO;
import com.isptec.cadernetadigital.service.HistoricoAlunoService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/alunos")
public class HistoricoAlunoController {

    private final HistoricoAlunoService historicoAlunoService;

    public HistoricoAlunoController(
            HistoricoAlunoService historicoAlunoService) {

        this.historicoAlunoService = historicoAlunoService;
    }

    @GetMapping("/{id}/historico")
    public ResponseEntity<?> consultarHistorico(
            @PathVariable Long id) {

        try {

            HistoricoAlunoDTO historico =
                    historicoAlunoService.consultarHistorico(id);

            return ResponseEntity.ok(historico);

        } catch (IllegalArgumentException ex) {

            return ResponseEntity.notFound().build();
        }
    }
}