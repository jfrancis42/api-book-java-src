package com.example.ch19;

import com.fasterxml.jackson.annotation.JsonProperty;

public record TokenResponse(
    @JsonProperty("access_token")
    String accessToken,
    @JsonProperty("token_type") String tokenType,
    String scope,
    String error,
    @JsonProperty("error_description")
    String errorDescription
) {
    public boolean isSuccess() {
        return accessToken != null;
    }

    public boolean isPending() {
        return "authorization_pending".equals(error);
    }

    public boolean isExpired() {
        return "expired_token".equals(error);
    }

    public boolean isSlowDown() {
        return "slow_down".equals(error);
    }
}
