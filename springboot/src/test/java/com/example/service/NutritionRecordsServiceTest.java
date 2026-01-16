package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.NutritionRecords;
import com.example.mapper.NutritionRecordsMapper;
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

class NutritionRecordsServiceTest {

    @Mock
    private NutritionRecordsMapper nutritionRecordsMapper;

    @InjectMocks
    private NutritionRecordsService nutritionRecordsService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * 创建测试用的NutritionRecords对象
     */
    private NutritionRecords createTestNutritionRecord() {
        NutritionRecords record = new NutritionRecords();
        record.setId(1);
        record.setUserId(100);
        record.setNutrientName("维生素C");
        record.setSkinManagement(true);
        record.setBodyShapeManagement(false);
        record.setEnergyFatigue(true);
        record.setSleepQuality(true);
        record.setImmunity(true);
        record.setGastrointestinalFunction(false);
        record.setBrainAttention(true);
        record.setEmotionStress(false);
        record.setEyeVision(true);
        record.setExerciseRecovery(false);
        record.setBoneJoint(true);
        record.setDate("2025-06-24");
        record.setUserName("testUser");
        return record;
    }

    @Test
    void testUpdateById_Success() {
        // 准备测试数据
        NutritionRecords record = createTestNutritionRecord();
        record.setSkinManagement(false); // 更新皮肤管理状态

        // 模拟更新操作
        doNothing().when(nutritionRecordsMapper).updateById(record);

        // 执行测试
        nutritionRecordsService.updateById(record);

        // 验证方法调用
        verify(nutritionRecordsMapper, times(1)).updateById(record);
    }

    @Test
    void testDeleteById_Success() {
        // 准备测试数据
        Integer id = 1;

        // 模拟删除操作
        doNothing().when(nutritionRecordsMapper).deleteById(id);

        // 执行测试
        nutritionRecordsService.deleteById(id);

        // 验证方法调用
        verify(nutritionRecordsMapper, times(1)).deleteById(id);
    }

    @Test
    void testDeleteBatch_Success() {
        // 准备测试数据
        List<Integer> ids = Arrays.asList(1, 2, 3);

        // 模拟删除操作
        doNothing().when(nutritionRecordsMapper).deleteById(anyInt());

        // 执行测试
        nutritionRecordsService.deleteBatch(ids);

        // 验证方法调用
        verify(nutritionRecordsMapper, times(3)).deleteById(anyInt());
    }

    @Test
    void testSelectById_Success() {
        // 准备测试数据
        Integer id = 1;
        NutritionRecords expectedRecord = createTestNutritionRecord();

        // 模拟查询操作
        when(nutritionRecordsMapper.selectById(id)).thenReturn(expectedRecord);

        // 执行测试
        NutritionRecords result = nutritionRecordsService.selectById(id);

        // 验证结果
        Assertions.assertEquals(expectedRecord, result);
        verify(nutritionRecordsMapper, times(1)).selectById(id);
    }

    @Test
    void testSelectById_NotFound() {
        // 准备测试数据
        Integer id = 999;

        // 模拟查询操作（返回null）
        when(nutritionRecordsMapper.selectById(id)).thenReturn(null);

        // 执行测试
        NutritionRecords result = nutritionRecordsService.selectById(id);

        // 验证结果
        Assertions.assertNull(result);
        verify(nutritionRecordsMapper, times(1)).selectById(id);
    }

