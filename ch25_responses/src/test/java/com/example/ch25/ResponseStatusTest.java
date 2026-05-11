package com.example.ch25;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest({UserController.class, CreateUserController.class})
class ResponseStatusTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    void getUserReturns200() throws Exception {
        mockMvc.perform(get("/users/alice"))
            .andExpect(status().isOk());
    }

    @Test
    void getUserHasETag() throws Exception {
        mockMvc.perform(get("/users/alice"))
            .andExpect(status().isOk())
            .andExpect(header().exists("ETag"));
    }

    @Test
    void createUserReturns201WithLocation() throws Exception {
        mockMvc.perform(post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"login":"alice","email":"alice@example.com"}
                    """))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", containsString("/users/alice")));
    }

    @Test
    void deleteReturns204() throws Exception {
        mockMvc.perform(delete("/users/alice"))
            .andExpect(status().isNoContent());
    }
}
