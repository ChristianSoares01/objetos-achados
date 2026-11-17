package com.example.objetosachados.controller;

import com.example.objetosachados.record.ObjetoAchadoRequest;
import com.example.objetosachados.record.ObjetoAchadoResponse;
import com.example.objetosachados.service.ObjetoAchadoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/objetos-achados")
public class ObjetoAchadoController {

    private final ObjetoAchadoService service;

    public ObjetoAchadoController(ObjetoAchadoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ObjetoAchadoResponse> cadastrar(@Valid @RequestBody ObjetoAchadoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.cadastrar(request));
    }

    @GetMapping
    public ResponseEntity<List<ObjetoAchadoResponse>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ObjetoAchadoResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ObjetoAchadoResponse> atualizar(@PathVariable Long id,
                                                          @Valid @RequestBody ObjetoAchadoRequest request) {
        return ResponseEntity.ok(service.atualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}