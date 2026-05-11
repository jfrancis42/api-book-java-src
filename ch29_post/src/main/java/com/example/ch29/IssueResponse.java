package com.example.ch29;
public record IssueResponse(Long id, int number, String title, String body, String state) {
    public static IssueResponse from(Issue i) {
        return new IssueResponse(i.getId(), i.getNumber(), i.getTitle(), i.getBody(), i.getState());
    }
}
