package com.example.ch16;

import com.fasterxml.jackson.annotation.JsonProperty;

public record GitHubUser(
    String login,
    long id,
    String name,
    @JsonProperty("public_repos") int publicRepos
) {}
