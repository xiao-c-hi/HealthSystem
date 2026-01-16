package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.EatingRecords;
import com.example.entity.NutritionFunctions;
import com.example.mapper.NutritionFunctionsMapper;
import com.github.pagehelper.PageInfo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static org.mockito.Mockito.*;

class NutritionFunctionsServiceTest {

    @Mock
    private NutritionFunctionsMapper nutritionFunctionsMapper;

    @Mock
    private EatingRecordsService eatingRecordsService;

    @InjectMocks
    private NutritionFunctionsService nutritionFunctionsService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * 创建测试用的NutritionFunctions对象
     */
    private NutritionFunctions createTestNutritionFunction() {
        NutritionFunctions function = new NutritionFunctions();
        function.setId(1);
        function.setUserId(100);
        function.setNutrientName("蛋白质");
        function.setFunctionDescription("构成身体的基本物质");
        function.setDate("2025-06-24");
        return function;
    }

    /**
     * 创建测试用的EatingRecords对象
     */
    private EatingRecords createTestEatingRecord() {
        EatingRecords record = new EatingRecords();
        record.setId(1);
        record.setUserId(100);
        record.setFoodsName("鸡蛋");
        record.setDate("2025-06-24");
        record.setProtein(13.3); // 鸡蛋的蛋白质含量
        return record;
    }

    @Test
    void testUpdateById_Success() {
        // 准备测试数据
        NutritionFunctions function = createTestNutritionFunction();
        function.setFunctionDescription("更新后的作用描述");

        // 模拟更新操作
        doNothing().when(nutritionFunctionsMapper).updateById(function);

        // 执行测试
        nutritionFunctionsService.updateById(function);

        // 验证方法调用
        verify(nutritionFunctionsMapper, times(1)).updateById(function);
    }

    @Test
    void testDeleteById_Success() {
        // 准备测试数据
        Integer id = 1;

        // 模拟删除操作
        doNothing().when(nutritionFunctionsMapper).deleteById(id);

        // 执行测试
        nutritionFunctionsService.deleteById(id);

        // 验证方法调用
        verify(nutritionFunctionsMapper, times(1)).deleteById(id);
    }

    @Test
    void testDeleteBatch_Success() {
        // 准备测试数据
        List<Integer> ids = Arrays.asList(1, 2, 3);

        // 模拟删除操作
        doNothing().when(nutritionFunctionsMapper).deleteById(anyInt());

        // 执行测试
        nutritionFunctionsService.deleteBatch(ids);

        // 验证方法调用
        verify(nutritionFunctionsMapper, times(3)).deleteById(anyInt());
    }

    @Test
    void testSelectById_Success() {
        // 准备测试数据
        Integer id = 1;
        NutritionFunctions expectedFunction = createTestNutritionFunction();

        // 模拟查询操作
        when(nutritionFunctionsMapper.selectById(id)).thenReturn(expectedFunction);

        // 执行测试
        NutritionFunctions result = nutritionFunctionsService.selectById(id);

        // 验证结果
        Assertions.assertEquals(expectedFunction, result);
        verify(nutritionFunctionsMapper, times(1)).selectById(id);
    }

