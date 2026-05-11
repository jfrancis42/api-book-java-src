package com.example.ch31;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class DeleteIssueTest {

    @Autowired MockMvc mockMvc;
    @Autowired IssueRepository issues;

    @BeforeEach
    void seed() {
        issues.save(new Issue(1, "To be deleted"));
    }

    @Test
    void deleteIssueReturns204() throws Exception {
        mockMvc.perform(delete("/issues/1"))
            .andExpect(status().isNoContent());
        assertThat(issues.findAll()).isEmpty();
    }

    @Test
    void deleteNonExistentReturns404() throws Exception {
        mockMvc.perform(delete("/issues/99"))
            .andExpect(status().isNotFound());
    }
}
