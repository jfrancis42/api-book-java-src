package com.example.ch04;

import com.fasterxml.jackson.annotation.JsonProperty;

public record GitHubUser(
    String login,
    long id,
    @JsonProperty("avatar_url") String avatarUrl,
    String name,
    String company,
    String blog,
    String location,
    String email,
    String bio,
    @JsonProperty("public_repos") int publicRepos,
    @JsonProperty("public_gists") int publicGists,
    int followers,
    int following,
    @JsonProperty("created_at") String createdAt,
    @JsonProperty("updated_at") String updatedAt
) {}
