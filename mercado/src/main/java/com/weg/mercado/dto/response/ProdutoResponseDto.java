package com.weg.mercado.dto.response;

public record ProdutoResponseDto (

        long id,
        String nome,
        double valor,
        String categoriaNome
) {}
