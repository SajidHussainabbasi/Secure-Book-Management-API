package com.example.securebookapi.controller;

import com.example.securebookapi.dto.AuthResponseDTO;
import com.example.securebookapi.dto.LoginRequestDTO;
import com.example.securebookapi.dto.RegisterRequestDTO;
import com.example.securebookapi.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // ------------------------------
    // Register new user
    // ------------------------------
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequestDTO registerRequest) {
        authService.register(registerRequest);
        return ResponseEntity.ok("User registered successfully");
    }

    // ------------------------------
    // Login user
    // ------------------------------
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody LoginRequestDTO loginRequest) {
        AuthResponseDTO response = authService.login(loginRequest);
        return ResponseEntity.ok(response);
    }
}
