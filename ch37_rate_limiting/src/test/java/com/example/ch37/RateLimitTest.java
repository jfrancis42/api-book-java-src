package com.example.ch37;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class RateLimitTest {

    @Autowired MockMvc mockMvc;

    @Test
    void rateLimitHeadersPresent() throws Exception {
        mockMvc.perform(get("/health"))
            .andExpect(status().isOk())
            .andExpect(header().string("X-RateLimit-Limit", notNullValue()))
            .andExpect(header().string("X-RateLimit-Remaining", notNullValue()));
    }

    @Test
    void tokenBucketDecrementsOnConsume() {
        var bucket = new TokenBucket(3, 3600);
        org.assertj.core.api.Assertions.assertThat(bucket.tryConsume()).isTrue();
        org.assertj.core.api.Assertions.assertThat(bucket.getRemaining()).isEqualTo(2);
        bucket.tryConsume();
        bucket.tryConsume();
        org.assertj.core.api.Assertions.assertThat(bucket.tryConsume()).isFalse();
    }
}
