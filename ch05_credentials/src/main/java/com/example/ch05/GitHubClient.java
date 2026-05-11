package com.example.ch05;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class GitHubClient {

    private final RestClient restClient;

    public GitHubClient(GitHubProperties props) {
        this.restClient = RestClient.builder()
            .baseUrl("https://api.github.com")
            .defaultHeader(
                "Accept",
                "application/vnd.github+json")
            .defaultHeader(
                "Authorization",
                "Bearer " + props.token())
            .build();
    }

    public GitHubUser fetchAuthenticatedUser() {
        return restClient.get()
            .uri("/user")
            .retrieve()
            .body(GitHubUser.class);
    }
}
