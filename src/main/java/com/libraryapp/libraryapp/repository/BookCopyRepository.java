package com.libraryapp.libraryapp.repository;

import com.libraryapp.libraryapp.model.BookCopy;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookCopyRepository extends JpaRepository<BookCopy, Long> {
}