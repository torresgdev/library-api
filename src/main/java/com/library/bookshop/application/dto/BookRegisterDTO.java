package com.library.bookshop.application.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "DTO para registro de um novo livro")
public record BookRegisterDTO(
        @Schema(description = "Título do livro", example = "O Senhor dos Anéis")
        @NotBlank(message = "Nome do livro é obrigatório")
         String name,

        @Schema(description = "Descrição detalhada do livro", example = "Uma aventura épica de fantasia")
        @NotBlank(message = "Descrição do livro é obrigatória")
         String description,

        @Schema(description = "Categoria do livro", example = "Fantasia")
        @NotBlank(message = "Categoria do livro é obrigatória")
        String category
) {}
