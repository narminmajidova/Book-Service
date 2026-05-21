package com.libraryapp.libraryapp.exception;

public class MembershipExpiredException extends RuntimeException {
    public MembershipExpiredException(String username) { super("Membership expired for user: " + username); }
}
