package com.example.ch11;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.retry.support.RetryTemplate;
import org.springframework.web.client.HttpServerErrorException;

import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions
    .assertThatThrownBy;

class RetryTemplateTest {

    @Test
    void retriesOnServerError() {
        var template = GitHubRetryTemplate.build();
        var attempts = new AtomicInteger(0);

        assertThatThrownBy(() ->
            template.execute(ctx -> {
                attempts.incrementAndGet();
                throw HttpServerErrorException.create(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Service Unavailable",
                    HttpHeaders.EMPTY,
                    new byte[0],
                    StandardCharsets.UTF_8);
            })
        ).isInstanceOf(HttpServerErrorException.class);

        assertThat(attempts.get()).isEqualTo(4);
    }

    @Test
    void succeedsOnThirdAttempt() throws Exception {
        var template = GitHubRetryTemplate.build();
        var attempts = new AtomicInteger(0);

        String result = template.execute(ctx -> {
            int n = attempts.incrementAndGet();
            if (n < 3) {
                throw HttpServerErrorException.create(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "down",
                    HttpHeaders.EMPTY,
                    new byte[0],
                    StandardCharsets.UTF_8);
            }
            return "ok";
        });

        assertThat(result).isEqualTo("ok");
        assertThat(attempts.get()).isEqualTo(3);
    }

    @Test
    void noRetryOnRuntimeException() {
        var template = GitHubRetryTemplate.build();
        var attempts = new AtomicInteger(0);

        // IllegalArgumentException is not in retry map
        assertThatThrownBy(() ->
            template.execute(ctx -> {
                attempts.incrementAndGet();
                throw new IllegalArgumentException(
                    "bad input");
            })
        ).isInstanceOf(IllegalArgumentException.class);

        // Not retryable, only 1 attempt
        assertThat(attempts.get()).isEqualTo(1);
    }
}
