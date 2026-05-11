package com.example.ch20;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation
    .PostMapping;
import org.springframework.web.bind.annotation
    .RequestBody;
import org.springframework.web.bind.annotation
    .RequestHeader;
import org.springframework.web.bind.annotation
    .RestController;

@RestController
public class WebhookController {

    private static final Logger log =
        LoggerFactory.getLogger(
            WebhookController.class);

    private final WebhookVerifier verifier;
    private final WebhookEventProcessor processor;

    public WebhookController(
            WebhookVerifier verifier,
            WebhookEventProcessor processor) {
        this.verifier = verifier;
        this.processor = processor;
    }

    @PostMapping("/webhook")
    public ResponseEntity<Void> receive(
            @RequestHeader("X-GitHub-Event")
            String event,
            @RequestHeader("X-Hub-Signature-256")
            String signature,
            @RequestHeader("X-GitHub-Delivery")
            String delivery,
            @RequestBody String body) {

        if (!verifier.verify(body, signature)) {
            log.warn("Invalid signature for {}",
                delivery);
            return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .build();
        }

        log.info("Received {} event ({})",
            event, delivery);
        processor.process(event, body);

        return ResponseEntity.ok().build();
    }
}