    @Test
    void testSelectAll_Success() {
        // 准备测试数据
        NutritionFunctions condition = new NutritionFunctions();
        condition.setUserId(100);
        List<NutritionFunctions> expectedList = Arrays.asList(createTestNutritionFunction());

        // 模拟查询操作
        when(nutritionFunctionsMapper.selectAll(condition)).thenReturn(expectedList);

        // 执行测试
        List<NutritionFunctions> result = nutritionFunctionsService.selectAll(condition);

        // 验证结果
        Assertions.assertEquals(expectedList.size(), result.size());
        verify(nutritionFunctionsMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectByNutrientName_Success() {
        // 准备测试数据
        String nutrientName = "蛋白质";
        List<NutritionFunctions> expectedList = Arrays.asList(createTestNutritionFunction());

        // 模拟查询操作
        when(nutritionFunctionsMapper.selectByNutrientName(nutrientName)).thenReturn(expectedList);

        // 执行测试
        List<NutritionFunctions> result = nutritionFunctionsService.selectByNutrientName(nutrientName);

        // 验证结果
        Assertions.assertEquals(expectedList.size(), result.size());
        verify(nutritionFunctionsMapper, times(1)).selectByNutrientName(nutrientName);
    }

    @Test
    void testSelectByFunctionDescription_Success() {
        // 准备测试数据
        String functionDescription = "构成身体的基本物质";
        List<NutritionFunctions> expectedList = Arrays.asList(createTestNutritionFunction());

        // 模拟查询操作
        when(nutritionFunctionsMapper.selectByFunctionDescription(functionDescription)).thenReturn(expectedList);

        // 执行测试
        List<NutritionFunctions> result = nutritionFunctionsService.selectByFunctionDescription(functionDescription);

        // 验证结果
        Assertions.assertEquals(expectedList.size(), result.size());
        verify(nutritionFunctionsMapper, times(1)).selectByFunctionDescription(functionDescription);
    }

    @Test
    void testGetFoodsByFunction_Success() {
        // 准备测试数据
        String functionDescription = "构成身体的基本物质";
        NutritionFunctions function = createTestNutritionFunction();
        List<NutritionFunctions> functions = Arrays.asList(function);

        EatingRecords record1 = createTestEatingRecord();
        EatingRecords record2 = createTestEatingRecord();
        record2.setId(2);
        record2.setFoodsName("牛奶");
        record2.setProtein(3.0);
        List<EatingRecords> expectedFoods = Arrays.asList(record1, record2);

        // 模拟查询操作
        when(nutritionFunctionsMapper.selectByFunctionDescription(functionDescription)).thenReturn(functions);
        when(eatingRecordsService.selectFoodsByNutrient(function.getNutrientName())).thenReturn(expectedFoods);

        // 执行测试
        List<EatingRecords> result = nutritionFunctionsService.getFoodsByFunction(functionDescription);

        // 验证结果
        Assertions.assertEquals(expectedFoods.size(), result.size());
        verify(nutritionFunctionsMapper, times(1)).selectByFunctionDescription(functionDescription);
        verify(eatingRecordsService, times(1)).selectFoodsByNutrient(function.getNutrientName());
    }

    @Test
    void testGetFoodsByFunction_NoNutrients() {
        // 准备测试数据
        String functionDescription = "不存在的作用描述";

        // 模拟查询操作（无营养功能记录）
        when(nutritionFunctionsMapper.selectByFunctionDescription(functionDescription)).thenReturn(List.of());

        // 执行测试
        List<EatingRecords> result = nutritionFunctionsService.getFoodsByFunction(functionDescription);

        // 验证结果（返回空列表）
        Assertions.assertTrue(result.isEmpty());
        verify(nutritionFunctionsMapper, times(1)).selectByFunctionDescription(functionDescription);
        verify(eatingRecordsService, never()).selectFoodsByNutrient(anyString());
    }

    @Test
    void testGetFoodsByFunction_NoFoods() {
        // 准备测试数据
        String functionDescription = "构成身体的基本物质";
        NutritionFunctions function = createTestNutritionFunction();
        List<NutritionFunctions> functions = Arrays.asList(function);

        // 模拟查询操作（无食物记录）
        when(nutritionFunctionsMapper.selectByFunctionDescription(functionDescription)).thenReturn(functions);
        when(eatingRecordsService.selectFoodsByNutrient(function.getNutrientName())).thenReturn(List.of());

        // 执行测试
        List<EatingRecords> result = nutritionFunctionsService.getFoodsByFunction(functionDescription);

        // 验证结果（返回空列表）
        Assertions.assertTrue(result.isEmpty());
        verify(nutritionFunctionsMapper, times(1)).selectByFunctionDescription(functionDescription);
        verify(eatingRecordsService, times(1)).selectFoodsByNutrient(function.getNutrientName());
    }
}