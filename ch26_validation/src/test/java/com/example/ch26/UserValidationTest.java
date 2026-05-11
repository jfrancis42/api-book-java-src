package com.example.ch26;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
@Import(ValidationExceptionHandler.class)
class UserValidationTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    void rejectsBlankLogin() throws Exception {
        mockMvc.perform(post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"login":"","email":"alice@example.com"}
                    """))
            .andExpect(status().isUnprocessableEntity())
            .andExpect(jsonPath("$.code").value("validation_failed"));
    }

    @Test
    void rejectsBadEmail() throws Exception {
        mockMvc.perform(post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"login":"alice","email":"not-an-email"}
                    """))
            .andExpect(status().isUnprocessableEntity());
    }

    @Test
    void acceptsValidRequest() throws Exception {
        mockMvc.perform(post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"login":"alice","email":"alice@example.com"}
                    """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.login").value("alice"));
    }
}
