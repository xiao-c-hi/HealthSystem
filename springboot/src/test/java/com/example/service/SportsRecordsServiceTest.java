package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.SportsRecords;
import com.example.mapper.SportsRecordsMapper;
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

class SportsRecordsServiceTest {

    @Mock
    private SportsRecordsMapper sportsRecordsMapper;

    @InjectMocks
    private SportsRecordsService sportsRecordsService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * 创建测试用的SportsRecords对象
     */
    private SportsRecords createTestSportsRecord() {
        SportsRecords record = new SportsRecords();
        record.setId(1);
        record.setUserId(100);
        record.setType("跑步");
        record.setDuring(30);
        record.setDistance(5.0);
        record.setCalorie(300.5);
        record.setDate("2025-06-24");
        record.setUserName("testUser");
        return record;
    }

    /**
     * 创建测试用的统计结果对象
     */
    private SportsRecords createTestStatistics() {
        SportsRecords statistics = new SportsRecords();
        statistics.setUserId(100);
        statistics.setTotalDuring(150);
        statistics.setTotalDistance(25.0);
        statistics.setTotalCalorie(1502.5);
        return statistics;
    }

    @Test
    void testUpdateById_Success() {
        // 准备测试数据
        SportsRecords record = createTestSportsRecord();
        record.setDuring(45); // 更新运动时长

        // 模拟更新操作
        doNothing().when(sportsRecordsMapper).updateById(record);

        // 执行测试
        sportsRecordsService.updateById(record);

        // 验证方法调用
        verify(sportsRecordsMapper, times(1)).updateById(record);
    }

    @Test
    void testDeleteById_Success() {
        // 准备测试数据
        Integer id = 1;

        // 模拟删除操作
        doNothing().when(sportsRecordsMapper).deleteById(id);

        // 执行测试
        sportsRecordsService.deleteById(id);

        // 验证方法调用
        verify(sportsRecordsMapper, times(1)).deleteById(id);
    }

    @Test
    void testDeleteBatch_Success() {
        // 准备测试数据
        List<Integer> ids = Arrays.asList(1, 2, 3);

        // 模拟删除操作
        doNothing().when(sportsRecordsMapper).deleteById(anyInt());

        // 执行测试
        sportsRecordsService.deleteBatch(ids);

        // 验证方法调用
        verify(sportsRecordsMapper, times(3)).deleteById(anyInt());
    }

    @Test
    void testSelectById_Success() {
        // 准备测试数据
        Integer id = 1;
        SportsRecords expectedRecord = createTestSportsRecord();

        // 模拟查询操作
        when(sportsRecordsMapper.selectById(id)).thenReturn(expectedRecord);

        // 执行测试
        SportsRecords result = sportsRecordsService.selectById(id);

        // 验证结果
        Assertions.assertEquals(expectedRecord, result);
        verify(sportsRecordsMapper, times(1)).selectById(id);
    }

    @Test
    void testSelectById_NotFound() {
        // 准备测试数据
        Integer id = 999;

        // 模拟查询操作（返回null）
        when(sportsRecordsMapper.selectById(id)).thenReturn(null);

        // 执行测试
        SportsRecords result = sportsRecordsService.selectById(id);

        // 验证结果
        Assertions.assertNull(result);
        verify(sportsRecordsMapper, times(1)).selectById(id);
    }

