package com.example.ch05;

import com.fasterxml.jackson.annotation.JsonProperty;

public record GitHubUser(
    String login,
    long id,
    String name,
    String email,
    @JsonProperty("public_repos") int publicRepos
) {}
