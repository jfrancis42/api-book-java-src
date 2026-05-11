package com.example.ch04;

import com.fasterxml.jackson.annotation.JsonProperty;

public record GitHubRepo(
    long id,
    String name,
    @JsonProperty("full_name") String fullName,
    String description,
    @JsonProperty("html_url") String htmlUrl,
    boolean fork,
    @JsonProperty("stargazers_count") int stars,
    @JsonProperty("forks_count") int forks,
    String language,
    @JsonProperty("updated_at") String updatedAt
) {}
