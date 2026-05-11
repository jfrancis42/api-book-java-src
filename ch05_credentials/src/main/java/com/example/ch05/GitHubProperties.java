package com.example.ch05;

import org.springframework.boot.context.properties
    .ConfigurationProperties;

@ConfigurationProperties(prefix = "github")
public record GitHubProperties(String token) {}
