package com.example.ch10;

public record RateLimitInfo(
    int limit,
    int remaining,
    long resetEpochSeconds,
    int used
) {
    public boolean isExhausted() {
        return remaining == 0;
    }

    public boolean isLow(int threshold) {
        return remaining <= threshold;
    }

    public long secondsUntilReset() {
        long now = System.currentTimeMillis() / 1000;
        return Math.max(0, resetEpochSeconds - now);
    }
}
