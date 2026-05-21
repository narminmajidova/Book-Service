package com.libraryapp.libraryapp.exception;

public class ExtensionLimitExceededException extends RuntimeException {
    public ExtensionLimitExceededException() { super("Maximum extension limit (2) reached."); }
}
