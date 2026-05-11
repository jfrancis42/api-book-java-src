package com.example.ch22;

import com.fasterxml.jackson.annotation.JsonProperty;

public record GitHubRepo(
    long id,
    String name,
    @JsonProperty("full_name") String fullName,
    @JsonProperty("stargazers_count") int stars
) {}