    @Test
    void testSelectAll_Success() {
        // 准备测试数据
        NutritionRecords condition = new NutritionRecords();
        condition.setUserId(100);
        List<NutritionRecords> expectedList = Arrays.asList(createTestNutritionRecord());

        // 模拟查询操作
        when(nutritionRecordsMapper.selectAll(condition)).thenReturn(expectedList);

        // 执行测试
        List<NutritionRecords> result = nutritionRecordsService.selectAll(condition);

        // 验证结果
        Assertions.assertEquals(expectedList.size(), result.size());
        verify(nutritionRecordsMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectAll_EmptyResult() {
        // 准备测试数据
        NutritionRecords condition = new NutritionRecords();

        // 模拟查询操作（返回空列表）
        when(nutritionRecordsMapper.selectAll(condition)).thenReturn(List.of());

        // 执行测试
        List<NutritionRecords> result = nutritionRecordsService.selectAll(condition);

        // 验证结果
        Assertions.assertTrue(result.isEmpty());
        verify(nutritionRecordsMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectPage_Success() {
        // 准备测试数据
        NutritionRecords condition = new NutritionRecords();
        int pageNum = 1;
        int pageSize = 10;
        List<NutritionRecords> recordList = Arrays.asList(createTestNutritionRecord());
        PageInfo<NutritionRecords> expectedPageInfo = new PageInfo<>(recordList);

        // 模拟分页查询
        when(nutritionRecordsMapper.selectAll(condition)).thenReturn(recordList);

        // 执行测试
        PageInfo<NutritionRecords> result = nutritionRecordsService.selectPage(condition, pageNum, pageSize);

        // 验证结果
        Assertions.assertEquals(expectedPageInfo.getList().size(), result.getList().size());
        verify(nutritionRecordsMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectPage_EmptyResult() {
        // 准备测试数据
        NutritionRecords condition = new NutritionRecords();
        int pageNum = 1;
        int pageSize = 10;

        // 模拟分页查询（返回空列表）
        when(nutritionRecordsMapper.selectAll(condition)).thenReturn(List.of());

        // 执行测试
        PageInfo<NutritionRecords> result = nutritionRecordsService.selectPage(condition, pageNum, pageSize);

        // 验证结果
        Assertions.assertTrue(result.getList().isEmpty());
        verify(nutritionRecordsMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectByNutrientName_Success() {
        // 准备测试数据
        String nutrientName = "维生素C";
        List<NutritionRecords> expectedList = Arrays.asList(createTestNutritionRecord());

        // 模拟查询操作
        when(nutritionRecordsMapper.selectByNutrientName(nutrientName)).thenReturn(expectedList);

        // 执行测试
        List<NutritionRecords> result = nutritionRecordsService.selectByNutrientName(nutrientName);

        // 验证结果
        Assertions.assertEquals(expectedList.size(), result.size());
        verify(nutritionRecordsMapper, times(1)).selectByNutrientName(nutrientName);
    }

    @Test
    void testSelectByNutrientName_EmptyResult() {
        // 准备测试数据
        String nutrientName = "不存在的营养素";

        // 模拟查询操作（返回空列表）
        when(nutritionRecordsMapper.selectByNutrientName(nutrientName)).thenReturn(List.of());

        // 执行测试
        List<NutritionRecords> result = nutritionRecordsService.selectByNutrientName(nutrientName);

        // 验证结果
        Assertions.assertTrue(result.isEmpty());
        verify(nutritionRecordsMapper, times(1)).selectByNutrientName(nutrientName);
    }

    @Test
    void testSelectByFunctionGoal_Success() {
        // 准备测试数据
        String functionGoal = "皮肤管理";
        NutritionRecords record = createTestNutritionRecord();
        record.setSkinManagement(true);
        List<NutritionRecords> expectedList = Arrays.asList(record);

        // 模拟查询操作
        when(nutritionRecordsMapper.selectByFunctionGoal(functionGoal)).thenReturn(expectedList);

        // 执行测试
        List<NutritionRecords> result = nutritionRecordsService.selectByFunctionGoal(functionGoal);

        // 验证结果
        Assertions.assertEquals(expectedList.size(), result.size());
        verify(nutritionRecordsMapper, times(1)).selectByFunctionGoal(functionGoal);
    }

    @Test
    void testSelectByFunctionGoal_EmptyResult() {
        // 准备测试数据
        String functionGoal = "不存在的功能目标";

        // 模拟查询操作（返回空列表）
        when(nutritionRecordsMapper.selectByFunctionGoal(functionGoal)).thenReturn(List.of());

        // 执行测试
        List<NutritionRecords> result = nutritionRecordsService.selectByFunctionGoal(functionGoal);

        // 验证结果
        Assertions.assertTrue(result.isEmpty());
        verify(nutritionRecordsMapper, times(1)).selectByFunctionGoal(functionGoal);
    }
}