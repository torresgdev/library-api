package com.library.bookshop.domain.enums;

import com.library.bookshop.application.dto.UserRegisterDTO;
import com.library.bookshop.domain.model.User;
import lombok.Getter;

@Getter
public enum UserRole {
    ADMIN("ADMIN"),
    USER("USER");

    private final String role;

    UserRole(String role) {
        this.role = role;
    }

}
