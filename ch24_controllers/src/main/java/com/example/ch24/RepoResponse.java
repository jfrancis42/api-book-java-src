package com.example.ch24;

public record RepoResponse(
    Long id,
    String name,
    String fullName,
    int stargazersCount,
    boolean privateRepo
) {}
