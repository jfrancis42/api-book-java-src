package com.example.ch21;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public record Page<T>(
    List<T> content,
    int totalCount,
    int pageNumber,
    int pageSize
) {
    public boolean hasMore() {
        return (long) pageNumber * pageSize
            < totalCount;
    }

    public int totalPages() {
        if (pageSize == 0) return 0;
        return (totalCount + pageSize - 1) / pageSize;
    }

    public <R> Page<R> map(Function<T, R> mapper) {
        return new Page<>(
            content.stream()
                .map(mapper)
                .collect(Collectors.toList()),
            totalCount,
            pageNumber,
            pageSize
        );
    }
}
