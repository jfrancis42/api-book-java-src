package com.example.ch44;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class WebhookService {
    private final List<String> subscribers = new CopyOnWriteArrayList<>();
    private final RestClient http = RestClient.create();

    public void addSubscriber(String url) { subscribers.add(url); }

    @Async
    public void dispatch(String event, String payload) {
        for (String url : subscribers) {
            try {
                http.post().uri(url)
                    .header("X-Event", event)
                    .body(payload)
                    .retrieve()
                    .toBodilessEntity();
            } catch (Exception ignored) {}
        }
    }
}
