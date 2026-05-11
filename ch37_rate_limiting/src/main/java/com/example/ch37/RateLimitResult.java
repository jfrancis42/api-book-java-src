package com.example.ch37;
public record RateLimitResult(boolean allowed, int limit, int remaining, long resetEpoch) {}
