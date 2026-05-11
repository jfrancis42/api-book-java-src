package com.example.ch24;

public record UserResponse(
    String login,
    String email,
    int publicRepos
) {}
