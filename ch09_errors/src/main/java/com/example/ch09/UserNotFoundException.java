package com.example.ch09;

public class UserNotFoundException
        extends RuntimeException {
    public UserNotFoundException(String username) {
        super("User not found: " + username);
    }
}
