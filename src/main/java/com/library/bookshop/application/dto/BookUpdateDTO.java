package com.library.bookshop.application.dto;

import jakarta.validation.constraints.Size;

import java.util.Optional;

public record BookUpdateDTO(
        @Size(min = 3, max = 50, message = "O nome deve ter entre 3 e 50 caracteres.")
        Optional<String> name,
        @Size(min = 3, max = 255, message = "O nome deve ter entre 3 e 255 caracteres.")
        Optional<String> description,
        @Size(min = 3, max = 20, message = "O nome deve ter entre 3 e 50 caracteres.")
        Optional<String> category

) {}
