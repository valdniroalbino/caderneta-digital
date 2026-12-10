package com.isptec.cadernetadigital.controller;

import com.isptec.cadernetadigital.entity.OcorrenciaExterno;
import com.isptec.cadernetadigital.service.OcorrenciaExternoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ocorrencia-externos")
public class OcorrenciaExternoController {

    private final OcorrenciaExternoService ocorrenciaExternoService;

    public OcorrenciaExternoController(OcorrenciaExternoService ocorrenciaExternoService) {
        this.ocorrenciaExternoService = ocorrenciaExternoService;
    }

    @GetMapping
    public List<OcorrenciaExterno> listarTodos() {
        return ocorrenciaExternoService.listarTodos();
    }

    @PostMapping
    public ResponseEntity<OcorrenciaExterno> criar(@RequestBody OcorrenciaExterno externo,
                                                   @RequestParam Long ocorrenciaId) {
        OcorrenciaExterno criado = ocorrenciaExternoService.criar(externo, ocorrenciaId);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }
}
