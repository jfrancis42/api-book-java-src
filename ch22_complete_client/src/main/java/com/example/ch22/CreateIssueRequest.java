package com.example.ch22;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record CreateIssueRequest(
    String title,
    String body,
    String milestone,
    List<String> labels,
    List<String> assignees
) {
    public CreateIssueRequest(String title) {
        this(title, null, null, null, null);
    }
}
