package com.example.ch38;
import java.util.List;
public record SearchResponse<T>(long totalCount, List<T> items) {}
