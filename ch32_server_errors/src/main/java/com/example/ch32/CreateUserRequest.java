package com.example.ch32;
import jakarta.validation.constraints.*;
public record CreateUserRequest(@NotBlank @Size(max = 39) String login, @NotBlank @Email String email) {}
