package com.example.securebookapi.service;

import com.example.securebookapi.dto.AuthResponseDTO;
import com.example.securebookapi.dto.LoginRequestDTO;
import com.example.securebookapi.dto.RegisterRequestDTO;
import com.example.securebookapi.model.User;
import com.example.securebookapi.model.User.Role;
import com.example.securebookapi.repository.UserRepository;
import com.example.securebookapi.security.JwtUtils;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Transactional
public class AuthService {

    private final UserRepository userRepository;
    private final JwtUtils jwtUtils;
    private final BCryptPasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, JwtUtils jwtUtils) {
        this.userRepository = userRepository;
        this.jwtUtils = jwtUtils;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    // ------------------------------
    // User Registration
    // ------------------------------
    public void register(RegisterRequestDTO registerRequest) {
        if (userRepository.existsByUsername(registerRequest.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        if (registerRequest.getEmail() != null && userRepository.existsByEmail(registerRequest.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setEmail(registerRequest.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        user.setRole(Role.USER); // Assign default role
        userRepository.save(user);
    }

    // ------------------------------
    // User Login
    // ------------------------------
    public AuthResponseDTO login(LoginRequestDTO loginRequest) {
        Optional<User> userOptional = userRepository.findByUsername(loginRequest.getUsername());
        if (userOptional.isEmpty()) {
            throw new RuntimeException("Invalid username or password");
        }

        User user = userOptional.get();
        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid username or password");
        }

        // Generate JWT token using username
        String token = jwtUtils.generateToken(user.getUsername());
        return new AuthResponseDTO(token);
    }
}
