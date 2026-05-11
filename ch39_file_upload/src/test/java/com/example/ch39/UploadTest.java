package com.example.ch39;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class UploadTest {

    @Autowired MockMvc mockMvc;

    @Test
    void uploadPng() throws Exception {
        var file = new MockMultipartFile("file", "avatar.png", "image/png", new byte[]{1, 2, 3});
        mockMvc.perform(multipart("/upload").file(file))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.filename").value("avatar.png"))
            .andExpect(jsonPath("$.contentType").value("image/png"));
    }

    @Test
    void rejectsEmptyFile() throws Exception {
        var file = new MockMultipartFile("file", "empty.png", "image/png", new byte[0]);
        mockMvc.perform(multipart("/upload").file(file))
            .andExpect(status().isBadRequest());
    }

    @Test
    void rejectsNonImageType() throws Exception {
        var file = new MockMultipartFile("file", "evil.exe", "application/octet-stream", new byte[]{1, 2, 3});
        mockMvc.perform(multipart("/upload").file(file))
            .andExpect(status().isUnprocessableEntity());
    }
}
