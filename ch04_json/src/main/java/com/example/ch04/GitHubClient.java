package com.example.ch04;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class GitHubClient {

    private final RestClient restClient;

    public GitHubClient() {
        this.restClient = RestClient.builder()
            .baseUrl("https://api.github.com")
            .defaultHeader(
                "Accept",
                "application/vnd.github+json")
            .build();
    }

    public GitHubUser fetchUser(String username) {
        return restClient.get()
            .uri("/users/{username}", username)
            .retrieve()
            .body(GitHubUser.class);
    }

    public List<GitHubRepo> fetchRepos(String username) {
        return restClient.get()
            .uri("/users/{username}/repos", username)
            .retrieve()
            .body(
                new ParameterizedTypeReference<
                    List<GitHubRepo>>() {}
            );
    }
}
