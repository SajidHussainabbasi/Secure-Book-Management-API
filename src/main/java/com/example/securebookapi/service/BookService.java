package com.example.securebookapi.service;

import com.example.securebookapi.dto.BookDTO;
import com.example.securebookapi.model.Book;
import com.example.securebookapi.model.User;
import com.example.securebookapi.repository.BookRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Create book
    public BookDTO createBook(BookDTO bookDTO, User user) {
        Book book = new Book();
        book.setTitle(bookDTO.getTitle());
        book.setAuthor(bookDTO.getAuthor());
        book.setPublishedYear(bookDTO.getPublishedYear());
        book.setUser(user);

        Book savedBook = bookRepository.save(book);
        return mapToDTO(savedBook);
    }

    // Get all books for user
    public List<BookDTO> getAllBooks(User user) {
        List<Book> books = bookRepository.findByUser(user);
        return books.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    // Get a single book by id for user
    public BookDTO getBookById(Long id, User user) {
        Book book = bookRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new RuntimeException("Book not found"));
        return mapToDTO(book);
    }

    // Update book
    public BookDTO updateBook(Long id, BookDTO bookDTO, User user) {
        Book book = bookRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        book.setTitle(bookDTO.getTitle());
        book.setAuthor(bookDTO.getAuthor());
        book.setPublishedYear(bookDTO.getPublishedYear());

        Book updatedBook = bookRepository.save(book);
        return mapToDTO(updatedBook);
    }

    // Delete book
    public void deleteBook(Long id, User user) {
        Book book = bookRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new RuntimeException("Book not found"));
        bookRepository.delete(book);
    }

    // Helper: Map Book entity to DTO
    private BookDTO mapToDTO(Book book) {
        BookDTO dto = new BookDTO();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setPublishedYear(book.getPublishedYear());
        return dto;
    }
}

