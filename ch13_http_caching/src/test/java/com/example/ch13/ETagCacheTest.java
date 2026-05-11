package com.example.ch13;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ETagCacheTest {

    @Test
    void storesAndRetrieves() {
        var cache = new ETagCache();
        var repo = new GitHubRepo(
            1L, "Hello-World", "octocat/Hello-World");

        cache.put("octocat/Hello-World",
            "\"abc123\"", repo);

        var entry = cache.get("octocat/Hello-World");
        assertThat(entry).isPresent();
        assertThat(entry.get().etag())
            .isEqualTo("\"abc123\"");
        assertThat(entry.get().value()).isEqualTo(repo);
    }

    @Test
    void returnsEmptyForUnknownKey() {
        var cache = new ETagCache();
        assertThat(cache.get("unknown/key")).isEmpty();
    }

    @Test
    void replacesExistingEntry() {
        var cache = new ETagCache();
        var repo1 = new GitHubRepo(1L, "v1", "octocat/v1");
        var repo2 = new GitHubRepo(1L, "v2", "octocat/v2");

        cache.put("key", "\"etag1\"", repo1);
        cache.put("key", "\"etag2\"", repo2);

        var entry = cache.get("key");
        assertThat(entry.get().etag())
            .isEqualTo("\"etag2\"");
        assertThat(entry.get().value()).isEqualTo(repo2);
    }

    @Test
    void multipleKeys() {
        var cache = new ETagCache();
        cache.put("key1", "etag1",
            new GitHubRepo(1L, "repo1", "a/repo1"));
        cache.put("key2", "etag2",
            new GitHubRepo(2L, "repo2", "b/repo2"));

        assertThat(cache.get("key1")).isPresent();
        assertThat(cache.get("key2")).isPresent();
        assertThat(cache.get("key1").get().etag())
            .isEqualTo("etag1");
    }
}
