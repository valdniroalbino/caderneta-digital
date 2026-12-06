package com.isptec.cadernetadigital.controller;

import com.isptec.cadernetadigital.entity.Medida;
import com.isptec.cadernetadigital.service.MedidaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medidas")
public class MedidaController {

    private final MedidaService medidaService;

    public MedidaController(MedidaService medidaService) {
        this.medidaService = medidaService;
    }

    @GetMapping
    public List<Medida> listar() {
        return medidaService.listarTodas();
    }

    @PostMapping
    public ResponseEntity<?> criar(@RequestBody Medida medida,
                                   @RequestParam Long ocorrenciaId,
                                   @RequestParam Long alunoId,
                                   @RequestParam Long tipoMedidaId,
                                   @RequestParam Long responsavelId) {
        try {
            Medida criada = medidaService.criar(medida, ocorrenciaId, alunoId, tipoMedidaId, responsavelId);
            return ResponseEntity.status(HttpStatus.CREATED).body(criada);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<?> atualizarEstado(@PathVariable Long id,
                                             @RequestParam String estado,
                                             @RequestParam(required = false) String observacoes,
                                             @RequestParam(required = false) Long alteradoPorId) {
        try {
            Medida atualizada = medidaService.atualizarEstado(id, estado, observacoes, alteradoPorId);
            return ResponseEntity.ok(atualizada);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }
}
