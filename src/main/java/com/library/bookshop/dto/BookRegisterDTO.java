package com.library.bookshop.dto;

import jakarta.validation.constraints.NotBlank;



public record BookRegisterDTO(
        @NotBlank(message = "Nome do livro é obrigatório")
         String name,

        @NotBlank(message = "Descrição do livro é obrigatória")
         String description,

        @NotBlank(message = "Categoria do livro é obrigatória")
        String category
) {}
