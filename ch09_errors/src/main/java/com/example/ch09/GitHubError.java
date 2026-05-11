package com.example.ch09;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record GitHubError(
    String message,
    @JsonProperty("documentation_url")
    String documentationUrl,
    List<FieldError> errors
) {
    public record FieldError(
        String resource,
        String field,
        String code,
        String value
    ) {}
}
