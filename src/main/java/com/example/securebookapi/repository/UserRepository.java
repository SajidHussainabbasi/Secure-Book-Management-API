package com.example.securebookapi.repository;

import com.example.securebookapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);

    // Add these for email support
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}


