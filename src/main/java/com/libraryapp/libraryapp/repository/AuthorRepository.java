package com.libraryapp.libraryapp.repository;

import com.libraryapp.libraryapp.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}
