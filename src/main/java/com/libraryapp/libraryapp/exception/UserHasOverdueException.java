package com.libraryapp.libraryapp.exception;

public class UserHasOverdueException extends RuntimeException {
    public UserHasOverdueException(String username) { super("User has overdue books: " + username); }
}