package com.example.ch15;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class UserSummaryServiceTest {

    @Test
    void buildsSummaryFromThreeCalls() {
        var client = mock(GitHubClient.class);
        // synchronous executor for deterministic tests
        java.util.concurrent.Executor directExecutor =
            Runnable::run;

        var user = new GitHubUser(
            "octocat", 1L, "The Octocat", null, 8);
        var repos = List.of(
            new GitHubRepo(1L, "Hello-World",
                "octocat/Hello-World", 80));
        var starred = List.<GitHubRepo>of();

        when(client.fetchUser("octocat"))
            .thenReturn(user);
        when(client.fetchRepos("octocat"))
            .thenReturn(repos);
        when(client.fetchStarred("octocat"))
            .thenReturn(starred);

        var service = new UserSummaryService(
            client, directExecutor);
        var summary = service.buildSummary("octocat");

        assertThat(summary.profile()).isEqualTo(user);
        assertThat(summary.repos()).hasSize(1);
        assertThat(summary.totalStars()).isEqualTo(80);

        verify(client).fetchUser("octocat");
        verify(client).fetchRepos("octocat");
        verify(client).fetchStarred("octocat");
    }

    @Test
    void totalStarsAccumulatesAcrossRepos() {
        var user = new GitHubUser(
            "alice", 2L, "Alice", null, 3);
        var repos = List.of(
            new GitHubRepo(1L, "a", "alice/a", 10),
            new GitHubRepo(2L, "b", "alice/b", 20),
            new GitHubRepo(3L, "c", "alice/c", 30)
        );
        var summary = new UserSummary(
            user, repos, List.of());

        assertThat(summary.totalStars()).isEqualTo(60);
    }
}
