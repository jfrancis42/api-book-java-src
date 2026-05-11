package com.example.ch09;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;

import static org.assertj.core.api.Assertions.assertThat;

@JsonTest
class GitHubErrorTest {

    @Autowired
    ObjectMapper mapper;

    @Test
    void parsesSimpleError() throws Exception {
        String json = """
            {
              "message": "Not Found",
              "documentation_url":
                "https://docs.github.com/rest"
            }
            """;
        var error = mapper.readValue(
            json, GitHubError.class);

        assertThat(error.message()).isEqualTo("Not Found");
        assertThat(error.documentationUrl())
            .contains("github.com");
    }

    @Test
    void parsesValidationError() throws Exception {
        String json = """
            {
              "message": "Validation Failed",
              "errors": [
                {
                  "resource": "Issue",
                  "field": "title",
                  "code": "missing_field"
                }
              ]
            }
            """;
        var error = mapper.readValue(
            json, GitHubError.class);

        assertThat(error.message())
            .isEqualTo("Validation Failed");
        assertThat(error.errors()).hasSize(1);
        assertThat(error.errors().get(0).field())
            .isEqualTo("title");
        assertThat(error.errors().get(0).code())
            .isEqualTo("missing_field");
    }

    @Test
    void userNotFoundExceptionHasMessage() {
        var ex = new UserNotFoundException("octocat");
        assertThat(ex.getMessage())
            .contains("octocat");
    }

    @Test
    void apiExceptionHasStatusCode() {
        var ex = new GitHubApiException(422, "Validation Failed");
        assertThat(ex.getStatusCode()).isEqualTo(422);
        assertThat(ex.getMessage())
            .isEqualTo("Validation Failed");
    }
}
