package com.library.bookshop.domain.enums;

import com.library.bookshop.application.dto.UserRegisterDTO;
import com.library.bookshop.domain.model.User;

public enum UserRole {
    ADMIN("admin"),
    USER("user");

    private String role;

    UserRole(String role) {
        this.role = role;
    }

    public String getRole() {
        return  role;
    }

}
