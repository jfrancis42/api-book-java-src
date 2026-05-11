package com.example.ch30;
public record IssueResponse(Long id, int number, String title, String state) {
    public static IssueResponse from(Issue i) { return new IssueResponse(i.getId(), i.getNumber(), i.getTitle(), i.getState()); }
}
