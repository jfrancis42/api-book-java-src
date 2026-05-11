package com.example.ch22;

import java.util.List;

public record UserSummary(
    GitHubUser profile,
    List<GitHubRepo> repos
) {
    public int totalStars() {
        return repos.stream()
            .mapToInt(GitHubRepo::stars)
            .sum();
    }
}
