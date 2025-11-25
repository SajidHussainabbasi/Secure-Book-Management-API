package com.example.securebookapi.controller;

import com.example.securebookapi.dto.BookDTO;
import com.example.securebookapi.model.User;
import com.example.securebookapi.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // ------------------------------
    // Create a new book
    // ------------------------------
    @PostMapping
    public ResponseEntity<BookDTO> createBook(@RequestBody BookDTO bookDTO,
                                              @AuthenticationPrincipal User user) {
        BookDTO createdBook = bookService.createBook(bookDTO, user);
        return ResponseEntity.ok(createdBook);
    }

    // ------------------------------
    // Get all books for current user
    // ------------------------------
    @GetMapping
    public ResponseEntity<List<BookDTO>> getAllBooks(@AuthenticationPrincipal User user) {
        List<BookDTO> books = bookService.getAllBooks(user);
        return ResponseEntity.ok(books);
    }

    // ------------------------------
    // Get a single book by id
    // ------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<BookDTO> getBookById(@PathVariable Long id,
                                               @AuthenticationPrincipal User user) {
        BookDTO book = bookService.getBookById(id, user);
        return ResponseEntity.ok(book);
    }

    // ------------------------------
    // Update a book
    // ------------------------------
    @PutMapping("/{id}")
    public ResponseEntity<BookDTO> updateBook(@PathVariable Long id,
                                              @RequestBody BookDTO bookDTO,
                                              @AuthenticationPrincipal User user) {
        BookDTO updatedBook = bookService.updateBook(id, bookDTO, user);
        return ResponseEntity.ok(updatedBook);
    }

    // ------------------------------
    // Delete a book
    // ------------------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable Long id,
                                             @AuthenticationPrincipal User user) {
        bookService.deleteBook(id, user);
        return ResponseEntity.ok("Book deleted successfully");
    }
}
