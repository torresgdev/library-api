package com.library.bookshop.infrastructure.controller;


import com.library.bookshop.application.dto.AuthenticationDTO;
import com.library.bookshop.application.dto.LoginResponseDTO;
import com.library.bookshop.application.dto.UserRegisterDTO;
import com.library.bookshop.application.dto.UserResponseDTO;
import com.library.bookshop.application.service.AuthenticationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthenticationService authService;

    public AuthController(AuthenticationService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(@RequestBody @Valid UserRegisterDTO registerDTO) {
        UserResponseDTO userResponseDTO = authService.registerNewUser(registerDTO);
        return new ResponseEntity<>(userResponseDTO, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody @Valid AuthenticationDTO authDTO) {
        LoginResponseDTO loginResponseDTO = authService.login(authDTO);
        return ResponseEntity.ok(loginResponseDTO);
    }
}
