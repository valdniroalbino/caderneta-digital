package com.isptec.cadernetadigital.controller;

import com.isptec.cadernetadigital.entity.TipoMedida;
import com.isptec.cadernetadigital.service.TipoMedidaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tipos-medida")
public class TipoMedidaController {

    private final TipoMedidaService service;

    public TipoMedidaController(TipoMedidaService service) {
        this.service = service;
    }

    @GetMapping
    public List<TipoMedida> listar() {
        return service.listarTodos();
    }

    @PostMapping
    public ResponseEntity<TipoMedida> criar(@RequestBody TipoMedida tipo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(tipo));
    }
}
