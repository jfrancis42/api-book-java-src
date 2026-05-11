package com.example.ch26;
import jakarta.validation.constraints.*;
public record CreateUserRequest(
    @NotBlank(message = "login is required")
    @Size(min = 1, max = 39, message = "login must be 1-39 characters")
    @Pattern(regexp = "^[a-zA-Z0-9]([a-zA-Z0-9-]*[a-zA-Z0-9])?$|^[a-zA-Z0-9]$",
             message = "login contains invalid characters")
    String login,
    @NotBlank(message = "email is required")
    @Email(message = "email must be valid")
    String email
) {}
