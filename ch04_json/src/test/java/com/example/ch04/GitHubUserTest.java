package com.example.ch04;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;

import static org.assertj.core.api.Assertions.assertThat;

@JsonTest
class GitHubUserTest {

    @Autowired
    ObjectMapper mapper;

    private static final String USER_JSON = """
        {
          "login": "octocat",
          "id": 1,
          "avatar_url":
              "https://github.com/images/error/octocat.gif",
          "name": "The Octocat",
          "company": "GitHub",
          "public_repos": 8,
          "public_gists": 8,
          "followers": 20,
          "following": 0,
          "created_at": "2011-01-25T18:44:36Z",
          "updated_at": "2024-01-01T00:00:00Z"
        }
        """;

    @Test
    void deserializesUser() throws Exception {
        var user = mapper.readValue(
            USER_JSON, GitHubUser.class);

        assertThat(user.login()).isEqualTo("octocat");
        assertThat(user.id()).isEqualTo(1L);
        assertThat(user.publicRepos()).isEqualTo(8);
        assertThat(user.name()).isEqualTo("The Octocat");
        assertThat(user.followers()).isEqualTo(20);
    }

    @Test
    void unmappedFieldsAreIgnored() throws Exception {
        String withExtra = """
            {
              "login": "x",
              "id": 2,
              "unknown_field": true
            }
            """;
        var user = mapper.readValue(
            withExtra, GitHubUser.class);
        assertThat(user.login()).isEqualTo("x");
        assertThat(user.id()).isEqualTo(2L);
    }

    @Test
    void deserializesRepo() throws Exception {
        String repoJson = """
            {
              "id": 1296269,
              "name": "Hello-World",
              "full_name": "octocat/Hello-World",
              "description": "My first repo",
              "html_url":
                  "https://github.com/octocat/Hello-World",
              "fork": false,
              "stargazers_count": 80,
              "forks_count": 9,
              "language": "Java",
              "updated_at": "2024-01-01T00:00:00Z"
            }
            """;
        var repo = mapper.readValue(
            repoJson, GitHubRepo.class);

        assertThat(repo.name()).isEqualTo("Hello-World");
        assertThat(repo.fullName())
            .isEqualTo("octocat/Hello-World");
        assertThat(repo.stars()).isEqualTo(80);
        assertThat(repo.language()).isEqualTo("Java");
    }
}
