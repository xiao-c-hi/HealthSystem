package com.example.service;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.example.entity.DailyNutrientStandards;
import com.example.exception.CustomException;
import com.example.mapper.DailyNutrientStandardsMapper;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DailyNutrientStandardsServiceTest {

    @Mock
    private DailyNutrientStandardsMapper dailyNutrientStandardsMapper;

    @InjectMocks
    private DailyNutrientStandardsService dailyNutrientStandardsService;

    private DailyNutrientStandards standard;
    private final String today = "2023-10-01";

    @BeforeEach
    void setUp() {
        standard = new DailyNutrientStandards();
        standard.setId(1);
        standard.setUserId(100);
        standard.setAgeRange("18-30");
        standard.setGender(1); // 男
        standard.setWeight(70);
        standard.setHeight(175);
        standard.setEnergy(2500);
    }

    @Test
    void add_ShouldSetDate_WhenDateIsBlank() {
        try (MockedStatic<DateUtil> dateUtilMock = mockStatic(DateUtil.class)) {
            // 设置日期工具返回固定日期
            dateUtilMock.when(DateUtil::today).thenReturn(today);

            // 测试对象没有设置日期
            standard.setDate(null);

            // 执行添加
            dailyNutrientStandardsService.add(standard);

            // 验证
            assertEquals(today, standard.getDate());
            verify(dailyNutrientStandardsMapper).insert(standard);
        }
    }

    @Test
    void add_ShouldNotChangeDate_WhenDateIsProvided() {
        String customDate = "2023-09-30";
        standard.setDate(customDate);

        dailyNutrientStandardsService.add(standard);

        assertEquals(customDate, standard.getDate());
        verify(dailyNutrientStandardsMapper).insert(standard);
    }

    @Test
    void updateById_ShouldCallMapper() {
        dailyNutrientStandardsService.updateById(standard);
        verify(dailyNutrientStandardsMapper).updateById(standard);
    }

    @Test
    void deleteById_ShouldCallMapper() {
        dailyNutrientStandardsService.deleteById(1);
        verify(dailyNutrientStandardsMapper).deleteById(1);
    }

    @Test
    void deleteBatch_ShouldDeleteAllIds() {
        List<Integer> ids = Arrays.asList(1, 2, 3);
        dailyNutrientStandardsService.deleteBatch(ids);

        verify(dailyNutrientStandardsMapper, times(1)).deleteById(1);
        verify(dailyNutrientStandardsMapper, times(1)).deleteById(2);
        verify(dailyNutrientStandardsMapper, times(1)).deleteById(3);
    }

    @Test
    void selectById_ShouldReturnStandard() {
        when(dailyNutrientStandardsMapper.selectById(1)).thenReturn(standard);

        DailyNutrientStandards result = dailyNutrientStandardsService.selectById(1);

        assertEquals(standard, result);
        verify(dailyNutrientStandardsMapper).selectById(1);
    }

    @Test
    void selectAll_ShouldReturnList() {
        List<DailyNutrientStandards> standards = Arrays.asList(standard, new DailyNutrientStandards());
        when(dailyNutrientStandardsMapper.selectAll(any())).thenReturn(standards);

        List<DailyNutrientStandards> result = dailyNutrientStandardsService.selectAll(new DailyNutrientStandards());

        assertEquals(2, result.size());
        verify(dailyNutrientStandardsMapper).selectAll(any());
    }

    @Test
    void selectByCondition_ShouldCallMapperWithParameters() {
        // 准备测试数据
        List<DailyNutrientStandards> expected = Collections.singletonList(standard);

        // 配置Mapper返回
        when(dailyNutrientStandardsMapper.selectByCondition(
                eq("18-30"), eq(1), eq(70), eq(175)
        )).thenReturn(expected);

        // 执行条件查询
        List<DailyNutrientStandards> result = dailyNutrientStandardsService.selectByCondition(
                "18-30", 1, 70, 175
        );

        // 验证
        assertEquals(1, result.size());
        assertEquals(standard, result.get(0));
        verify(dailyNutrientStandardsMapper).selectByCondition(
                "18-30", 1, 70, 175
        );
    }

    @Test
    void selectByCondition2_ShouldCallMapperWithParameters() {
        // 准备测试数据
        List<DailyNutrientStandards> expected = Arrays.asList(standard, new DailyNutrientStandards());

        // 配置Mapper返回
        when(dailyNutrientStandardsMapper.selectByCondition2(
                eq("18-30"), eq(1)
        )).thenReturn(expected);

        // 执行条件查询
        List<DailyNutrientStandards> result = dailyNutrientStandardsService.selectByCondition2(
                "18-30", 1
        );

        // 验证
        assertEquals(2, result.size());
        verify(dailyNutrientStandardsMapper).selectByCondition2("18-30", 1);
    }

    @Test
    void selectByCondition_ShouldHandleNullParameters() {
        // 配置Mapper返回空列表
        when(dailyNutrientStandardsMapper.selectByCondition(
                isNull(), isNull(), isNull(), isNull()
        )).thenReturn(Collections.emptyList());

        // 执行条件查询（所有参数为null）
        List<DailyNutrientStandards> result = dailyNutrientStandardsService.selectByCondition(
                null, null, null, null
        );

        // 验证
        assertTrue(result.isEmpty());
        verify(dailyNutrientStandardsMapper).selectByCondition(null, null, null, null);
    }

    @Test
    void selectByCondition2_ShouldHandleNullParameters() {
        // 配置Mapper返回空列表
        when(dailyNutrientStandardsMapper.selectByCondition2(
                isNull(), isNull()
        )).thenReturn(Collections.emptyList());

        // 执行条件查询（所有参数为null）
        List<DailyNutrientStandards> result = dailyNutrientStandardsService.selectByCondition2(
                null, null
        );

        // 验证
        assertTrue(result.isEmpty());
        verify(dailyNutrientStandardsMapper).selectByCondition2(null, null);
    }

    // 辅助方法：创建测试对象
    private DailyNutrientStandards createStandard(int id) {
        DailyNutrientStandards s = new DailyNutrientStandards();
        s.setId(id);
        s.setAgeRange("18-30");
        s.setGender(1);
        return s;
    }
}