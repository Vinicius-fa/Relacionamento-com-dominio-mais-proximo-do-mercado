package com.weg.mercado.mapper;

import com.weg.mercado.dto.request.CategoriaRequestDto;
import com.weg.mercado.dto.response.CategoriaResponseDto;
import com.weg.mercado.model.Categoria;
import org.springframework.stereotype.Component;

@Component
public class CategoriaMapper {

    public Categoria toEntity(CategoriaRequestDto request) {
        Categoria categoria = new Categoria();
        categoria.setNome(request.nome());
        return categoria;
    }

    public CategoriaResponseDto toResponse(Categoria categoria) {
        return new CategoriaResponseDto(
                categoria.getId(),
                categoria.getNome());
    }
}
