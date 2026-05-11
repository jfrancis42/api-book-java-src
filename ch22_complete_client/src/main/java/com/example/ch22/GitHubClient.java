package com.example.ch22;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

@Component
public class GitHubClient {

    private static final Logger log =
        LoggerFactory.getLogger(GitHubClient.class);

    private static final ParameterizedTypeReference<
        List<GitHubRepo>> REPO_LIST =
            new ParameterizedTypeReference<>() {};

    private static final ParameterizedTypeReference<
        List<GitHubIssue>> ISSUE_LIST =
            new ParameterizedTypeReference<>() {};

    private final RestClient restClient;
    private final Executor executor;

    public GitHubClient(
            RestClient restClient,
            Executor executor) {
        this.restClient = restClient;
        this.executor = executor;
    }

    public Optional<GitHubUser> findUser(
            String username) {
        try {
            return Optional.ofNullable(
                restClient.get()
                    .uri("/users/{u}", username)
                    .retrieve()
                    .body(GitHubUser.class));
        } catch (
            HttpClientErrorException.NotFound e) {
            return Optional.empty();
        }
    }

    public List<GitHubRepo> listRepos(
            String username, int perPage) {
        var all = new ArrayList<GitHubRepo>();
        String url =
            "/users/{u}/repos?per_page={n}";
        Object[] vars = {username, perPage};

        while (url != null) {
            ResponseEntity<List<GitHubRepo>> resp =
                restClient.get()
                    .uri(url, vars)
                    .retrieve()
                    .toEntity(REPO_LIST);

            var page = resp.getBody();
            if (page != null) all.addAll(page);

            url = LinkHeader.next(
                resp.getHeaders().getFirst("Link"));
            vars = new Object[0];
        }
        return all;
    }

    public List<GitHubIssue> listIssues(
            String owner, String repo,
            String state, int perPage) {
        var all = new ArrayList<GitHubIssue>();
        String url =
            "/repos/{o}/{r}/issues"
            + "?state={s}&per_page={n}";
        Object[] vars = {owner, repo, state, perPage};

        while (url != null) {
            ResponseEntity<List<GitHubIssue>> resp =
                restClient.get()
                    .uri(url, vars)
                    .retrieve()
                    .toEntity(ISSUE_LIST);

            var page = resp.getBody();
            if (page != null) all.addAll(page);

            url = LinkHeader.next(
                resp.getHeaders().getFirst("Link"));
            vars = new Object[0];
        }
        return all;
    }

    public GitHubIssue createIssue(
            String owner, String repo,
            CreateIssueRequest request) {
        return restClient.post()
            .uri("/repos/{o}/{r}/issues",
                owner, repo)
            .body(request)
            .retrieve()
            .body(GitHubIssue.class);
    }

    public GitHubIssue closeIssue(
            String owner, String repo, int number) {
        return restClient.patch()
            .uri("/repos/{o}/{r}/issues/{n}",
                owner, repo, number)
            .body(new UpdateIssueRequest(
                null, null, "closed",
                null, null, null))
            .retrieve()
            .body(GitHubIssue.class);
    }

    public UserSummary buildSummary(String username) {
        var profileF = CompletableFuture
            .supplyAsync(
                () -> findUser(username)
                    .orElseThrow(() ->
                        new UserNotFoundException(
                            username)),
                executor);

        var reposF = CompletableFuture
            .supplyAsync(
                () -> listRepos(username, 30),
                executor);

        CompletableFuture.allOf(
            profileF, reposF).join();

        return new UserSummary(
            profileF.join(), reposF.join());
    }
}
