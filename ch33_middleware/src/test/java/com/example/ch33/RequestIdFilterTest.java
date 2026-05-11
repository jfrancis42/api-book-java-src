package com.example.ch33;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class RequestIdFilterTest {

    @Autowired MockMvc mockMvc;

    @Test
    void generatesRequestIdWhenAbsent() throws Exception {
        mockMvc.perform(get("/health"))
            .andExpect(status().isOk())
            .andExpect(header().exists("X-Request-Id"));
    }

    @Test
    void echoesClientRequestId() throws Exception {
        mockMvc.perform(get("/health").header("X-Request-Id", "my-trace-id"))
            .andExpect(status().isOk())
            .andExpect(header().string("X-Request-Id", "my-trace-id"));
    }
}
