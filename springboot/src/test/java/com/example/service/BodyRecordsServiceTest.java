package com.example.service;

import com.example.entity.BodyRecords;
import com.example.exception.CustomException;
import com.example.mapper.BodyRecordsMapper;
import com.github.pagehelper.PageInfo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

import static org.mockito.Mockito.*;

class BodyRecordsServiceTest {

    @Mock
    private BodyRecordsMapper bodyRecordsMapper;

    @InjectMocks
    private BodyRecordsService bodyRecordsService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // 创建测试用的BodyRecords对象
    private BodyRecords createTestBodyRecords() {
        BodyRecords records = new BodyRecords();
        records.setUserId(1);                 // 用户ID
        records.setHeight(175.0);             // 身高(cm)
        records.setWeight(65.5);              // 体重(kg)
        records.setBodyWater(55.0);           // 身体总水分(%)
        records.setProtein(18.0);             // 蛋白质(%)
        records.setFat(20.5);                 // 脂肪(kg)
        records.setMuscle(35.2);              // 肌肉(kg)
        records.setBasalMetabolism(1700.0);   // 基础代谢率(kcal)
        records.setVisceralFat(5);            // 内脏脂肪等级
        records.setRecordDate("2025-06-24");  // 记录日期
        records.setUserName("testUser");      // 用户名
        records.setDerivedData(31.3);
        records.setBMI(21.4);
        records.setBodyScore(82.0);
        return records;
    }

    @Test
    void testAdd_DuplicateRecord() {
        // 准备测试数据
        BodyRecords records = createTestBodyRecords();
        records.setId(null); // 确保是新记录

        // 模拟数据库查询结果（存在相同记录）
        when(bodyRecordsMapper.selectByUserIdAndDate(records.getUserId(), records.getRecordDate()))
                .thenReturn(new BodyRecords());

        // 执行测试并验证异常
        Assertions.assertThrows(CustomException.class, () -> {
            bodyRecordsService.add(records);
        });

        // 验证方法调用
        verify(bodyRecordsMapper, times(1)).selectByUserIdAndDate(records.getUserId(), records.getRecordDate());
        verify(bodyRecordsMapper, never()).insert(records);
    }

    @Test
    void testUpdateById_Success() {
        // 准备测试数据
        BodyRecords records = createTestBodyRecords();

        // 模拟更新操作
        doNothing().when(bodyRecordsMapper).updateById(records);

        // 执行测试
        bodyRecordsService.updateById(records);

        // 验证方法调用
        verify(bodyRecordsMapper, times(1)).updateById(records);
    }

    @Test
    void testDeleteById_Success() {
        // 准备测试数据
        Integer id = 1;

        // 模拟删除操作
        doNothing().when(bodyRecordsMapper).deleteById(id);

        // 执行测试
        bodyRecordsService.deleteById(id);

        // 验证方法调用
        verify(bodyRecordsMapper, times(1)).deleteById(id);
    }

    @Test
    void testDeleteBatch_Success() {
        // 准备测试数据
        List<Integer> ids = Arrays.asList(1, 2, 3);

        // 模拟删除操作
        doNothing().when(bodyRecordsMapper).deleteById(anyInt());

        // 执行测试
        bodyRecordsService.deleteBatch(ids);

        // 验证方法调用
        verify(bodyRecordsMapper, times(3)).deleteById(anyInt());
    }

    @Test
    void testSelectById_Success() {
        // 准备测试数据
        Integer id = 1;
        BodyRecords expectedRecords = createTestBodyRecords();

        // 模拟查询操作
        when(bodyRecordsMapper.selectById(id)).thenReturn(expectedRecords);

        // 执行测试
        BodyRecords result = bodyRecordsService.selectById(id);

        // 验证结果
        Assertions.assertEquals(expectedRecords, result);
        verify(bodyRecordsMapper, times(1)).selectById(id);
    }

    @Test
    void testSelectById_NotFound() {
        // 准备测试数据
        Integer id = 999;

        // 模拟查询操作（返回null）
        when(bodyRecordsMapper.selectById(id)).thenReturn(null);

        // 执行测试
        BodyRecords result = bodyRecordsService.selectById(id);

        // 验证结果
        Assertions.assertNull(result);
        verify(bodyRecordsMapper, times(1)).selectById(id);
    }

    @Test
    void testSelectAll_Success() {
        // 准备测试数据
        BodyRecords condition = new BodyRecords();
        condition.setUserId(1);
        List<BodyRecords> expectedList = Arrays.asList(createTestBodyRecords(), createTestBodyRecords());

        // 模拟查询操作
        when(bodyRecordsMapper.selectAll(condition)).thenReturn(expectedList);

        // 执行测试
        List<BodyRecords> result = bodyRecordsService.selectAll(condition);

        // 验证结果
        Assertions.assertEquals(expectedList.size(), result.size());
        verify(bodyRecordsMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectAll_EmptyResult() {
        // 准备测试数据
        BodyRecords condition = new BodyRecords();

        // 模拟查询操作（返回空列表）
        when(bodyRecordsMapper.selectAll(condition)).thenReturn(List.of());

        // 执行测试
        List<BodyRecords> result = bodyRecordsService.selectAll(condition);

        // 验证结果
        Assertions.assertTrue(result.isEmpty());
        verify(bodyRecordsMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectPage_Success() {
        // 准备测试数据
        BodyRecords condition = new BodyRecords();
        int pageNum = 1;
        int pageSize = 10;
        List<BodyRecords> recordsList = Arrays.asList(createTestBodyRecords(), createTestBodyRecords());
        PageInfo<BodyRecords> expectedPageInfo = new PageInfo<>(recordsList);

        // 模拟分页查询
        when(bodyRecordsMapper.selectAll(condition)).thenReturn(recordsList);

        // 执行测试
        PageInfo<BodyRecords> result = bodyRecordsService.selectPage(condition, pageNum, pageSize);

        // 验证结果
        Assertions.assertEquals(expectedPageInfo.getList().size(), result.getList().size());
        verify(bodyRecordsMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectPage_EmptyResult() {
        // 准备测试数据
        BodyRecords condition = new BodyRecords();
        int pageNum = 1;
        int pageSize = 10;

        // 模拟分页查询（返回空列表）
        when(bodyRecordsMapper.selectAll(condition)).thenReturn(List.of());

        // 执行测试
        PageInfo<BodyRecords> result = bodyRecordsService.selectPage(condition, pageNum, pageSize);

        // 验证结果
        Assertions.assertTrue(result.getList().isEmpty());
        verify(bodyRecordsMapper, times(1)).selectAll(condition);
    }
}