package com.example.ch20;

import org.springframework.boot.context.properties
    .ConfigurationProperties;

@ConfigurationProperties(prefix = "webhook")
public record WebhookProperties(String secret) {}
