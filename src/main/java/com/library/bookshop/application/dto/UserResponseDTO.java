package com.library.bookshop.application.dto;

import com.library.bookshop.domain.enums.UserRole;
import com.library.bookshop.domain.model.User;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.UUID;

public record UserResponseDTO(
        @Schema(description = "ID do usuário", example = "a1b2c3d4-e5f6-7890-a1b2-c3d4e5f67890")
    UUID id,
        @Schema(description = "Nome de usuário", example = "joao")
    String username,
        @Schema(description = "Nicel de acesso do usuário", example = "USER")
        UserRole role

) {
    public UserResponseDTO(User user) {
        this(user.getId(), user.getUsername(), user.getRole());
    }

}
