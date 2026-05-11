package com.example.ch15;

import java.util.List;

public record UserSummary(
    GitHubUser profile,
    List<GitHubRepo> repos,
    List<GitHubRepo> starred
) {
    public int totalStars() {
        return repos.stream()
            .mapToInt(GitHubRepo::stars)
            .sum();
    }
}
