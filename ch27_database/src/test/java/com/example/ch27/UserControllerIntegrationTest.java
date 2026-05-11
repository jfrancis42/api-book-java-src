package com.example.ch27;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class UserControllerIntegrationTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    void createAndFetchUser() throws Exception {
        mockMvc.perform(post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"login":"alice","email":"alice@example.com"}
                    """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.login").value("alice"));

        mockMvc.perform(get("/users/alice"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.login").value("alice"));
    }

    @Test
    void duplicateLoginReturns409() throws Exception {
        String body = """
            {"login":"bob","email":"bob@example.com"}
            """;
        mockMvc.perform(post("/users").contentType(MediaType.APPLICATION_JSON).content(body))
            .andExpect(status().isCreated());
        mockMvc.perform(post("/users").contentType(MediaType.APPLICATION_JSON).content(body))
            .andExpect(status().isConflict());
    }

    @Test
    void unknownUserReturns404() throws Exception {
        mockMvc.perform(get("/users/nobody"))
            .andExpect(status().isNotFound());
    }
}
