package com.example.ch22;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties
    .EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

@SpringBootApplication
@EnableConfigurationProperties(GitHubProperties.class)
public class Ch22Application {

    public static void main(String[] args) {
        SpringApplication.run(Ch22Application.class, args);
    }

    @Bean
    RestClient gitHubRestClient(
            GitHubProperties props,
            RestClient.Builder builder) {
        return builder
            .baseUrl(props.baseUrl())
            .defaultHeader("Accept",
                "application/vnd.github+json")
            .defaultHeader("Authorization",
                "Bearer " + props.token())
            .requestInterceptor(
                new LoggingInterceptor())
            .build();
    }

    @Bean
    Executor githubExecutor() {
        return Executors
            .newVirtualThreadPerTaskExecutor();
    }
}
