package com.example.ch13;

import com.fasterxml.jackson.annotation.JsonProperty;

public record GitHubRepo(
    long id,
    String name,
    @JsonProperty("full_name") String fullName
) {}
