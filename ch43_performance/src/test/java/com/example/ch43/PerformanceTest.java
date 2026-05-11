package com.example.ch43;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class PerformanceTest {

    @Autowired MockMvc mockMvc;
    @Autowired ObjectMapper mapper;
    @Autowired RepoService service;

    @BeforeEach
    void seed() throws Exception {
        service.resetLoadCount();
        mockMvc.perform(post("/repos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(new Repo("spring-core", "Core framework", 42000))))
            .andExpect(status().isOk());
    }

    @Test
    void cacheHitSkipsLoader() throws Exception {
        // First call — hits loader
        mockMvc.perform(get("/repos/spring-core"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("spring-core"));
        int after1 = service.getLoadCount();

        // Second call — should hit cache, not loader
        mockMvc.perform(get("/repos/spring-core"))
            .andExpect(status().isOk());
        int after2 = service.getLoadCount();

        assertThat(after2).isEqualTo(after1); // no additional loads
    }

    @Test
    void etagHeaderPresent() throws Exception {
        mockMvc.perform(get("/repos/spring-core"))
            .andExpect(status().isOk())
            .andExpect(header().exists("ETag"))
            .andExpect(header().exists("Cache-Control"));
    }

    @Test
    void ifNoneMatchReturns304() throws Exception {
        // Get ETag from first request
        var result = mockMvc.perform(get("/repos/spring-core"))
            .andExpect(status().isOk())
            .andReturn();
        String etag = result.getResponse().getHeader("ETag");
        assertThat(etag).isNotNull();

        // Conditional request returns 304
        mockMvc.perform(get("/repos/spring-core")
                .header("If-None-Match", etag))
            .andExpect(status().isNotModified());
    }

    @Test
    void missingRepo404() throws Exception {
        mockMvc.perform(get("/repos/unknown"))
            .andExpect(status().isNotFound());
    }
}
