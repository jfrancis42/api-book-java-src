package com.example.ch22;

import com.fasterxml.jackson.annotation.JsonProperty;

public record GitHubIssue(
    long id,
    int number,
    String title,
    String body,
    String state,
    @JsonProperty("html_url") String htmlUrl
) {}
