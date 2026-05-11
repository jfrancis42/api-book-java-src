package com.example.ch38;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class SearchTest {

    @Autowired MockMvc mockMvc;
    @Autowired RepoRepository repos;

    @BeforeEach
    void seed() {
        repos.save(new Repo("spring-utils", "Utility library for Spring", "Java", 42));
        repos.save(new Repo("go-tools", "Tools written in Go", "Go", 10));
        repos.save(new Repo("java-demos", "Demo projects", "Java", 5));
    }

    @Test
    void searchByQuery() throws Exception {
        mockMvc.perform(get("/search/repositories").param("q", "spring"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.totalCount").value(1))
            .andExpect(jsonPath("$.items", hasSize(1)));
    }

    @Test
    void filterByLanguage() throws Exception {
        mockMvc.perform(get("/search/repositories").param("language", "Java"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.totalCount").value(2));
    }

    @Test
    void sortByStars() throws Exception {
        mockMvc.perform(get("/search/repositories"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.items[0]").value("spring-utils"));
    }
}
