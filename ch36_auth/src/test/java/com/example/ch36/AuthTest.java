package com.example.ch36;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class AuthTest {

    @Autowired MockMvc mockMvc;
    @Autowired TokenService tokenService;

    @Test
    void publicEndpointAccessible() throws Exception {
        mockMvc.perform(get("/public/hello"))
            .andExpect(status().isOk())
            .andExpect(content().string("public"));
    }

    @Test
    void privateEndpointRequiresAuth() throws Exception {
        mockMvc.perform(get("/private/hello"))
            .andExpect(status().is4xxClientError()); // 401 or 403
    }

    @Test
    void authenticatedRequestSucceeds() throws Exception {
        String token = tokenService.issue("alice");
        mockMvc.perform(get("/private/hello")
                .header("Authorization", "Bearer " + token))
            .andExpect(status().isOk())
            .andExpect(content().string("hello alice"));
    }
}
