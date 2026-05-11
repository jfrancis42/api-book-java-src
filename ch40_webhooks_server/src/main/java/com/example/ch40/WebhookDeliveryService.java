package com.example.ch40;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
@Service
public class WebhookDeliveryService {
    private static final Logger log = LoggerFactory.getLogger(WebhookDeliveryService.class);
    private final List<String> subscribers = new CopyOnWriteArrayList<>();
    private final RestClient http = RestClient.builder().build();
    public void addSubscriber(String url) { subscribers.add(url); }
    @Async
    public void dispatch(String eventType, String payload) {
        for (String url : subscribers) {
            try {
                http.post().uri(url)
                    .contentType(MediaType.APPLICATION_JSON)
                    .header("X-Event", eventType)
                    .body(payload)
                    .retrieve().toBodilessEntity();
                log.info("Delivered {} to {}", eventType, url);
            } catch (Exception e) {
                log.warn("Failed delivery to {}: {}", url, e.getMessage());
            }
        }
    }
}
