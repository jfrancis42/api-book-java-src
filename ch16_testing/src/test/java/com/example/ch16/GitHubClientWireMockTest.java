package com.example.ch16;

import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

import static com.github.tomakehurst.wiremock.client
    .WireMock.*;
import static com.github.tomakehurst.wiremock.core
    .WireMockConfiguration.wireMockConfig;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions
    .assertThatThrownBy;

class GitHubClientWireMockTest {

    @RegisterExtension
    static WireMockExtension wireMock =
        WireMockExtension.newInstance()
            .options(wireMockConfig().dynamicPort())
            .build();

    GitHubClient client;

    @BeforeEach
    void setUp() {
        wireMock.resetAll();
        var props = new GitHubProperties(
            "fake-token",
            "http://localhost:" + wireMock.getPort());
        client = new GitHubClient(props);
    }

    @Test
    void fetchesUser() {
        wireMock.stubFor(
            get(urlEqualTo("/users/octocat"))
                .willReturn(
                    aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type",
                            "application/json")
                        .withBody("""
                            {
                              "login": "octocat",
                              "id": 1,
                              "name": "The Octocat",
                              "public_repos": 8
                            }
                            """)));

        var user = client.fetchUser("octocat");

        assertThat(user.login()).isEqualTo("octocat");
        assertThat(user.name()).isEqualTo("The Octocat");
        assertThat(user.publicRepos()).isEqualTo(8);
    }

    @Test
    void throwsOnNotFound() {
        wireMock.stubFor(
            get(urlEqualTo("/users/nobody"))
                .willReturn(
                    aResponse()
                        .withStatus(404)
                        .withHeader("Content-Type",
                            "application/json")
                        .withBody("""
                            {"message": "Not Found"}
                            """)));

        assertThatThrownBy(
            () -> client.fetchUser("nobody"))
            .isInstanceOf(
                org.springframework.web.client
                    .HttpClientErrorException.class);
    }

    @Test
    void sendsAuthorizationHeader() {
        wireMock.stubFor(
            get(urlEqualTo("/users/octocat"))
                .withHeader("Authorization",
                    matching("Bearer .*"))
                .willReturn(okJson(
                    """
                    {"login":"octocat","id":1,
                     "name":"Octocat",
                     "public_repos":0}
                    """)));

        client.fetchUser("octocat");

        wireMock.verify(
            getRequestedFor(
                urlEqualTo("/users/octocat"))
                .withHeader("Authorization",
                    matching("Bearer .*")));
    }
}
