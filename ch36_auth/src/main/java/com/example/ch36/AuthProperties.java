package com.example.ch36;
import org.springframework.boot.context.properties.ConfigurationProperties;
@ConfigurationProperties(prefix = "auth")
public record AuthProperties(String jwtSecret) {}
