package com.example.ch19;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;

import static org.assertj.core.api.Assertions.assertThat;

@JsonTest
class TokenResponseTest {

    @Autowired
    ObjectMapper mapper;

    @Test
    void parsesSuccessResponse() throws Exception {
        String json = """
            {
              "access_token": "gho_abc123",
              "token_type": "bearer",
              "scope": "repo,user"
            }
            """;
        var response = mapper.readValue(
            json, TokenResponse.class);

        assertThat(response.isSuccess()).isTrue();
        assertThat(response.isPending()).isFalse();
        assertThat(response.accessToken())
            .isEqualTo("gho_abc123");
    }

    @Test
    void parsesPendingResponse() throws Exception {
        String json = """
            {
              "error": "authorization_pending",
              "error_description":
                "The authorization request is pending"
            }
            """;
        var response = mapper.readValue(
            json, TokenResponse.class);

        assertThat(response.isSuccess()).isFalse();
        assertThat(response.isPending()).isTrue();
    }

    @Test
    void parsesExpiredResponse() throws Exception {
        String json = """
            {"error": "expired_token"}
            """;
        var response = mapper.readValue(
            json, TokenResponse.class);

        assertThat(response.isExpired()).isTrue();
    }

    @Test
    void parsesSlowDown() throws Exception {
        String json = """
            {"error": "slow_down"}
            """;
        var response = mapper.readValue(
            json, TokenResponse.class);

        assertThat(response.isSlowDown()).isTrue();
        assertThat(response.isPending()).isFalse();
    }
}
