package com.example.ch21;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@JsonTest
class ApiPageTest {

    @Autowired
    ObjectMapper mapper;

    @Test
    void deserializesPageOfRepos() throws Exception {
        String json = """
            {
              "total_count": 2,
              "incomplete_results": false,
              "items": [
                {"id": 1, "name": "alpha",
                 "full_name": "user/alpha",
                 "stargazers_count": 10},
                {"id": 2, "name": "beta",
                 "full_name": "user/beta",
                 "stargazers_count": 20}
              ]
            }
            """;

        var page = mapper.readValue(json,
            new TypeReference<
                ApiPage<GitHubRepo>>() {});

        assertThat(page.totalCount()).isEqualTo(2);
        assertThat(page.items()).hasSize(2);
        assertThat(page.items().get(0).name())
            .isEqualTo("alpha");
        assertThat(page.items().get(1).stars())
            .isEqualTo(20);
    }

    @Test
    void pageMapTransformsContent() {
        var repos = List.of(
            new GitHubRepo(1L, "alpha", "u/alpha", 5),
            new GitHubRepo(2L, "beta", "u/beta", 10)
        );
        Page<GitHubRepo> page = new Page<>(
            repos, 2, 1, 10);

        Page<String> names = page.map(
            GitHubRepo::name);

        assertThat(names.content())
            .containsExactly("alpha", "beta");
        assertThat(names.totalCount()).isEqualTo(2);
    }

    @Test
    void hasMoreDetectsPartialPage() {
        Page<String> page = new Page<>(
            List.of("a", "b"), 100, 1, 10);
        assertThat(page.hasMore()).isTrue();
    }

    @Test
    void hasMoreFalseOnLastPage() {
        Page<String> page = new Page<>(
            List.of("a"), 1, 1, 10);
        assertThat(page.hasMore()).isFalse();
    }

    @Test
    void totalPagesCalculation() {
        Page<String> page = new Page<>(
            List.of(), 25, 1, 10);
        assertThat(page.totalPages()).isEqualTo(3);
    }
}
