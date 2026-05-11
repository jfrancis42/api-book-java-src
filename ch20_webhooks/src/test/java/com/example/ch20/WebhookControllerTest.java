package com.example.ch20;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet
    .WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request
    .MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result
    .MockMvcResultMatchers.status;

@WebMvcTest(WebhookController.class)
class WebhookControllerTest {

    @Autowired
    MockMvc mvc;

    @MockBean
    WebhookVerifier verifier;

    @MockBean
    WebhookEventProcessor processor;

    private static final String BODY =
        "{\"ref\":\"refs/heads/main\","
        + "\"commits\":[]}";

    @Test
    void acceptsValidSignature() throws Exception {
        given(verifier.verify(any(), any()))
            .willReturn(true);

        mvc.perform(
            post("/webhook")
                .contentType(MediaType.APPLICATION_JSON)
                .header("X-GitHub-Event", "push")
                .header("X-Hub-Signature-256",
                    "sha256=abc")
                .header("X-GitHub-Delivery",
                    "delivery-id-123")
                .content(BODY))
            .andExpect(status().isOk());

        verify(processor).process("push", BODY);
    }

    @Test
    void rejectsInvalidSignature() throws Exception {
        given(verifier.verify(any(), any()))
            .willReturn(false);

        mvc.perform(
            post("/webhook")
                .contentType(MediaType.APPLICATION_JSON)
                .header("X-GitHub-Event", "push")
                .header("X-Hub-Signature-256",
                    "sha256=bad")
                .header("X-GitHub-Delivery",
                    "delivery-id-456")
                .content(BODY))
            .andExpect(status().isUnauthorized());
    }
}
