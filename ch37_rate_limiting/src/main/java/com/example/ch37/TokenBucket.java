package com.example.ch37;
import java.time.Instant;
import java.util.concurrent.atomic.AtomicInteger;
public class TokenBucket {
    private final int capacity;
    private final long windowSeconds;
    private final AtomicInteger tokens;
    private volatile Instant resetAt;
    public TokenBucket(int capacity, long windowSeconds) {
        this.capacity = capacity; this.windowSeconds = windowSeconds;
        this.tokens = new AtomicInteger(capacity);
        this.resetAt = Instant.now().plusSeconds(windowSeconds);
    }
    public synchronized boolean tryConsume() {
        if (Instant.now().isAfter(resetAt)) {
            tokens.set(capacity);
            resetAt = Instant.now().plusSeconds(windowSeconds);
        }
        return tokens.getAndDecrement() > 0;
    }
    public int getRemaining() { return Math.max(0, tokens.get()); }
    public Instant getResetAt() { return resetAt; }
    public int getCapacity() { return capacity; }
}
