package com.libraryapp.libraryapp.service;

import com.libraryapp.libraryapp.client.UserClient;
import com.libraryapp.libraryapp.dto.BookDto;
import com.libraryapp.libraryapp.dto.UserDto;
import com.libraryapp.libraryapp.exception.ResourceNotFoundException;
import com.libraryapp.libraryapp.model.Author;
import com.libraryapp.libraryapp.model.Book;
import com.libraryapp.libraryapp.repository.AuthorRepository;
import com.libraryapp.libraryapp.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final UserClient userClient;

    @Override
    @Transactional
    public BookDto create(BookDto dto, Long authorId, Long userId) {

        // USER CHECK
        UserDto user = userClient.getUserById(userId);
        if (user == null) {
            throw new ResourceNotFoundException("User not found: " + userId);
        }

        // AUTHOR CHECK
        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found: " + authorId));

        // CREATE
        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setYear(dto.getYear());
        book.setAuthor(author);
        book.setUserId(userId);

        return mapToDto(bookRepository.save(book));
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookDto> getAll() {
        return bookRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public BookDto getById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found: " + id));
        return mapToDto(book);
    }

    @Override
    @Transactional
    public BookDto update(Long id, BookDto dto) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found: " + id));

        book.setTitle(dto.getTitle());
        book.setYear(dto.getYear());

        return mapToDto(bookRepository.save(book));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new ResourceNotFoundException("Book not found: " + id);
        }
        bookRepository.deleteById(id);
    }

    // Mapper
    private BookDto mapToDto(Book book) {
        BookDto dto = new BookDto();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setYear(book.getYear());

        // Author məlumatı ← əvvəl yox idi!
        if (book.getAuthor() != null) {
            dto.setAuthorId(book.getAuthor().getId());
            dto.setAuthorName(book.getAuthor().getName());
        }

        return dto;
    }
}