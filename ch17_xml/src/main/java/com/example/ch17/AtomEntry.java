package com.example.ch17;

public record AtomEntry(
    String id,
    String title,
    String updated,
    AtomAuthor author
) {}
