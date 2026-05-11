package com.example.ch24;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(RepoController.class)
class RepoControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    void listRepos() throws Exception {
        mockMvc.perform(get("/users/alice/repos"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$").isArray());
    }

    @Test
    void getRepo() throws Exception {
        mockMvc.perform(get("/users/alice/repos/hello-world"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("hello-world"))
            .andExpect(jsonPath("$.fullName").value("alice/hello-world"));
    }
}
