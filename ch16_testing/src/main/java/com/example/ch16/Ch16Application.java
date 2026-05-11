package com.example.ch16;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties
    .EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(GitHubProperties.class)
public class Ch16Application {
    public static void main(String[] args) {
        SpringApplication.run(Ch16Application.class, args);
    }
}
