package com.example.ch32;
import java.util.List;
public record ApiErrorResponse(String code, String message, List<String> errors) {
    public static ApiErrorResponse of(String code, String message) {
        return new ApiErrorResponse(code, message, List.of());
    }
}
