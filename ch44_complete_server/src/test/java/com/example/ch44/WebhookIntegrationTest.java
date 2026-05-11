package com.example.ch44;

import com.github.tomakehurst.wiremock.junit5.WireMockExtension;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig;
import static org.awaitility.Awaitility.await;
import static java.util.concurrent.TimeUnit.SECONDS;

@SpringBootTest
class WebhookIntegrationTest {

    @RegisterExtension
    static WireMockExtension wireMock = WireMockExtension.newInstance()
        .options(wireMockConfig().dynamicPort())
        .build();

    @Autowired WebhookService webhookService;

    @Test
    void deliversWebhookAsync() {
        wireMock.stubFor(post("/webhook").willReturn(ok()));

        webhookService.addSubscriber("http://localhost:" + wireMock.getPort() + "/webhook");
        webhookService.dispatch("issues", "{\"action\":\"opened\",\"number\":1}");

        await().atMost(5, SECONDS).untilAsserted(() ->
            wireMock.verify(postRequestedFor(urlEqualTo("/webhook"))
                .withHeader("X-Event", equalTo("issues"))));
    }
}
