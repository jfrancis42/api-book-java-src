package com.example.ch15;

import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

@Service
public class UserSummaryService {

    private final GitHubClient client;
    private final Executor executor;

    public UserSummaryService(
            GitHubClient client, Executor executor) {
        this.client = client;
        this.executor = executor;
    }

    public UserSummary buildSummary(String username) {
        var profileFuture =
            CompletableFuture.supplyAsync(
                () -> client.fetchUser(username),
                executor);

        var reposFuture =
            CompletableFuture.supplyAsync(
                () -> client.fetchRepos(username),
                executor);

        var starredFuture =
            CompletableFuture.supplyAsync(
                () -> client.fetchStarred(username),
                executor);

        CompletableFuture.allOf(
            profileFuture, reposFuture, starredFuture
        ).join();

        return new UserSummary(
            profileFuture.join(),
            reposFuture.join(),
            starredFuture.join()
        );
    }
}
