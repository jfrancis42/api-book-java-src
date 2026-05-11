package com.example.ch21;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record ApiPage<T>(
    @JsonProperty("total_count") int totalCount,
    @JsonProperty("incomplete_results")
    Boolean incompleteResults,
    List<T> items
) {}
