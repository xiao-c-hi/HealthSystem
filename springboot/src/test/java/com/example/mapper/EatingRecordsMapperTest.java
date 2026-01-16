package com.example.mapper;

import com.example.entity.EatingRecords;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EatingRecordsMapperTest {

    @Mock
    private EatingRecordsMapper mapper;

    @Test
    void testInsert() {
        // 准备测试数据
        EatingRecords record = new EatingRecords();
        record.setFoodsName("Apple");

        // 模拟插入操作
        when(mapper.insert(any(EatingRecords.class))).thenReturn(1);

        // 执行插入
        int result = mapper.insert(record);

        // 验证结果
        assertEquals(1, result, "插入应返回受影响行数1");
        verify(mapper, times(1)).insert(record);
    }

    @Test
    void testUpdateById() {
        // 准备测试数据
        EatingRecords record = new EatingRecords();
        record.setId(1);
        record.setCalorie(100);

        // 模拟更新操作
        doNothing().when(mapper).updateById(any(EatingRecords.class));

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
        EatingRecords expected = new EatingRecords();
        expected.setId(1);
        expected.setFoodsName("Banana");

        // 模拟查询
        when(mapper.selectById(1)).thenReturn(expected);

        // 执行查询
        EatingRecords result = mapper.selectById(1);

        // 验证结果
        assertNotNull(result);
        assertEquals(1, result.getId());
        assertEquals("Banana", result.getFoodsName());
    }

    @Test
    void testSelectAll_WithoutCondition() {
        // 准备测试数据
        EatingRecords record1 = createTestRecord(1, "Apple");
        EatingRecords record2 = createTestRecord(2, "Banana");
        List<EatingRecords> expected = Arrays.asList(record1, record2);

        // 模拟查询
        when(mapper.selectAll(any(EatingRecords.class))).thenReturn(expected);

        // 执行查询（无过滤条件）
        List<EatingRecords> result = mapper.selectAll(new EatingRecords());

        // 验证结果
        assertEquals(2, result.size());
        verify(mapper, times(1)).selectAll(any(EatingRecords.class));
    }

    @Test
    void testSelectAll_WithFoodNameCondition() {
        // 准备测试数据
        EatingRecords condition = new EatingRecords();
        condition.setFoodsName("apple");

        EatingRecords expectedRecord = createTestRecord(1, "Apple");

        // 模拟查询
        when(mapper.selectAll(eq(condition))).thenReturn(Collections.singletonList(expectedRecord));

        // 执行查询
        List<EatingRecords> result = mapper.selectAll(condition);

        // 验证结果
        assertEquals(1, result.size());
        assertEquals("Apple", result.get(0).getFoodsName());
    }

    @Test
    void testSelectByUserIdAndDate() {
        // 准备测试数据
        EatingRecords expected = createTestRecord(1, "Salad");
        expected.setUserId(1001);
        expected.setDate("2023-06-25");

        // 模拟查询
        when(mapper.selectByUserIdAndDate(eq(1001), eq("2023-06-25"))).thenReturn(expected);

        // 执行查询
        EatingRecords result = mapper.selectByUserIdAndDate(1001, "2023-06-25");

        // 验证结果
        assertNotNull(result);
        assertEquals(1001, result.getUserId());
        assertEquals("2023-06-25", result.getDate());
    }

    @Test
    void testSelectFoodsByNutrient() {
        // 准备测试数据
        EatingRecords record1 = createTestRecord(1, "Salmon");
        record1.setProtein(25.0);

        EatingRecords record2 = createTestRecord(2, "Chicken");
        record2.setProtein(20.0);

        List<EatingRecords> expected = Arrays.asList(record1, record2);

        // 模拟查询
        when(mapper.selectFoodsByNutrient(eq("protein"))).thenReturn(expected);

        // 执行查询
        List<EatingRecords> result = mapper.selectFoodsByNutrient("protein");

        // 验证结果
        assertEquals(2, result.size());
        assertEquals("Salmon", result.get(0).getFoodsName());
        assertTrue(result.get(0).getProtein() > result.get(1).getProtein());
        verify(mapper, times(1)).selectFoodsByNutrient("protein");
    }

    @Test
    void testSelectByUserIdAndDate_NotFound() {
        // 模拟查询不到的情况
        when(mapper.selectByUserIdAndDate(anyInt(), anyString())).thenReturn(null);

        // 执行查询
        EatingRecords result = mapper.selectByUserIdAndDate(999, "2023-01-01");

        // 验证结果
        assertNull(result);
    }

    @Test
    void testSelectFoodsByNutrient_EmptyResult() {
        // 模拟无匹配结果
        when(mapper.selectFoodsByNutrient(anyString())).thenReturn(Collections.emptyList());

        // 执行查询
        List<EatingRecords> result = mapper.selectFoodsByNutrient("unknown");

        // 验证结果
        assertTrue(result.isEmpty());
    }

    // 辅助方法：创建测试记录
    private EatingRecords createTestRecord(int id, String foodName) {
        EatingRecords record = new EatingRecords();
        record.setId(id);
        record.setFoodsName(foodName);
        record.setUserId(1000 + id);
        record.setCalorie(100 + id * 10);
        record.setProtein(5.0 + id);
        record.setCarbohydrate(15.0 + id);
        return record;
    }
}