package com.libraryapp.libraryapp.controller;


import com.libraryapp.libraryapp.dto.BookDto;
import com.libraryapp.libraryapp.model.Author;
import com.libraryapp.libraryapp.model.Book;
import com.libraryapp.libraryapp.repository.BookRepository;
import com.libraryapp.libraryapp.service.BookService;
import com.libraryapp.libraryapp.service.BookServiceImpl;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @PreAuthorize("hasAuthority('BOOK_READ')")
    @GetMapping
    public List<BookDto> getAllBooks() {
        return bookService.getAll();
    }

    @PreAuthorize("hasAuthority('BOOK_READ')")
    @GetMapping("/{id}")
    public BookDto getBookById(@PathVariable Long id) {
        return bookService.getById(id);
    }

    @PreAuthorize("hasAuthority('BOOK_UPDATE')")
    @PutMapping("/{id}")
    public BookDto updateBook(@PathVariable Long id, @RequestBody BookDto dto) {
        return bookService.update(id, dto);
    }

    @PreAuthorize("hasAuthority('BOOK_CREATE')")
    @PostMapping
    public ResponseEntity<BookDto> create(
            @RequestBody BookDto dto,
            @RequestParam Long authorId,
            HttpServletRequest request
    ) {
        Long userId = (Long) request.getAttribute("userId"); // ✅ artıq gəlir
        return ResponseEntity.ok(bookService.create(dto, authorId, userId));
    }

    @PreAuthorize("hasAuthority('BOOK_DELETE')")
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.delete(id);
        return "Book deleted successfully";
    }
}