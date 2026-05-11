package com.example.ch27;
public record UserResponse(Long id, String login, String email, int publicRepos) {
    public static UserResponse from(User u) {
        return new UserResponse(u.getId(), u.getLogin(), u.getEmail(), 0);
    }
}
