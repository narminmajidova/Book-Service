//package com.libraryapp.libraryapp.controller;
//
//import com.libraryapp.libraryapp.model.Author;
//import com.libraryapp.libraryapp.model.Book;
//import com.libraryapp.libraryapp.service.AuthorService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/authors")
//@RequiredArgsConstructor
//public class AuthorController {
//
//    private final AuthorService authorService;
//
//    @PreAuthorize("hasAuthority('AUTHOR_CREATE')")
//    @PostMapping
//    public Author create(@RequestBody Author author) {
//        return authorService.createAuthor(author);
//    }
//
//    @PreAuthorize("hasAuthority('BOOK_READ')")
//    @GetMapping("/{id}/books")
//    public List<Book> getBooks(@PathVariable Long id) {
//        return authorService.getAuthorBooks(id);
//    }
//
//    @PreAuthorize("hasAuthority('AUTHOR_CREATE')")
//    @PostMapping("/{id}/books")
//    public void addBook(@PathVariable Long id,
//                        @RequestParam String title) {
//        authorService.addBook(id, title);
//    }
//}

package com.libraryapp.libraryapp.controller;

import com.libraryapp.libraryapp.dto.AuthorDto;
import com.libraryapp.libraryapp.dto.BookDto;
import com.libraryapp.libraryapp.service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/authors")
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;

    @PreAuthorize("hasAuthority('AUTHOR_CREATE')")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AuthorDto create(@RequestBody AuthorDto dto) {
        return authorService.createAuthor(dto);
    }

    @PreAuthorize("hasAuthority('BOOK_READ')")
    @GetMapping("/{id}/books")
    public List<BookDto> getBooks(@PathVariable Long id) {
        return authorService.getAuthorBooks(id);
    }

    @PreAuthorize("hasAuthority('AUTHOR_CREATE')")
    @PostMapping("/{id}/books")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthorDto addBook(@PathVariable Long id,
                             @RequestBody BookDto bookDto) {
        return authorService.addBook(id, bookDto);
    }

    @PreAuthorize("hasAuthority('BOOK_READ')")
    @GetMapping("/{id}")
    public AuthorDto getById(@PathVariable Long id) {
        return authorService.getById(id);
    }

    @PreAuthorize("hasAuthority('BOOK_DELETE')")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        authorService.delete(id);
    }
}