package com.example.ch20;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class WebhookEventProcessor {

    private static final Logger log =
        LoggerFactory.getLogger(
            WebhookEventProcessor.class);

    public void process(String event, String body) {
        switch (event) {
            case "push" ->
                log.info("Push event received");
            case "pull_request" ->
                log.info(
                    "Pull request event received");
            case "issues" ->
                log.info("Issue event received");
            case "ping" ->
                log.info("Ping received");
            default ->
                log.info("Unhandled event: {}", event);
        }
    }
}
