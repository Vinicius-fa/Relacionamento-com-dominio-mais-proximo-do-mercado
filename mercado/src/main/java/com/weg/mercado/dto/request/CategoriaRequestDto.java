package com.weg.mercado.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

public record CategoriaRequestDto (
        @NotBlank(message = "Categoria precisa de um nome")String nome
) {}
