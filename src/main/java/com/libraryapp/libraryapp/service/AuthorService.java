package com.libraryapp.libraryapp.service;

import com.libraryapp.libraryapp.dto.AuthorDto;
import com.libraryapp.libraryapp.dto.BookDto;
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
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    @Transactional
    public AuthorDto createAuthor(AuthorDto dto) {
        Author author = new Author();
        author.setName(dto.getName());
        return mapToDto(authorRepository.save(author));
    }

    @Transactional
    public AuthorDto addBook(Long authorId, BookDto bookDto) {

        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found: " + authorId));

        Book book = new Book();
        book.setTitle(bookDto.getTitle());
        book.setYear(bookDto.getYear());  // ← əvvəl yox idi!
        book.setAuthor(author);

        author.getWrittenBooks().add(book);
        return mapToDto(authorRepository.save(author));
    }

    public List<BookDto> getAuthorBooks(Long authorId) {

        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found: " + authorId));

        return author.getWrittenBooks()
                .stream()
                .map(this::mapBookToDto)
                .collect(Collectors.toList());
    }

    public AuthorDto getById(Long id) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found: " + id));
        return mapToDto(author);
    }

    @Transactional
    public void delete(Long id) {
        if (!authorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Author not found: " + id);
        }
        authorRepository.deleteById(id);
    }

    // Mappers
    private AuthorDto mapToDto(Author author) {
        AuthorDto dto = new AuthorDto();
        dto.setId(author.getId());
        dto.setName(author.getName());
        dto.setBookCount(author.getWrittenBooks() != null
                ? author.getWrittenBooks().size() : 0);
        return dto;
    }

    private BookDto mapBookToDto(Book book) {
        BookDto dto = new BookDto();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setYear(book.getYear());
        dto.setAuthorId(book.getAuthor().getId());
        dto.setAuthorName(book.getAuthor().getName());
        return dto;
    }
}