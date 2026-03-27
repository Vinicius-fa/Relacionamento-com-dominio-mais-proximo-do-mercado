package com.weg.mercado.service;

import com.weg.mercado.dto.request.CategoriaRequestDto;
import com.weg.mercado.dto.response.CategoriaResponseDto;
import com.weg.mercado.mapper.CategoriaMapper;
import com.weg.mercado.model.Categoria;
import com.weg.mercado.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

@Service
public class CategoriaService {

    private final CategoriaRepository repository;
    private final CategoriaMapper mapper;

    public CategoriaService(CategoriaRepository repository, CategoriaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public CategoriaResponseDto salvar(CategoriaRequestDto request) {
        Categoria categoria =  mapper.toEntity(request);
        return mapper.toResponse(repository.save(categoria));
    }

    public CategoriaResponseDto buscarPorId(Long id) {
        Categoria categoria = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria com o ID " + id + " não encontrado"));
        return mapper.toResponse(categoria);
    }

    public Categoria buscarEntidadePorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entidade com o ID " + " não encontado"));
    }
}
