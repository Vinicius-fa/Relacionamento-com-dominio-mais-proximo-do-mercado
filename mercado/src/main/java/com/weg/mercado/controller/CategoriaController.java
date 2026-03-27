package com.weg.mercado.controller;

import com.weg.mercado.dto.request.CategoriaRequestDto;
import com.weg.mercado.dto.response.CategoriaResponseDto;
import com.weg.mercado.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService service;

    public CategoriaController(CategoriaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CategoriaResponseDto> salvar(@RequestBody @Valid CategoriaRequestDto request) {
        return ResponseEntity.status(201).body(service.salvar(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }
}
