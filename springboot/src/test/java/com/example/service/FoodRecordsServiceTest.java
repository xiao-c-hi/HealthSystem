package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.FoodRecords;
import com.example.entity.NutritionSummary;
import com.example.mapper.FoodRecordsMapper;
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

class FoodRecordsServiceTest {

    @Mock
    private FoodRecordsMapper foodRecordsMapper;

    @InjectMocks
    private FoodRecordsService foodRecordsService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * 创建测试用的食物记录
     */
    private FoodRecords createTestFoodRecord() {
        FoodRecords record = new FoodRecords();
        record.setId(1);
        record.setUserId(100);
        record.setFoodName("苹果");
        record.setMealType(1); // 1: 早餐
        record.setImageUrl("http://example.com/apple.jpg");
        record.setDate("2025-06-24");
        record.setUserName("testUser");
        return record;
    }

    /**
     * 创建测试用的营养汇总（与实体类属性完全匹配）
     */
    private NutritionSummary createTestNutritionSummary() {
        NutritionSummary summary = new NutritionSummary();
        summary.setDate("2025-06-24");
        summary.setTotalCalorie(1500);
        summary.setTotalProtein(75.0);
        summary.setTotalFat(50.0);
        summary.setTotalCarbohydrate(225.0);
        summary.setTotalVitaminA(800);
        summary.setTotalVitaminB1(1.5);
        summary.setTotalVitaminB2(1.8);
        summary.setTotalNiacin(16.0);
        summary.setTotalVitaminC(90.0);
        summary.setTotalCalcium(1000.0);
        summary.setTotalIron(18.0);
        return summary;
    }

    @Test
    void testUpdateById_Success() {
        // 准备测试数据
        FoodRecords record = createTestFoodRecord();
        record.setFoodName("香蕉"); // 更新食物名称

        // 模拟更新操作
        doNothing().when(foodRecordsMapper).updateById(record);

        // 执行测试
        foodRecordsService.updateById(record);

        // 验证方法调用
        verify(foodRecordsMapper, times(1)).updateById(record);
    }

    @Test
    void testDeleteById_Success() {
        // 准备测试数据
        Integer id = 1;

        // 模拟删除操作
        doNothing().when(foodRecordsMapper).deleteById(id);

        // 执行测试
        foodRecordsService.deleteById(id);

        // 验证方法调用
        verify(foodRecordsMapper, times(1)).deleteById(id);
    }

    @Test
    void testSelectById_Success() {
        // 准备测试数据
        Integer id = 1;
        FoodRecords expectedRecord = createTestFoodRecord();

        // 模拟查询操作
        when(foodRecordsMapper.selectById(id)).thenReturn(expectedRecord);

        // 执行测试
        FoodRecords result = foodRecordsService.selectById(id);

        // 验证结果
        Assertions.assertEquals(expectedRecord, result);
        verify(foodRecordsMapper, times(1)).selectById(id);
    }

    @Test
    void testSelectAll_Success() {
        // 准备测试数据
        FoodRecords condition = new FoodRecords();
        condition.setUserId(100);
        List<FoodRecords> expectedList = Arrays.asList(createTestFoodRecord());

        // 模拟查询操作
        when(foodRecordsMapper.selectAll(condition)).thenReturn(expectedList);

        // 执行测试
        List<FoodRecords> result = foodRecordsService.selectAll(condition);

        // 验证结果
        Assertions.assertEquals(expectedList.size(), result.size());
        verify(foodRecordsMapper, times(1)).selectAll(condition);
    }

    @Test
    void testGetDailyNutritionSummary_WithData() {
        // 准备测试数据
        Integer userId = 100;
        String date = "2025-06-24";
        NutritionSummary expectedSummary = createTestNutritionSummary();

        // 模拟查询操作
        when(foodRecordsMapper.getDailyNutritionSummary(userId, date)).thenReturn(expectedSummary);

        // 执行测试
        NutritionSummary result = foodRecordsService.getDailyNutritionSummary(userId, date);

        // 验证结果
        Assertions.assertNotNull(result);
        Assertions.assertEquals(expectedSummary.getDate(), result.getDate());
        Assertions.assertEquals(expectedSummary.getTotalCalorie(), result.getTotalCalorie());
        Assertions.assertEquals(expectedSummary.getTotalProtein(), result.getTotalProtein(), 0.001);
        Assertions.assertEquals(expectedSummary.getTotalFat(), result.getTotalFat(), 0.001);
        Assertions.assertEquals(expectedSummary.getTotalCarbohydrate(), result.getTotalCarbohydrate(), 0.001);
        Assertions.assertEquals(expectedSummary.getTotalVitaminA(), result.getTotalVitaminA());
        Assertions.assertEquals(expectedSummary.getTotalVitaminB1(), result.getTotalVitaminB1(), 0.001);
        Assertions.assertEquals(expectedSummary.getTotalVitaminB2(), result.getTotalVitaminB2(), 0.001);
        Assertions.assertEquals(expectedSummary.getTotalNiacin(), result.getTotalNiacin(), 0.001);
        Assertions.assertEquals(expectedSummary.getTotalVitaminC(), result.getTotalVitaminC(), 0.001);
        Assertions.assertEquals(expectedSummary.getTotalCalcium(), result.getTotalCalcium(), 0.001);
        Assertions.assertEquals(expectedSummary.getTotalIron(), result.getTotalIron(), 0.001);

        // 验证方法调用
        verify(foodRecordsMapper, times(1)).getDailyNutritionSummary(userId, date);
    }

    @Test
    void testGetDailyNutritionSummary_NoData() {
        // 准备测试数据
        Integer userId = 100;
        String date = "2025-06-24";

        // 模拟查询操作（返回null）
        when(foodRecordsMapper.getDailyNutritionSummary(userId, date)).thenReturn(null);

        // 执行测试
        NutritionSummary result = foodRecordsService.getDailyNutritionSummary(userId, date);

        // 验证结果（检查是否返回空对象并设置了日期）
        Assertions.assertNotNull(result);
        Assertions.assertEquals(date, result.getDate());

        // 验证数值类型字段默认值
        Assertions.assertNull(result.getTotalCalorie());
        Assertions.assertEquals(0.0, result.getTotalProtein(), 0.001);
        Assertions.assertEquals(0.0, result.getTotalFat(), 0.001);
        Assertions.assertEquals(0.0, result.getTotalCarbohydrate(), 0.001);
        Assertions.assertNull(result.getTotalVitaminA());
        Assertions.assertEquals(0.0, result.getTotalVitaminB1(), 0.001);
        Assertions.assertEquals(0.0, result.getTotalVitaminB2(), 0.001);
        Assertions.assertEquals(0.0, result.getTotalNiacin(), 0.001);
        Assertions.assertEquals(0.0, result.getTotalVitaminC(), 0.001);
        Assertions.assertEquals(0.0, result.getTotalCalcium(), 0.001);
        Assertions.assertEquals(0.0, result.getTotalIron(), 0.001);

        verify(foodRecordsMapper, times(1)).getDailyNutritionSummary(userId, date);
    }
}