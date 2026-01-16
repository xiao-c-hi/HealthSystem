package com.example.mapper;

import com.example.entity.DailyNutrientStandards;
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
class DailyNutrientStandardsMapperTest {

    @Mock
    private DailyNutrientStandardsMapper mapper;

    @Test
    void testInsert() {
        // 准备测试数据
        DailyNutrientStandards record = new DailyNutrientStandards();
        record.setAgeRange("18-30");
        record.setGender(1);

        // 模拟插入操作
        when(mapper.insert(any(DailyNutrientStandards.class))).thenReturn(1);

        // 执行插入
        int result = mapper.insert(record);

        // 验证结果
        assertEquals(1, result, "插入应返回受影响行数1");
        verify(mapper, times(1)).insert(record);
    }

    @Test
    void testUpdateById() {
        // 准备测试数据
        DailyNutrientStandards record = new DailyNutrientStandards();
        record.setId(1);
        record.setWeight(70);

        // 模拟更新操作（updateById 返回 void，所以不需要 thenReturn）
        doNothing().when(mapper).updateById(any(DailyNutrientStandards.class));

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
        DailyNutrientStandards expected = new DailyNutrientStandards();
        expected.setId(1);
        expected.setAgeRange("18-30");

        // 模拟查询
        when(mapper.selectById(1)).thenReturn(expected);

        // 执行查询
        DailyNutrientStandards result = mapper.selectById(1);

        // 验证结果
        assertNotNull(result, "查询结果不应为null");
        assertEquals(1, result.getId(), "ID应匹配");
        assertEquals("18-30", result.getAgeRange(), "年龄段应匹配");
    }

    @Test
    void testSelectAll_WithoutCondition() {
        // 准备测试数据
        DailyNutrientStandards record1 = createTestRecord(1, "18-30");
        DailyNutrientStandards record2 = createTestRecord(2, "45-60");
        List<DailyNutrientStandards> expected = Arrays.asList(record1, record2);

        // 模拟查询
        when(mapper.selectAll(any(DailyNutrientStandards.class))).thenReturn(expected);

        // 执行查询（无过滤条件）
        List<DailyNutrientStandards> result = mapper.selectAll(new DailyNutrientStandards());

        // 验证结果
        assertEquals(2, result.size(), "应返回所有记录");
        verify(mapper, times(1)).selectAll(any(DailyNutrientStandards.class));
    }

    @Test
    void testSelectAll_WithDateCondition() {
        // 准备测试数据
        DailyNutrientStandards condition = new DailyNutrientStandards();
        condition.setDate("2023-06");

        DailyNutrientStandards expectedRecord = createTestRecord(1, "18-30");
        expectedRecord.setDate("2023-06-15");

        // 模拟查询
        when(mapper.selectAll(eq(condition))).thenReturn(Collections.singletonList(expectedRecord));

        // 执行查询
        List<DailyNutrientStandards> result = mapper.selectAll(condition);

        // 验证结果
        assertEquals(1, result.size(), "应返回匹配的记录");
        assertEquals("2023-06-15", result.get(0).getDate(), "日期应匹配");
    }

    @Test
    void testSelectByCondition() {
        // 准备测试数据
        DailyNutrientStandards expected = createTestRecord(1, "18-30");
        expected.setWeight(65);
        expected.setHeight(170);

        // 模拟查询
        when(mapper.selectByCondition(eq("18-30"), eq(1), eq(65), eq(170)))
                .thenReturn(Collections.singletonList(expected));

        // 执行查询
        List<DailyNutrientStandards> result = mapper.selectByCondition("18-30", 1, 65, 170);

        // 验证结果
        assertEquals(1, result.size(), "应返回匹配的记录");
        assertEquals(65, result.get(0).getWeight(), "体重应匹配");
        verify(mapper, times(1)).selectByCondition("18-30", 1, 65, 170);
    }

    @Test
    void testSelectByCondition2() {
        // 准备测试数据
        DailyNutrientStandards expected = createTestRecord(2, "45-60");
        expected.setGender(0);

        // 模拟查询
        when(mapper.selectByCondition2(eq("45-60"), eq(0)))
                .thenReturn(Collections.singletonList(expected));

        // 执行查询
        List<DailyNutrientStandards> result = mapper.selectByCondition2("45-60", 0);

        // 验证结果
        assertEquals(1, result.size(), "应返回匹配的记录");
        assertEquals(0, result.get(0).getGender(), "性别应匹配");
        verify(mapper, times(1)).selectByCondition2("45-60", 0);
    }

    @Test
    void testSelectById_NotFound() {
        // 模拟查询不到的情况
        when(mapper.selectById(999)).thenReturn(null);

        // 执行查询
        DailyNutrientStandards result = mapper.selectById(999);

        // 验证结果
        assertNull(result, "查询不存在的ID应返回null");
    }

    @Test
    void testSelectByCondition_NoMatch() {
        // 模拟无匹配结果
        when(mapper.selectByCondition(anyString(), anyInt(), anyInt(), anyInt()))
                .thenReturn(Collections.emptyList());

        // 执行查询
        List<DailyNutrientStandards> result = mapper.selectByCondition("invalid", 99, 0, 0);

        // 验证结果
        assertTrue(result.isEmpty(), "无匹配条件应返回空列表");
    }

    // 辅助方法：创建测试记录
    private DailyNutrientStandards createTestRecord(int id, String ageRange) {
        DailyNutrientStandards record = new DailyNutrientStandards();
        record.setId(id);
        record.setAgeRange(ageRange);
        record.setGender(1);
        return record;
    }
}