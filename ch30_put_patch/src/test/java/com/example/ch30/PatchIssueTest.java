package com.example.ch30;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class PatchIssueTest {

    @Autowired MockMvc mockMvc;
    @Autowired IssueRepository issues;

    @BeforeEach
    void seed() {
        issues.save(new Issue(1, "Initial title", "body"));
    }

    @Test
    void closeIssue() throws Exception {
        mockMvc.perform(patch("/issues/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"state":"closed"}
                    """))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.state").value("closed"))
            .andExpect(jsonPath("$.title").value("Initial title"));
    }

    @Test
    void changeTitleOnly() throws Exception {
        mockMvc.perform(patch("/issues/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"title":"New title"}
                    """))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.title").value("New title"))
            .andExpect(jsonPath("$.state").value("open"));
    }

    @Test
    void missingIssueReturns404() throws Exception {
        mockMvc.perform(patch("/issues/99")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
            .andExpect(status().isNotFound());
    }
}