    @Test
    void testSelectAll_Success() {
        // 准备测试数据
        SportsRecords condition = new SportsRecords();
        condition.setUserId(100);
        List<SportsRecords> expectedList = Arrays.asList(createTestSportsRecord());

        // 模拟查询操作
        when(sportsRecordsMapper.selectAll(condition)).thenReturn(expectedList);

        // 执行测试
        List<SportsRecords> result = sportsRecordsService.selectAll(condition);

        // 验证结果
        Assertions.assertEquals(expectedList.size(), result.size());
        verify(sportsRecordsMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectAll_EmptyResult() {
        // 准备测试数据
        SportsRecords condition = new SportsRecords();

        // 模拟查询操作（返回空列表）
        when(sportsRecordsMapper.selectAll(condition)).thenReturn(List.of());

        // 执行测试
        List<SportsRecords> result = sportsRecordsService.selectAll(condition);

        // 验证结果
        Assertions.assertTrue(result.isEmpty());
        verify(sportsRecordsMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectPage_Success() {
        // 准备测试数据
        SportsRecords condition = new SportsRecords();
        int pageNum = 1;
        int pageSize = 10;
        List<SportsRecords> recordList = Arrays.asList(createTestSportsRecord());
        PageInfo<SportsRecords> expectedPageInfo = new PageInfo<>(recordList);

        // 模拟分页查询
        when(sportsRecordsMapper.selectAll(condition)).thenReturn(recordList);

        // 执行测试
        PageInfo<SportsRecords> result = sportsRecordsService.selectPage(condition, pageNum, pageSize);

        // 验证结果
        Assertions.assertEquals(expectedPageInfo.getList().size(), result.getList().size());
        verify(sportsRecordsMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectPage_EmptyResult() {
        // 准备测试数据
        SportsRecords condition = new SportsRecords();
        int pageNum = 1;
        int pageSize = 10;

        // 模拟分页查询（返回空列表）
        when(sportsRecordsMapper.selectAll(condition)).thenReturn(List.of());

        // 执行测试
        PageInfo<SportsRecords> result = sportsRecordsService.selectPage(condition, pageNum, pageSize);

        // 验证结果
        Assertions.assertTrue(result.getList().isEmpty());
        verify(sportsRecordsMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectWeeklyStatistics_Success() {
        // 准备测试数据
        Integer userId = 100;
        SportsRecords expectedStatistics = createTestStatistics();

        // 模拟查询操作
        when(sportsRecordsMapper.selectWeeklyStatistics(userId)).thenReturn(expectedStatistics);

        // 执行测试
        SportsRecords result = sportsRecordsService.selectWeeklyStatistics(userId);

        // 验证结果
        Assertions.assertEquals(expectedStatistics, result);
        verify(sportsRecordsMapper, times(1)).selectWeeklyStatistics(userId);
    }

    @Test
    void testSelectWeeklyStatistics_NoData() {
        // 准备测试数据
        Integer userId = 100;

        // 模拟查询操作（返回null）
        when(sportsRecordsMapper.selectWeeklyStatistics(userId)).thenReturn(null);

        // 执行测试
        SportsRecords result = sportsRecordsService.selectWeeklyStatistics(userId);

        // 验证结果（返回null或空对象取决于DAO层实现）
        Assertions.assertNull(result);
        verify(sportsRecordsMapper, times(1)).selectWeeklyStatistics(userId);
    }

    @Test
    void testSelectMonthlyStatistics_Success() {
        // 准备测试数据
        Integer userId = 100;
        SportsRecords expectedStatistics = createTestStatistics();

        // 模拟查询操作
        when(sportsRecordsMapper.selectMonthlyStatistics(userId)).thenReturn(expectedStatistics);

        // 执行测试
        SportsRecords result = sportsRecordsService.selectMonthlyStatistics(userId);

        // 验证结果
        Assertions.assertEquals(expectedStatistics, result);
        verify(sportsRecordsMapper, times(1)).selectMonthlyStatistics(userId);
    }

    @Test
    void testSelectMonthlyStatistics_NoData() {
        // 准备测试数据
        Integer userId = 100;

        // 模拟查询操作（返回null）
        when(sportsRecordsMapper.selectMonthlyStatistics(userId)).thenReturn(null);

        // 执行测试
        SportsRecords result = sportsRecordsService.selectMonthlyStatistics(userId);

        // 验证结果（返回null或空对象取决于DAO层实现）
        Assertions.assertNull(result);
        verify(sportsRecordsMapper, times(1)).selectMonthlyStatistics(userId);
    }
}