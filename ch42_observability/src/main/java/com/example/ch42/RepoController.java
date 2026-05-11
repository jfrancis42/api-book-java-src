package com.example.ch42;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/repos")
public class RepoController {

    private final Counter searchCounter;
    private final Timer searchTimer;
    private final Map<Long, String> repos = new ConcurrentHashMap<>();
    private long nextId = 1;

    public RepoController(MeterRegistry registry) {
        this.searchCounter = registry.counter("api.search.count");
        this.searchTimer   = registry.timer("api.search.duration");
    }

    @GetMapping("/search")
    public List<String> search(@RequestParam String q) {
        searchCounter.increment();
        return searchTimer.record(() ->
            repos.values().stream()
                .filter(name -> name.contains(q))
                .toList());
    }

    @PostMapping
    public Map<String, Object> create(@RequestBody Map<String, String> body) {
        long id = nextId++;
        repos.put(id, body.get("name"));
        return Map.of("id", id, "name", body.get("name"));
    }
}
