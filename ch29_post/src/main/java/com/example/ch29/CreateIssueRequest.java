package com.example.ch29;
import jakarta.validation.constraints.*;
public record CreateIssueRequest(@NotBlank @Size(max = 256) String title, String body) {}
