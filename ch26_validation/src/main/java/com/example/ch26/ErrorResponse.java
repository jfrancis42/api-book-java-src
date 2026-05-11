package com.example.ch26;
import java.util.List;
public record ErrorResponse(String code, List<String> errors) {}
