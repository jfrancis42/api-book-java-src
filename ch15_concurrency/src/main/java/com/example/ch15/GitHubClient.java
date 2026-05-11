package com.example.ch15;

import java.util.List;

/**
 * Thin interface for testing — real impl would use RestClient.
 */
public interface GitHubClient {
    GitHubUser fetchUser(String username);
    List<GitHubRepo> fetchRepos(String username);
    List<GitHubRepo> fetchStarred(String username);
}
