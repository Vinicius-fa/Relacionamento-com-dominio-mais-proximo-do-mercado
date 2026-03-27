package com.weg.mercado.mapper;

import com.weg.mercado.dto.request.ProdutoRequestDto;
import com.weg.mercado.dto.response.ProdutoResponseDto;
import com.weg.mercado.model.Produto;
import jakarta.persistence.Column;
import org.springframework.stereotype.Component;

@Component
public class ProdutoMapper {

    public ProdutoResponseDto toResponse(Produto produto) {
        return new ProdutoResponseDto(
                produto.getId(),
                produto.getNome(),
                produto.getValor(),
                produto.getCategoria().getNome());
    }
}
