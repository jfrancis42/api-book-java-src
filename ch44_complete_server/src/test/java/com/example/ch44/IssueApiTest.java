package com.example.ch44;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class IssueApiTest {

    @Autowired MockMvc mockMvc;
    @Autowired ObjectMapper mapper;

    @Test
    void createAndGetIssue() throws Exception {
        // Create
        var result = mockMvc.perform(post("/issues")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(Map.of("title", "Bug found", "body", "Details here"))))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", containsString("/issues/")))
            .andExpect(jsonPath("$.title").value("Bug found"))
            .andExpect(jsonPath("$.state").value("OPEN"))
            .andReturn();

        // Extract id from Location
        String location = result.getResponse().getHeader("Location");
        String id = location.substring(location.lastIndexOf('/') + 1);

        // Get by id
        mockMvc.perform(get("/issues/" + id))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.title").value("Bug found"));
    }

    @Test
    void listAndFilterByState() throws Exception {
        mockMvc.perform(post("/issues")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(Map.of("title", "Open issue", "body", ""))))
            .andExpect(status().isCreated());

        mockMvc.perform(get("/issues").param("state", "OPEN"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))))
            .andExpect(jsonPath("$[0].state").value("OPEN"));
    }

    @Test
    void patchClosesIssue() throws Exception {
        var result = mockMvc.perform(post("/issues")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(Map.of("title", "To close", "body", ""))))
            .andExpect(status().isCreated())
            .andReturn();
        String location = result.getResponse().getHeader("Location");
        String id = location.substring(location.lastIndexOf('/') + 1);

        mockMvc.perform(patch("/issues/" + id)
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(Map.of("state", "CLOSED"))))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.state").value("CLOSED"));
    }

    @Test
    void deleteRemovesIssue() throws Exception {
        var result = mockMvc.perform(post("/issues")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(Map.of("title", "Ephemeral", "body", ""))))
            .andExpect(status().isCreated())
            .andReturn();
        String location = result.getResponse().getHeader("Location");
        String id = location.substring(location.lastIndexOf('/') + 1);

        mockMvc.perform(delete("/issues/" + id))
            .andExpect(status().isNoContent());

        mockMvc.perform(get("/issues/" + id))
            .andExpect(status().isNotFound());
    }

    @Test
    void searchByTitle() throws Exception {
        mockMvc.perform(post("/issues")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(Map.of("title", "NullPointerException in parser", "body", ""))))
            .andExpect(status().isCreated());

        mockMvc.perform(get("/issues/search").param("q", "parser"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))))
            .andExpect(jsonPath("$[0].title", containsString("parser")));
    }

    @Test
    void getUnknownIssue404() throws Exception {
        mockMvc.perform(get("/issues/99999"))
            .andExpect(status().isNotFound());
    }
}
