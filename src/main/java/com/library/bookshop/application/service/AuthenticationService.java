package com.library.bookshop.application.service;

import com.library.bookshop.application.dto.AuthenticationDTO;
import com.library.bookshop.application.dto.LoginResponseDTO;
import com.library.bookshop.application.dto.UserRegisterDTO;
import com.library.bookshop.application.dto.UserResponseDTO;
import com.library.bookshop.domain.enums.UserRole;
import com.library.bookshop.domain.exception.UserAlreadyExistsException;
import com.library.bookshop.domain.model.User;
import com.library.bookshop.infrastructure.persistance.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.library.bookshop.application.service.TokenService;

@Service
public class AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    public AuthenticationService(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager
    , TokenService tokenService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    public UserResponseDTO registerNewUser(UserRegisterDTO registerDTO) {
        if (userRepository.existsByUsername(registerDTO.username())) {
            throw new UserAlreadyExistsException("Usuário com esse username já existe");
        }
        String encrypted = passwordEncoder.encode(registerDTO.password());

        User newUser = new User(
                registerDTO.username(),
                encrypted,
                UserRole.ADMIN
        );

        User savedUser = userRepository.save(newUser);

        return new UserResponseDTO(savedUser);
    }

    public LoginResponseDTO login(AuthenticationDTO data) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(data.username(), data.password());
        var auth = this.authenticationManager.authenticate(usernamePassword);
        var user = (User) auth.getPrincipal();
        var token = tokenService.generateToken(user);

        return new LoginResponseDTO(token);
    }


}
