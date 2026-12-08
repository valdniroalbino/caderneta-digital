package com.isptec.cadernetadigital.controller;

import com.isptec.cadernetadigital.entity.Ocorrencia;
import com.isptec.cadernetadigital.service.OcorrenciaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ocorrencias")
public class OcorrenciaController {

    private final OcorrenciaService ocorrenciaService;

    public OcorrenciaController(OcorrenciaService ocorrenciaService) {
        this.ocorrenciaService = ocorrenciaService;
    }

    @GetMapping
    public List<Ocorrencia> listarTodas() {
        return ocorrenciaService.listarTodas();
    }

    @GetMapping("/{id}")
    public Ocorrencia buscarPorId(@PathVariable Long id) {
        return ocorrenciaService.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<Ocorrencia> criar(@RequestBody Ocorrencia ocorrencia,
                                            @RequestParam Long tipoOcorrenciaId,
                                            @RequestParam(required = false) Long registadoPorId) {
        Ocorrencia criada = ocorrenciaService.criar(ocorrencia, tipoOcorrenciaId, registadoPorId);
        return ResponseEntity.status(HttpStatus.CREATED).body(criada);
    }

    @PutMapping("/{id}")
    public Ocorrencia atualizar(@PathVariable Long id,
                                @RequestBody Ocorrencia dados,
                                @RequestParam(required = false) Long tipoOcorrenciaId,
                                @RequestParam(required = false) Long alteradoPorId) {
        return ocorrenciaService.atualizar(id, dados, tipoOcorrenciaId, alteradoPorId);
    }
}
