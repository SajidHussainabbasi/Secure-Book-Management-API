package com.example.securebookapi.repository;

import com.example.securebookapi.model.Book;
import com.example.securebookapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {

    // Get all books for a specific user
    List<Book> findByUser(User user);

    // Ensure a user can only access their own books
    Optional<Book> findByIdAndUser(Long id, User user);
}
