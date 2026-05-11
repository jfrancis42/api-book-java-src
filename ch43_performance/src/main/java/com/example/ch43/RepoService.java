package com.example.ch43;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class RepoService {
    private final Map<String, Repo> store = new ConcurrentHashMap<>();
    // Track call count to verify caching (accessed via method to work through Spring proxy)
    private final AtomicInteger loadCount = new AtomicInteger(0);

    @Cacheable("repos")
    public Repo findByName(String name) {
        loadCount.incrementAndGet();
        return store.get(name);
    }

    public void save(Repo repo) {
        store.put(repo.name(), repo);
    }

    public int getLoadCount() { return loadCount.get(); }
    public void resetLoadCount() { loadCount.set(0); }
}
