package com.example.ch14;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.client
    .ClientHttpRequestExecution;
import org.springframework.mock.http.client
    .MockClientHttpRequest;
import org.springframework.mock.http.client
    .MockClientHttpResponse;

import java.io.IOException;
import java.net.URI;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.assertj.core.api.Assertions.assertThat;

class LoggingInterceptorTest {

    @Test
    void interceptorIsInvoked() throws IOException {
        var interceptor = new LoggingInterceptor();
        var called = new AtomicBoolean(false);

        var mockRequest = new MockClientHttpRequest(
            HttpMethod.GET,
            URI.create("https://api.github.com/zen"));

        ClientHttpRequestExecution execution =
            (req, body) -> {
                called.set(true);
                return new MockClientHttpResponse(
                    new byte[0], HttpStatus.OK);
            };

        var response = interceptor.intercept(
            mockRequest, new byte[0], execution);

        assertThat(called.get()).isTrue();
        assertThat(response.getStatusCode())
            .isEqualTo(HttpStatus.OK);
    }

    @Test
    void passesRequestBodyThrough()
            throws IOException {
        var interceptor = new LoggingInterceptor();
        byte[] sentBody = {1, 2, 3};
        var receivedBody = new byte[1][];

        var mockRequest = new MockClientHttpRequest(
            HttpMethod.POST,
            URI.create("https://api.github.com/test"));

        ClientHttpRequestExecution execution =
            (req, body) -> {
                receivedBody[0] = body;
                return new MockClientHttpResponse(
                    new byte[0], HttpStatus.CREATED);
            };

        interceptor.intercept(
            mockRequest, sentBody, execution);

        assertThat(receivedBody[0])
            .isEqualTo(sentBody);
    }
}
