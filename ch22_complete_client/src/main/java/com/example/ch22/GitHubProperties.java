package com.example.ch22;

import org.springframework.boot.context.properties
    .ConfigurationProperties;
import org.springframework.boot.context.properties
    .bind.DefaultValue;

@ConfigurationProperties(prefix = "github")
public record GitHubProperties(
    String token,
    @DefaultValue("https://api.github.com")
    String baseUrl
) {}
