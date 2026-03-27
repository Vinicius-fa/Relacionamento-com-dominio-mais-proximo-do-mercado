package com.weg.mercado.controller;

import com.weg.mercado.dto.request.ProdutoRequestDto;
import com.weg.mercado.dto.response.ProdutoResponseDto;
import com.weg.mercado.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ProdutoResponseDto> salvar(@RequestBody @Valid ProdutoRequestDto request){
        return ResponseEntity.status(201).body(service.salvar(request));
    }

    @GetMapping
    public ResponseEntity<List<ProdutoResponseDto>> listar(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) Long categoriaId,
            @RequestParam(required = false) String nomeCategoria) {

        if (nome != null) {
            return ResponseEntity.ok(service.buscarPorNome(nome));
        }

        if (categoriaId != null) {
            return ResponseEntity.ok(service.buscarPorCategoriaId(categoriaId));
        }

        if (nomeCategoria != null) {
            return ResponseEntity.ok(service.buscarPorNomeCategoria(nomeCategoria));
        }
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponseDto> buscarPorId(@PathVariable Long id,
                                                          @RequestParam(required = false) String nome) {
        if (nome != null) {
            return ResponseEntity.ok(service.buscarPorIdENome(id, nome));
        }
        return ResponseEntity.notFound().build();
    }
}