package com.example.ch03;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class ZenClient {

    private static final Logger log =
        LoggerFactory.getLogger(ZenClient.class);

    private final RestClient restClient;

    public ZenClient() {
        this.restClient = RestClient.builder()
            .baseUrl("https://api.github.com")
            .defaultHeader(
                "Accept",
                "application/vnd.github+json")
            .build();
    }

    public String fetchZen() {
        return restClient.get()
            .uri("/zen")
            .retrieve()
            .body(String.class);
    }

    public ResponseEntity<String> fetchZenWithStatus() {
        return restClient.get()
            .uri("/zen")
            .retrieve()
            .toEntity(String.class);
    }
}
