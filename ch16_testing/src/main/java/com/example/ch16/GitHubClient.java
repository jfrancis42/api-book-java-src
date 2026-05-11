package com.example.ch16;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class GitHubClient {

    private final RestClient restClient;

    public GitHubClient(GitHubProperties props) {
        this.restClient = RestClient.builder()
            .baseUrl(props.baseUrl())
            .defaultHeader("Accept",
                "application/vnd.github+json")
            .defaultHeader("Authorization",
                "Bearer " + props.token())
            .build();
    }

    public GitHubUser fetchUser(String username) {
        return restClient.get()
            .uri("/users/{username}", username)
            .retrieve()
            .body(GitHubUser.class);
    }
}
