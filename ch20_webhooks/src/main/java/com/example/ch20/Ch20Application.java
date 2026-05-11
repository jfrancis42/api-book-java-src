package com.example.ch20;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties
    .EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(WebhookProperties.class)
public class Ch20Application {
    public static void main(String[] args) {
        SpringApplication.run(Ch20Application.class, args);
    }
}
