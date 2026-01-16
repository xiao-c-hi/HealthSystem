package com.example.controller;

import com.example.common.Result;
import com.example.entity.SportsRecords;
import com.example.service.SportsRecordsService;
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

class SportsRecordsControllerTest {

    @Mock
    private SportsRecordsService sportsRecordsService;

    @InjectMocks
    private SportsRecordsController sportsRecordsController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // 创建测试用的运动记录对象
    private SportsRecords createTestSportsRecord() {
        SportsRecords record = new SportsRecords();
        record.setId(1);
        record.setUserId(1001);
        record.setType("跑步");
        record.setDuring(30);
        record.setDistance(5.0);
        record.setCalorie(300.0);
        record.setDate("2025-06-24");
        record.setUserName("测试用户");
        return record;
    }

    // 创建测试用的统计结果对象
    private SportsRecords createTestStatistics() {
        SportsRecords statistics = new SportsRecords();
        statistics.setTotalDuring(180);
        statistics.setTotalDistance(30.0);
        statistics.setTotalCalorie(1800.0);
        return statistics;
    }

    @Test
    void testAdd() {
        SportsRecords record = createTestSportsRecord();

        Result result = sportsRecordsController.add(record);

        verify(sportsRecordsService, times(1)).add(record);
        assertSuccessResult(result);
    }

    @Test
    void testUpdate() {
        SportsRecords record = createTestSportsRecord();

        Result result = sportsRecordsController.update(record);

        verify(sportsRecordsService, times(1)).updateById(record);
        assertSuccessResult(result);
    }

    @Test
    void testDelete() {
        Result result = sportsRecordsController.delete(1);

        verify(sportsRecordsService, times(1)).deleteById(1);
        assertSuccessResult(result);
    }

    @Test
    void testDelete2() {
        List<Integer> ids = Arrays.asList(1, 2, 3);
        Result result = sportsRecordsController.delete(ids);

        verify(sportsRecordsService, times(1)).deleteBatch(ids);
        assertSuccessResult(result);
    }

    @Test
    void testSelectById() {
        SportsRecords expected = createTestSportsRecord();
        when(sportsRecordsService.selectById(1)).thenReturn(expected);

        Result result = sportsRecordsController.selectById(1);

        verify(sportsRecordsService, times(1)).selectById(1);
        assertSuccessResultWithData(result, expected);
    }

    @Test
    void testSelectAll() {
        List<SportsRecords> expected = Arrays.asList(createTestSportsRecord());
        when(sportsRecordsService.selectAll(any())).thenReturn(expected);

        Result result = sportsRecordsController.selectAll(new SportsRecords());

        verify(sportsRecordsService, times(1)).selectAll(any());
        assertSuccessResultWithData(result, expected);
    }

    @Test
    void testSelectPage() {
        List<SportsRecords> records = Arrays.asList(createTestSportsRecord());
        PageInfo<SportsRecords> expected = new PageInfo<>(records);
        when(sportsRecordsService.selectPage(any(), anyInt(), anyInt())).thenReturn(expected);

        Result result = sportsRecordsController.selectPage(new SportsRecords(), 1, 10);

        verify(sportsRecordsService, times(1)).selectPage(any(), anyInt(), anyInt());
        assertSuccessResultWithData(result, expected);
    }

    @Test
    void testWeeklyStatistics() {
        Integer userId = 1001;
        SportsRecords expected = createTestStatistics();
        when(sportsRecordsService.selectWeeklyStatistics(userId)).thenReturn(expected);

        Result result = sportsRecordsController.weeklyStatistics(userId);

        verify(sportsRecordsService, times(1)).selectWeeklyStatistics(userId);
        assertSuccessResultWithData(result, expected);
    }

    @Test
    void testMonthlyStatistics() {
        Integer userId = 1001;
        SportsRecords expected = createTestStatistics();
        when(sportsRecordsService.selectMonthlyStatistics(userId)).thenReturn(expected);

        Result result = sportsRecordsController.monthlyStatistics(userId);

        verify(sportsRecordsService, times(1)).selectMonthlyStatistics(userId);
        assertSuccessResultWithData(result, expected);
    }

    // 辅助断言方法
    private void assertSuccessResult(Result result) {
        Assertions.assertNotNull(result);
        Assertions.assertEquals("200", result.getCode());
        Assertions.assertEquals("请求成功", result.getMsg());
        Assertions.assertNull(result.getData());
    }

    private void assertSuccessResultWithData(Result result, Object expectedData) {
        Assertions.assertNotNull(result);
        Assertions.assertEquals("200", result.getCode());
        Assertions.assertEquals("请求成功", result.getMsg());
        Assertions.assertEquals(expectedData, result.getData());
    }

    private void assertErrorResult(Result result, String expectedCode, String expectedMsg) {
        Assertions.assertNotNull(result);
        Assertions.assertEquals(expectedCode, result.getCode());
        Assertions.assertEquals(expectedMsg, result.getMsg());
        Assertions.assertNull(result.getData());
    }
}