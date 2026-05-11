package com.example.ch40;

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
class WebhookDeliveryTest {

    @RegisterExtension
    static WireMockExtension wireMock = WireMockExtension.newInstance()
        .options(wireMockConfig().dynamicPort())
        .build();

    @Autowired
    WebhookDeliveryService delivery;

    @Test
    void deliversWebhook() {
        wireMock.stubFor(post("/hook").willReturn(ok()));

        delivery.addSubscriber("http://localhost:" + wireMock.getPort() + "/hook");
        delivery.dispatch("issues", "{\"action\":\"opened\"}");

        await().atMost(5, SECONDS).untilAsserted(() ->
            wireMock.verify(postRequestedFor(urlEqualTo("/hook"))
                .withHeader("X-Event", equalTo("issues"))));
    }
}
