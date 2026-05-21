package com.libraryapp.libraryapp.exception;

public class BorrowRecordNotFoundException extends RuntimeException {
    public BorrowRecordNotFoundException(Long id) { super("Borrow record not found: " + id); }
}
