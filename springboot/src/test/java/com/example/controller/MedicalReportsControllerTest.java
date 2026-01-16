package com.example.controller;

import cn.hutool.core.io.FileUtil;
import com.example.common.Result;
import com.example.entity.MedicalReports;
import com.example.service.MedicalReportsService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.pagehelper.PageInfo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
@SpringBootTest
class MedicalReportsControllerTest {

    private MockMvc mockMvc;

    @Mock
    private MedicalReportsService medicalReportsService;

    @InjectMocks
    private MedicalReportsController medicalReportsController;

    @Value("${file.upload.path:./files/medical/}")
    private String uploadPath;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        // 初始化MockMvc
        mockMvc = MockMvcBuilders.standaloneSetup(medicalReportsController).build();

        // 注入配置文件中的值
        ReflectionTestUtils.setField(medicalReportsController, "uploadPath", uploadPath);
        ReflectionTestUtils.setField(medicalReportsController, "fileBaseUrl", "http://localhost:8080");

        // 确保上传目录存在
        new File(uploadPath).mkdirs();
    }

    @Test
    void testAdd() throws Exception {
        MedicalReports report = new MedicalReports();
        report.setUserId(1);
        report.setFileName("report.pdf");

        mockMvc.perform(post("/medicalReports/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(report)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.msg").value("请求成功"));
    }

    @Test
    void testDownloadFileNotFound() throws Exception {
        mockMvc.perform(get("/medicalReports/download/{fileName}", "non-existent.file"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testUpdate() throws Exception {
        MedicalReports report = new MedicalReports();
        report.setId(1);
        report.setFileName("updated.pdf");

        mockMvc.perform(put("/medicalReports/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(report)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void testDelete() throws Exception {
        mockMvc.perform(delete("/medicalReports/delete/{id}", 1))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void testBatchDelete() throws Exception {
        mockMvc.perform(delete("/medicalReports/delete/batch")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Arrays.asList(1, 2, 3))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void testSelectById() throws Exception {
        MedicalReports report = new MedicalReports();
        report.setId(1);
        report.setFileName("report.pdf");

        when(medicalReportsService.selectById(1)).thenReturn(report);

        mockMvc.perform(get("/medicalReports/selectById/{id}", 1))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(1))
                .andExpect(jsonPath("$.data.fileName").value("report.pdf"));
    }

    @Test
    void testUploadFile() throws Exception {
        // 创建模拟文件
        MockMultipartFile file = new MockMultipartFile(
                "file",
                "test.pdf",
                "application/pdf",
                "PDF content".getBytes()
        );

        // 执行上传请求
        mockMvc.perform(multipart("/medicalReports/upload")
                        .file(file))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.fileName").exists())
                .andExpect(jsonPath("$.data.filePath").exists());
    }

    // 测试selectAll方法 - 无参数查询
    @Test
    void selectAll_shouldReturnAllRecords() throws Exception {
        // 模拟数据
        MedicalReports report1 = new MedicalReports();
        report1.setId(1);
        report1.setFileName("报告1.pdf");

        MedicalReports report2 = new MedicalReports();
        report2.setId(2);
        report2.setFileName("报告2.pdf");

        // 模拟服务层返回
        Mockito.when(medicalReportsService.selectAll(Mockito.any(MedicalReports.class)))
                .thenReturn(Arrays.asList(report1, report2));

        // 执行请求并验证
        mockMvc.perform(get("/medicalReports/selectAll"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value("200"))
                .andExpect(jsonPath("$.data.length()").value(2))
                .andExpect(jsonPath("$.data[0].id").value(1))
                .andExpect(jsonPath("$.data[1].id").value(2));
    }

    // 测试selectPage方法 - 基本分页
    @Test
    void selectPage_shouldReturnPagedData() throws Exception {
        // 模拟分页数据
        MedicalReports report = new MedicalReports();
        report.setId(1);
        report.setUserName("张三");

        PageInfo<MedicalReports> pageInfo = new PageInfo<>();
        pageInfo.setList(Collections.singletonList(report));
        pageInfo.setPageNum(1);
        pageInfo.setPageSize(10);
        pageInfo.setTotal(1);

        // 模拟服务层返回
        Mockito.when(medicalReportsService.selectPage(Mockito.any(), Mockito.eq(1), Mockito.eq(10)))
                .thenReturn(pageInfo);

        // 执行请求并验证
        mockMvc.perform(get("/medicalReports/selectPage")
                        .param("pageNum", "1")
                        .param("pageSize", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value("200"))
                .andExpect(jsonPath("$.data.list.length()").value(1))
                .andExpect(jsonPath("$.data.pageNum").value(1))
                .andExpect(jsonPath("$.data.pageSize").value(10))
                .andExpect(jsonPath("$.data.total").value(1));
    }

    // 测试selectPage方法 - 空数据
    @Test
    void selectPage_noData_shouldReturnEmptyList() throws Exception {
        // 模拟空分页数据
        PageInfo<MedicalReports> pageInfo = new PageInfo<>();
        pageInfo.setList(Collections.emptyList());
        pageInfo.setTotal(0);

        Mockito.when(medicalReportsService.selectPage(Mockito.any(), Mockito.anyInt(), Mockito.anyInt()))
                .thenReturn(pageInfo);

        // 执行请求
        mockMvc.perform(get("/medicalReports/selectPage"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.list.length()").value(0))
                .andExpect(jsonPath("$.data.total").value(0));
    }
}