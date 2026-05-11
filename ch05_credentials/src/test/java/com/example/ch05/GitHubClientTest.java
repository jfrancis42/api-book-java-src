package com.example.ch05;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@TestPropertySource(
    properties = "github.token=fake-token-for-tests")
class GitHubClientTest {

    @Autowired
    GitHubClient client;

    @Autowired
    GitHubProperties props;

    @Test
    void clientStartsWithFakeToken() {
        assertThat(client).isNotNull();
    }

    @Test
    void propertiesBindCorrectly() {
        assertThat(props.token())
            .isEqualTo("fake-token-for-tests");
    }
}
