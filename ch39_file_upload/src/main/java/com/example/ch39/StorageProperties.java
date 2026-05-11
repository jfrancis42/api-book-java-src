package com.example.ch39;
import org.springframework.boot.context.properties.ConfigurationProperties;
@ConfigurationProperties(prefix = "storage")
public record StorageProperties(String uploadDir) {}
