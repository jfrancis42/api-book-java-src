package com.example.ch07;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@JsonTest
class CreateIssueRequestTest {

    @Autowired
    ObjectMapper mapper;

    @Test
    void serialisesToJson() throws Exception {
        var request = new CreateIssueRequest(
            "Found a bug",
            "It breaks things",
            null,
            List.of("bug"),
            null
        );

        String json = mapper.writeValueAsString(request);

        assertThat(json).contains(
            "\"title\":\"Found a bug\"");
        assertThat(json).contains(
            "\"labels\":[\"bug\"]");
        assertThat(json).doesNotContain("milestone");
        assertThat(json).doesNotContain("assignees");
    }

    @Test
    void simpleConstructorOmitsAllOptionals()
            throws Exception {
        var request = new CreateIssueRequest("Simple");
        String json = mapper.writeValueAsString(request);

        assertThat(json).isEqualTo(
            "{\"title\":\"Simple\"}");
    }

    @Test
    void withAssignees() throws Exception {
        var request = new CreateIssueRequest(
            "Title", null, null, null,
            List.of("alice", "bob"));
        String json = mapper.writeValueAsString(request);

        assertThat(json).contains("\"assignees\"");
        assertThat(json).contains("alice");
        assertThat(json).contains("bob");
        assertThat(json).doesNotContain("labels");
    }
}
