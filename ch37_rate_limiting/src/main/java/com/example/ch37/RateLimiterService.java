package com.example.ch37;
import org.springframework.stereotype.Service;
import java.util.concurrent.ConcurrentHashMap;
@Service
public class RateLimiterService {
    private static final int CAPACITY = 100;
    private static final long WINDOW = 3600L;
    private final ConcurrentHashMap<String, TokenBucket> buckets = new ConcurrentHashMap<>();
    public RateLimitResult check(String key) {
        var bucket = buckets.computeIfAbsent(key, k -> new TokenBucket(CAPACITY, WINDOW));
        boolean allowed = bucket.tryConsume();
        return new RateLimitResult(allowed, bucket.getCapacity(), bucket.getRemaining(), bucket.getResetAt().getEpochSecond());
    }
}
