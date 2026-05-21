package com.libraryapp.libraryapp.dto;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@RequiredArgsConstructor
@Getter
@Setter
public class BookDto {
    private Long id;
    private String title;
    private int year;
    private Long authorId;
    private String authorName;
}