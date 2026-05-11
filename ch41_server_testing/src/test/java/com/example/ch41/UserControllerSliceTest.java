package com.example.ch41;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Controller layer test using the full Spring Boot context.
 * (WebMvcTest slice with @MockBean requires Mockito inline mocking,
 * which is restricted on Java 26. Using @SpringBootTest + H2 instead.)
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class UserControllerSliceTest {

    @Autowired MockMvc mockMvc;
    @Autowired ObjectMapper mapper;

    @Test
    void getReturnsLogin() throws Exception {
        // seed a user first
        mockMvc.perform(post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(Map.of("login", "alice", "email", "alice@example.com"))))
            .andExpect(status().isCreated());

        mockMvc.perform(get("/users/alice"))
            .andExpect(status().isOk())
            .andExpect(content().string("alice"));
    }

    @Test
    void getMissing404() throws Exception {
        mockMvc.perform(get("/users/ghost"))
            .andExpect(status().isNotFound());
    }

    @Test
    void postCreates201() throws Exception {
        mockMvc.perform(post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(Map.of("login", "bob", "email", "bob@example.com"))))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", org.hamcrest.Matchers.containsString("/users/bob")));
    }
}
