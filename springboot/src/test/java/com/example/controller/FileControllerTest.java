package com.example.controller;

import cn.hutool.core.io.FileUtil;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.io.File;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(properties = {
        "file.storage.path=./target/test-files/",
        "fileBaseUrl=http://localhost:8080"
})
class FileControllerTest {

    @Autowired
    private MockMvc mockMvc;

    FileController fileController = new FileController();

    @Value("${file.storage.path}")
    private String testFilePath;

    @BeforeEach
    void setUp() {
        // 确保测试目录存在
        new File(testFilePath).mkdirs();
    }

    @AfterEach
    void tearDown() {
        // 清理测试文件
        FileUtil.del(testFilePath);
    }

    @Test
    void testDownload() {
        fileController.download("fileName", null);
    }

    @Test
    void uploadFile_Success() throws Exception {
        MockMultipartFile file = new MockMultipartFile(
                "file",
                "test.txt",
                "text/plain",
                "Hello World".getBytes()
        );

        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.multipart("/files/upload")
                        .file(file))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value("200"))
                .andExpect(jsonPath("$.data").isString())
                .andReturn();

        String responseUrl = result.getResponse().getContentAsString();
        assert responseUrl.contains("/files/download/");
        assert responseUrl.contains("test.txt");
    }

    @Test
    void downloadFile_NotFound() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/files/download/nonexistent.txt"))
                .andExpect(status().isOk())
                .andExpect(content().bytes(new byte[0]));
    }

    @Test
    void uploadFile_EmptyFile() throws Exception {
        MockMultipartFile emptyFile = new MockMultipartFile(
                "file",
                "empty.txt",
                "text/plain",
                new byte[0]
        );

        mockMvc.perform(MockMvcRequestBuilders.multipart("/files/upload")
                        .file(emptyFile))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value("200"));
    }
}