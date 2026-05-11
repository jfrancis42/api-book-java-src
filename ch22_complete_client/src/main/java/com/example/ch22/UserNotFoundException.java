package com.example.ch22;

public class UserNotFoundException
        extends RuntimeException {
    public UserNotFoundException(String username) {
        super("User not found: " + username);
    }
}
