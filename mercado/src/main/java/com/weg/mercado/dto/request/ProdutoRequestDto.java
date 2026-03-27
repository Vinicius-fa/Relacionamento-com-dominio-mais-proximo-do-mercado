package com.weg.mercado.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ProdutoRequestDto (

        @NotBlank(message = "O nome é obrigatório")String nome,
        @NotNull(message = "Um preço é obrigatorio") @Positive(message = "O preço tem que ser positivo") double valor,
        @NotNull(message = "Categoria é obrigatoria") Long categoriaId
) {}
