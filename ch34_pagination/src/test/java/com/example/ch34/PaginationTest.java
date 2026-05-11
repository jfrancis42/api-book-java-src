package com.example.ch34;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class PaginationTest {

    @Autowired MockMvc mockMvc;
    @Autowired ItemRepository items;

    @BeforeEach
    void seed() {
        for (int i = 1; i <= 5; i++) {
            items.save(new Item("Item " + i, "cat"));
        }
    }

    @Test
    void returnsFirstPage() throws Exception {
        mockMvc.perform(get("/items").param("per_page", "2").param("page", "1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(2)))
            .andExpect(header().string("X-Total-Count", "5"))
            .andExpect(header().string("Link", containsString("rel=\"next\"")));
    }

    @Test
    void lastPageHasNoNextLink() throws Exception {
        mockMvc.perform(get("/items").param("per_page", "3").param("page", "2"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(2)))
            .andExpect(header().string("Link", not(containsString("rel=\"next\""))));
    }

    @Test
    void totalCountHeader() throws Exception {
        mockMvc.perform(get("/items"))
            .andExpect(status().isOk())
            .andExpect(header().string("X-Total-Count", "5"));
    }
}
