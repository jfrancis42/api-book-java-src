package com.example.ch06;

import org.junit.jupiter.api.Test;
import org.springframework.web.util.UriComponentsBuilder;

import static org.assertj.core.api.Assertions.assertThat;

class UriBuilderTest {

    @Test
    void buildsIssueUrl() {
        String url = UriComponentsBuilder
            .fromPath(
                "/repos/{owner}/{repo}/issues")
            .queryParam("state", "open")
            .queryParam("per_page", 10)
            .buildAndExpand("octocat", "Hello-World")
            .toUriString();

        assertThat(url).startsWith(
            "/repos/octocat/Hello-World/issues");
        assertThat(url).contains("state=open");
        assertThat(url).contains("per_page=10");
    }

    @Test
    void encodesSpecialCharacters() {
        String url = UriComponentsBuilder
            .fromPath("/search/repositories")
            .queryParam("q", "hello world language:java")
            .build()
            .encode()
            .toUriString();

        assertThat(url).contains("hello%20world");
    }

    @Test
    void buildsMultipleQueryParams() {
        String url = UriComponentsBuilder
            .fromPath("/repos/{owner}/{repo}/issues")
            .queryParam("state", "open")
            .queryParam("sort", "created")
            .queryParam("direction", "desc")
            .queryParam("per_page", 30)
            .buildAndExpand("torvalds", "linux")
            .toUriString();

        assertThat(url).contains("state=open");
        assertThat(url).contains("sort=created");
        assertThat(url).contains("direction=desc");
        assertThat(url).contains("per_page=30");
    }
}
