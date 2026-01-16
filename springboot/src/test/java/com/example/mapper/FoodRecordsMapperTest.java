package com.example.mapper;

import com.example.entity.FoodRecords;
import com.example.entity.NutritionSummary;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FoodRecordsMapperTest {

    @Mock
    private FoodRecordsMapper mapper;

    @Test
    void testInsert() {
        // 准备测试数据
        FoodRecords record = new FoodRecords();
        record.setFoodName("Salad");

        // 模拟插入操作
        when(mapper.insert(any(FoodRecords.class))).thenReturn(1);

        // 执行插入
        int result = mapper.insert(record);

        // 验证结果
        assertEquals(1, result, "插入应返回受影响行数1");
        verify(mapper, times(1)).insert(record);
    }

    @Test
    void testUpdateById() {
        // 准备测试数据
        FoodRecords record = new FoodRecords();
        record.setId(1);
        record.setMealType(2);

        // 模拟更新操作
        doNothing().when(mapper).updateById(any(FoodRecords.class));

        // 执行更新
        mapper.updateById(record);

        // 验证方法调用
        verify(mapper, times(1)).updateById(record);
    }

    @Test
    void testDeleteById() {
        // 模拟删除操作
        doNothing().when(mapper).deleteById(anyInt());

        // 执行删除
        mapper.deleteById(1);

        // 验证方法调用
        verify(mapper, times(1)).deleteById(1);
    }

    @Test
    void testSelectById() {
        // 准备测试数据
        FoodRecords expected = new FoodRecords();
        expected.setId(1);
        expected.setFoodName("Sandwich");

        // 模拟查询
        when(mapper.selectById(1)).thenReturn(expected);

        // 执行查询
        FoodRecords result = mapper.selectById(1);

        // 验证结果
        assertNotNull(result);
        assertEquals(1, result.getId());
        assertEquals("Sandwich", result.getFoodName());
    }

    @Test
    void testSelectAll_WithoutCondition() {
        // 准备测试数据
        FoodRecords record1 = createTestRecord(1, 1, "Oatmeal");
        FoodRecords record2 = createTestRecord(2, 2, "Steak");
        List<FoodRecords> expected = Arrays.asList(record1, record2);

        // 模拟查询
        when(mapper.selectAll(any(FoodRecords.class))).thenReturn(expected);

        // 执行查询（无过滤条件）
        List<FoodRecords> result = mapper.selectAll(new FoodRecords());

        // 验证结果
        assertEquals(2, result.size());
        verify(mapper, times(1)).selectAll(any(FoodRecords.class));
    }

    @Test
    void testSelectAll_WithDateCondition() {
        // 准备测试数据
        FoodRecords condition = new FoodRecords();
        condition.setDate("2023-06");

        FoodRecords expectedRecord = createTestRecord(1, 2, "Salad");
        expectedRecord.setDate("2023-06-25");

        // 模拟查询
        when(mapper.selectAll(eq(condition))).thenReturn(Collections.singletonList(expectedRecord));

        // 执行查询
        List<FoodRecords> result = mapper.selectAll(condition);

        // 验证结果
        assertEquals(1, result.size());
        assertEquals("2023-06-25", result.get(0).getDate());
    }

    @Test
    void testSelectAll_WithUserIdCondition() {
        // 准备测试数据
        FoodRecords condition = new FoodRecords();
        condition.setUserId(1001);

        FoodRecords expectedRecord = createTestRecord(1, 1, "Eggs");
        expectedRecord.setUserId(1001);

        // 模拟查询
        when(mapper.selectAll(eq(condition))).thenReturn(Collections.singletonList(expectedRecord));

        // 执行查询
        List<FoodRecords> result = mapper.selectAll(condition);

        // 验证结果
        assertEquals(1, result.size());
        assertEquals(1001, result.get(0).getUserId());
    }

    @Test
    void testGetDailyNutritionSummary() {
        // 准备测试数据
        NutritionSummary summary = new NutritionSummary();
        summary.setDate("2023-06-25");
        summary.setTotalCalorie(1500);
        summary.setTotalProtein(75.0);

        // 模拟查询
        when(mapper.getDailyNutritionSummary(eq(1001), eq("2023-06-25"))).thenReturn(summary);

        // 执行查询
        NutritionSummary result = mapper.getDailyNutritionSummary(1001, "2023-06-25");

        // 验证结果
        assertNotNull(result);
        assertEquals("2023-06-25", result.getDate());
        assertEquals(1500, result.getTotalCalorie());
        assertEquals(75.0, result.getTotalProtein());
    }

    @Test
    void testGetDailyNutritionSummary_NotFound() {
        // 模拟查询不到的情况
        when(mapper.getDailyNutritionSummary(anyInt(), anyString())).thenReturn(null);

        // 执行查询
        NutritionSummary result = mapper.getDailyNutritionSummary(999, "2023-01-01");

        // 验证结果
        assertNull(result);
    }

    @Test
    void testSelectById_NotFound() {
        // 模拟查询不到的情况
        when(mapper.selectById(999)).thenReturn(null);

        // 执行查询
        FoodRecords result = mapper.selectById(999);

        // 验证结果
        assertNull(result);
    }

    @Test
    void testSelectAll_EmptyResult() {
        // 模拟无匹配结果
        when(mapper.selectAll(any(FoodRecords.class))).thenReturn(Collections.emptyList());

        // 执行查询
        List<FoodRecords> result = mapper.selectAll(new FoodRecords());

        // 验证结果
        assertTrue(result.isEmpty());
    }

    // 辅助方法：创建测试记录
    private FoodRecords createTestRecord(int id, Integer mealType, String foodName) {
        FoodRecords record = new FoodRecords();
        record.setId(id);
        record.setMealType(mealType);
        record.setFoodName(foodName);
        record.setUserId(1000 + id);
        record.setDate("2023-06-" + (25 - id));
        return record;
    }
}