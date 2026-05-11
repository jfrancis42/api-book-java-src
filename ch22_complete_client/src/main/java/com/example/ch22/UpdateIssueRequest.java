package com.example.ch22;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record UpdateIssueRequest(
    String title,
    String body,
    String state,
    String milestone,
    List<String> labels,
    List<String> assignees
) {}
