package com.example.securebookapi.service;

import com.example.securebookapi.model.User;
import com.example.securebookapi.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Find by username (login with username)
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    // Find by email (login with email)
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    // Find by id (optional, used internally)
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    // Save a new user (used for registration)
    public User save(User user) {
        return userRepository.save(user);
    }
}
