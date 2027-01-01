package com.isptec.cadernetadigital.controller;

import com.isptec.cadernetadigital.entity.Ocorrencia;
import com.isptec.cadernetadigital.dto.RegistarOcorrenciaRequest;
import com.isptec.cadernetadigital.service.OcorrenciaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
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

    @PostMapping("/completa")
    public ResponseEntity<Ocorrencia> criarCompleta(
            @RequestBody RegistarOcorrenciaRequest pedido,
            Authentication authentication) {
        Ocorrencia criada = ocorrenciaService.criarCompleta(pedido, authentication.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(criada);
    }

    @PostMapping
    public ResponseEntity<Ocorrencia> criar(@RequestBody Ocorrencia ocorrencia,
                                            @RequestParam Long tipoOcorrenciaId,
                                            Authentication authentication) {
        Ocorrencia criada = ocorrenciaService.criar(ocorrencia, tipoOcorrenciaId, authentication.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(criada);
    }

    @PutMapping("/{id}")
    public Ocorrencia atualizar(@PathVariable Long id,
                                @RequestBody Ocorrencia dados,
                                @RequestParam(required = false) Long tipoOcorrenciaId,
                                Authentication authentication) {
        return ocorrenciaService.atualizar(id, dados, tipoOcorrenciaId, authentication.getName());
    }
}