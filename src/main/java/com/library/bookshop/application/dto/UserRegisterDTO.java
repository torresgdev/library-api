package com.library.bookshop.application.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "DTO para registro de um novo Usuário")
public record UserRegisterDTO(

        @Schema(description = "Nome do usuário", example = "joão")
        @NotBlank(message = "Nome de usuário obrigatório")
        String username,

        @Schema(description = "senha", example = "1234")
        @NotBlank(message = "Senha obrigatória")
        @Size(min = 4, message = "Senha tem que ter pelo menos 4 caracteres")
        String password

){}


