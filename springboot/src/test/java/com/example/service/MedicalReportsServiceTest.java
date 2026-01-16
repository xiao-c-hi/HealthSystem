package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.MedicalReports;
import com.example.mapper.MedicalReportsMapper;
import com.github.pagehelper.PageInfo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

class MedicalReportsServiceTest {

    @Mock
    private MedicalReportsMapper medicalReportsMapper;

    @InjectMocks
    private MedicalReportsService medicalReportsService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * 创建测试用的MedicalReports对象
     */
    private MedicalReports createTestMedicalReport() {
        MedicalReports report = new MedicalReports();
        report.setId(1);
        report.setUserId(100);
        report.setFileName("体检报告.pdf");
        report.setFilePath("/upload/medical/100/体检报告.pdf");
        report.setDate("2025-06-24");
        report.setUserName("testUser");
        return report;
    }

    @Test
    void testUpdateById_Success() {
        // 准备测试数据
        MedicalReports report = createTestMedicalReport();
        report.setFileName("更新后的报告.pdf");

        // 模拟更新操作
        doNothing().when(medicalReportsMapper).updateById(report);

        // 执行测试
        medicalReportsService.updateById(report);

        // 验证方法调用
        verify(medicalReportsMapper, times(1)).updateById(report);
    }

    @Test
    void testDeleteById_Success() {
        // 准备测试数据
        Integer id = 1;

        // 模拟删除操作
        doNothing().when(medicalReportsMapper).deleteById(id);

        // 执行测试
        medicalReportsService.deleteById(id);

        // 验证方法调用
        verify(medicalReportsMapper, times(1)).deleteById(id);
    }

    @Test
    void testDeleteBatch_Success() {
        // 准备测试数据
        List<Integer> ids = Arrays.asList(1, 2, 3);

        // 模拟删除操作
        doNothing().when(medicalReportsMapper).deleteById(anyInt());

        // 执行测试
        medicalReportsService.deleteBatch(ids);

        // 验证方法调用
        verify(medicalReportsMapper, times(3)).deleteById(anyInt());
    }

    @Test
    void testSelectById_Success() {
        // 准备测试数据
        Integer id = 1;
        MedicalReports expectedReport = createTestMedicalReport();

        // 模拟查询操作
        when(medicalReportsMapper.selectById(id)).thenReturn(expectedReport);

        // 执行测试
        MedicalReports result = medicalReportsService.selectById(id);

        // 验证结果
        Assertions.assertEquals(expectedReport, result);
        verify(medicalReportsMapper, times(1)).selectById(id);
    }

    @Test
    void testSelectById_NotFound() {
        // 准备测试数据
        Integer id = 999;

        // 模拟查询操作（返回null）
        when(medicalReportsMapper.selectById(id)).thenReturn(null);

        // 执行测试
        MedicalReports result = medicalReportsService.selectById(id);

        // 验证结果
        Assertions.assertNull(result);
        verify(medicalReportsMapper, times(1)).selectById(id);
    }

    @Test
    void testSelectAll_Success() {
        // 准备测试数据
        MedicalReports condition = new MedicalReports();
        condition.setUserId(100);
        List<MedicalReports> expectedList = Arrays.asList(createTestMedicalReport());

        // 模拟查询操作
        when(medicalReportsMapper.selectAll(condition)).thenReturn(expectedList);

        // 执行测试
        List<MedicalReports> result = medicalReportsService.selectAll(condition);

        // 验证结果
        Assertions.assertEquals(expectedList.size(), result.size());
        verify(medicalReportsMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectAll_EmptyResult() {
        // 准备测试数据
        MedicalReports condition = new MedicalReports();

        // 模拟查询操作（返回空列表）
        when(medicalReportsMapper.selectAll(condition)).thenReturn(List.of());

        // 执行测试
        List<MedicalReports> result = medicalReportsService.selectAll(condition);

        // 验证结果
        Assertions.assertTrue(result.isEmpty());
        verify(medicalReportsMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectPage_Success() {
        // 准备测试数据
        MedicalReports condition = new MedicalReports();
        int pageNum = 1;
        int pageSize = 10;
        List<MedicalReports> reportList = Arrays.asList(createTestMedicalReport());
        PageInfo<MedicalReports> expectedPageInfo = new PageInfo<>(reportList);

        // 模拟分页查询
        when(medicalReportsMapper.selectAll(condition)).thenReturn(reportList);

        // 执行测试
        PageInfo<MedicalReports> result = medicalReportsService.selectPage(condition, pageNum, pageSize);

        // 验证结果
        Assertions.assertEquals(expectedPageInfo.getList().size(), result.getList().size());
        verify(medicalReportsMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectPage_EmptyResult() {
        // 准备测试数据
        MedicalReports condition = new MedicalReports();
        int pageNum = 1;
        int pageSize = 10;

        // 模拟分页查询（返回空列表）
        when(medicalReportsMapper.selectAll(condition)).thenReturn(List.of());

        // 执行测试
        PageInfo<MedicalReports> result = medicalReportsService.selectPage(condition, pageNum, pageSize);

        // 验证结果
        Assertions.assertTrue(result.getList().isEmpty());
        verify(medicalReportsMapper, times(1)).selectAll(condition);
    }
}