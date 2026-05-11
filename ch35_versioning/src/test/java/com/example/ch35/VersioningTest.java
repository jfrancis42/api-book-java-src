package com.example.ch35;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@WebMvcTest({UserControllerV1.class, UserControllerV2.class})
class VersioningTest {
    @Autowired MockMvc mockMvc;
    @Test
    void v1DoesNotExposePublicRepos() throws Exception {
        mockMvc.perform(get("/v1/users/alice"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.publicRepos").doesNotExist())
            .andExpect(jsonPath("$.login").value("alice"));
    }
    @Test
    void v2ExposesPublicRepos() throws Exception {
        mockMvc.perform(get("/v2/users/alice"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.publicRepos").exists())
            .andExpect(jsonPath("$.publicRepos").value(5));
    }
}
