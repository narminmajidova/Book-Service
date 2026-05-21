package com.libraryapp.libraryapp.dto;

import lombok.Data;

@Data
public class AuthorDto {
    private Long id;
    private String name;
    private int bookCount;
}
