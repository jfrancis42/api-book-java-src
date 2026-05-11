package com.example.ch22;

import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.springframework.web.client.RestClient;

import static com.github.tomakehurst.wiremock.client
    .WireMock.*;
import static com.github.tomakehurst.wiremock.core
    .WireMockConfiguration.wireMockConfig;
import static org.assertj.core.api.Assertions.assertThat;

class GitHubClientIntegrationTest {

    @RegisterExtension
    static WireMockExtension wireMock =
        WireMockExtension.newInstance()
            .options(wireMockConfig().dynamicPort())
            .build();

    GitHubClient client;

    @BeforeEach
    void setUp() {
        wireMock.resetAll();
        var restClient = RestClient.builder()
            .baseUrl("http://localhost:"
                + wireMock.getPort())
            .defaultHeader("Authorization",
                "Bearer fake-token")
            .defaultHeader("Accept",
                "application/vnd.github+json")
            .build();
        // synchronous executor for tests
        client = new GitHubClient(
            restClient, Runnable::run);
    }

    @Test
    void findUserReturnsPresent() {
        wireMock.stubFor(
            get("/users/octocat")
                .willReturn(okJson("""
                    {"login":"octocat","id":1,
                     "name":"Octocat",
                     "public_repos":8}
                    """)));

        var user = client.findUser("octocat");
        assertThat(user).isPresent();
        assertThat(user.get().login())
            .isEqualTo("octocat");
    }

    @Test
    void findUserReturnsEmptyOn404() {
        wireMock.stubFor(
            get("/users/nobody")
                .willReturn(aResponse()
                    .withStatus(404)
                    .withBody(
                        "{\"message\":\"Not Found\"}")));

        var user = client.findUser("nobody");
        assertThat(user).isEmpty();
    }

    @Test
    void listReposPaginates() {
        int port = wireMock.getPort();
        wireMock.stubFor(
            get(urlPathEqualTo("/users/alice/repos"))
                .withQueryParam("per_page",
                    equalTo("30"))
                .willReturn(okJson(
                    "[{\"id\":1,\"name\":\"a\","
                    + "\"full_name\":\"alice/a\","
                    + "\"stargazers_count\":5}]")
                    .withHeader("Link",
                        "<http://localhost:" + port
                        + "/users/alice/repos"
                        + "?page=2&per_page=30>;"
                        + " rel=\"next\"")));

        wireMock.stubFor(
            get(urlPathEqualTo("/users/alice/repos"))
                .withQueryParam("page", equalTo("2"))
                .willReturn(okJson(
                    "[{\"id\":2,\"name\":\"b\","
                    + "\"full_name\":\"alice/b\","
                    + "\"stargazers_count\":10}]")));

        var repos = client.listRepos("alice", 30);
        assertThat(repos).hasSize(2);
        assertThat(repos.get(0).name()).isEqualTo("a");
        assertThat(repos.get(1).name()).isEqualTo("b");
    }

    @Test
    void createIssueReturns201Body() {
        wireMock.stubFor(
            post("/repos/alice/code/issues")
                .willReturn(
                    aResponse()
                        .withStatus(201)
                        .withHeader("Content-Type",
                            "application/json")
                        .withBody("""
                            {"id":1,"number":42,
                             "title":"Bug found",
                             "state":"open"}
                            """)));

        var issue = client.createIssue(
            "alice", "code",
            new CreateIssueRequest("Bug found"));

        assertThat(issue.number()).isEqualTo(42);
        assertThat(issue.title())
            .isEqualTo("Bug found");
    }
}
