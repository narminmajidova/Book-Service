package com.libraryapp.libraryapp.exception;

public class BookCopyNotAvailableException extends RuntimeException {
    public BookCopyNotAvailableException(Long copyId) { super("Book copy is not available: " + copyId); }
}