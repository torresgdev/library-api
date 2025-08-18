package com.library.bookshop.application.service;

import com.library.bookshop.application.dto.UserRegisterDTO;
import com.library.bookshop.application.dto.UserResponseDTO;
import com.library.bookshop.domain.enums.UserRole;
import com.library.bookshop.domain.model.User;
import com.library.bookshop.infrastructure.persistance.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthenticationService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponseDTO registerNewUser(UserRegisterDTO registerDTO) {
        if (userRepository.)
    }

}
