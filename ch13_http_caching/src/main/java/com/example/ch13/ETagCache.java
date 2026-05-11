package com.example.ch13;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class ETagCache {

    private record Entry<T>(String etag, T value) {}

    private final ConcurrentHashMap<
        String, Entry<?>> store =
            new ConcurrentHashMap<>();

    @SuppressWarnings("unchecked")
    public <T> Optional<CacheEntry<T>> get(String key) {
        var entry = (Entry<T>) store.get(key);
        if (entry == null) return Optional.empty();
        return Optional.of(
            new CacheEntry<>(
                entry.etag(), entry.value()));
    }

    public <T> void put(
            String key, String etag, T value) {
        store.put(key, new Entry<>(etag, value));
    }

    public record CacheEntry<T>(String etag, T value) {}
}
