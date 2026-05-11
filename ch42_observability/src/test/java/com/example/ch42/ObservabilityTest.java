package com.example.ch42;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ObservabilityTest {

    @Autowired MockMvc mockMvc;
    @Autowired ObjectMapper mapper;

    @Test
    void healthEndpointReturnsUp() throws Exception {
        mockMvc.perform(get("/actuator/health"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.status").value("UP"));
    }

    @Test
    void prometheusEndpointReturnsMetrics() throws Exception {
        mockMvc.perform(get("/actuator/prometheus"))
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("jvm_memory_used_bytes")));
    }

    @Test
    void searchCounterIncrementsOnSearch() throws Exception {
        // Seed a repo
        mockMvc.perform(post("/repos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(Map.of("name", "spring-core"))))
            .andExpect(status().isOk());

        // Search triggers counter
        mockMvc.perform(get("/repos/search").param("q", "spring"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(1)));

        // Verify counter appears in metrics
        mockMvc.perform(get("/actuator/metrics/api.search.count"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.measurements[0].value").value(greaterThanOrEqualTo(1.0)));
    }

    @Test
    void searchTimerRecordsTime() throws Exception {
        mockMvc.perform(get("/repos/search").param("q", "anything"))
            .andExpect(status().isOk());

        mockMvc.perform(get("/actuator/metrics/api.search.duration"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.measurements").isArray());
    }
}
