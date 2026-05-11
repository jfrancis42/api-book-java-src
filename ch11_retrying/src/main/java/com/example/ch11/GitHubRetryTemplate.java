package com.example.ch11;

import org.springframework.retry.backoff.ExponentialBackOffPolicy;
import org.springframework.retry.policy.SimpleRetryPolicy;
import org.springframework.retry.support.RetryTemplate;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;

import java.util.Map;

public class GitHubRetryTemplate {

    public static RetryTemplate build() {
        var template = new RetryTemplate();

        var policy = new SimpleRetryPolicy(
            4,
            Map.of(
                HttpServerErrorException.class, true,
                ResourceAccessException.class, true
            ),
            true
        );
        template.setRetryPolicy(policy);

        var backoff = new ExponentialBackOffPolicy();
        backoff.setInitialInterval(100); // fast for tests
        backoff.setMultiplier(2.0);
        backoff.setMaxInterval(1000);
        template.setBackOffPolicy(backoff);

        return template;
    }
}
