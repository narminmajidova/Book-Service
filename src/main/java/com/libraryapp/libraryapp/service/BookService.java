package com.libraryapp.libraryapp.service;

import com.libraryapp.libraryapp.dto.BookDto;

import java.util.List;

public interface BookService {


    BookDto create(BookDto dto, Long authorId, Long userId);

    List<BookDto> getAll();

    BookDto getById(Long id);

    BookDto update(Long id, BookDto dto);

    void delete(Long id);
}