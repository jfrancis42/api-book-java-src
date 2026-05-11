package com.example.ch29;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class IssueCreationTest {

    @Autowired MockMvc mockMvc;
    @Autowired UserRepository users;
    @Autowired RepoRepository repos;

    @BeforeEach
    void seed() {
        var u = users.save(new User("alice", "alice@example.com"));
        repos.save(new Repo(u, "code"));
    }

    @Test
    void createIssue() throws Exception {
        mockMvc.perform(post("/repos/alice/code/issues")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"title":"Bug found","body":"Steps to reproduce"}
                    """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.number").value(1))
            .andExpect(jsonPath("$.title").value("Bug found"))
            .andExpect(header().string("Location", containsString("/repos/alice/code/issues/1")));
    }

    @Test
    void unknownRepoReturns404() throws Exception {
        mockMvc.perform(post("/repos/alice/missing/issues")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"title":"Bug"}
                    """))
            .andExpect(status().isNotFound());
    }
}
