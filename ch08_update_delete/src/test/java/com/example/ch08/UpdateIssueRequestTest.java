package com.example.ch08;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;

import static org.assertj.core.api.Assertions.assertThat;

@JsonTest
class UpdateIssueRequestTest {

    @Autowired
    ObjectMapper mapper;

    @Test
    void patchOmitsNullFields() throws Exception {
        var req = new UpdateIssueRequest(
            null, null, "closed", null, null, null);
        String json = mapper.writeValueAsString(req);

        assertThat(json).isEqualTo("{\"state\":\"closed\"}");
    }

    @Test
    void fullUpdateIncludesAllNonNullFields()
            throws Exception {
        var req = new UpdateIssueRequest(
            "New title", "New body",
            "open", null, null, null);
        String json = mapper.writeValueAsString(req);

        assertThat(json).contains(
            "\"title\":\"New title\"");
        assertThat(json).contains(
            "\"body\":\"New body\"");
        assertThat(json).contains("\"state\":\"open\"");
        assertThat(json).doesNotContain("milestone");
    }
}
