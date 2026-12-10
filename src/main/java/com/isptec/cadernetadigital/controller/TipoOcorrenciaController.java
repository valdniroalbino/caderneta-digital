package com.isptec.cadernetadigital.controller;

import com.isptec.cadernetadigital.entity.TipoOcorrencia;
import com.isptec.cadernetadigital.service.TipoOcorrenciaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tipos-ocorrencia")
public class TipoOcorrenciaController {

    private final TipoOcorrenciaService service;

    public TipoOcorrenciaController(TipoOcorrenciaService service) {
        this.service = service;
    }

    @GetMapping
    public List<TipoOcorrencia> listar() {
        return service.listarTodos();
    }

    @PostMapping
    public ResponseEntity<TipoOcorrencia> criar(@RequestBody TipoOcorrencia tipo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(tipo));
    }
}
