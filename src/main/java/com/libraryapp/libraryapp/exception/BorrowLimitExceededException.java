package com.libraryapp.libraryapp.exception;

public class BorrowLimitExceededException extends RuntimeException {
    public BorrowLimitExceededException(int limit) { super("Borrow limit exceeded. Your limit is: " + limit); }
}