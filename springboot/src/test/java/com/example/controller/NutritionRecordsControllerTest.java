package com.example.controller;

import com.example.common.Result;
import com.example.entity.NutritionRecords;
import com.example.service.NutritionRecordsService;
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

class NutritionRecordsControllerTest {

    @Mock
    private NutritionRecordsService nutritionRecordsService;

    @InjectMocks
    private NutritionRecordsController nutritionRecordsController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // 创建测试用的营养记录对象
    private NutritionRecords createTestNutritionRecord() {
        NutritionRecords record = new NutritionRecords();
        record.setId(1);
        record.setUserId(1001);
        record.setNutrientName("蛋白质");
        record.setSkinManagement(true);
        record.setBodyShapeManagement(true);
        record.setDate("2025-06-24");
        record.setUserName("测试用户");
        return record;
    }

    @Test
    void testAdd() {
        NutritionRecords record = createTestNutritionRecord();

        Result result = nutritionRecordsController.add(record);

        verify(nutritionRecordsService, times(1)).add(record);
        assertSuccessResult(result);
    }

    @Test
    void testUpdate() {
        NutritionRecords record = createTestNutritionRecord();

        Result result = nutritionRecordsController.update(record);

        verify(nutritionRecordsService, times(1)).updateById(record);
        assertSuccessResult(result);
    }

    @Test
    void testDelete() {
        Result result = nutritionRecordsController.delete(1);

        verify(nutritionRecordsService, times(1)).deleteById(1);
        assertSuccessResult(result);
    }

    @Test
    void testDelete2() {
        List<Integer> ids = Arrays.asList(1, 2, 3);
        Result result = nutritionRecordsController.delete(ids);

        verify(nutritionRecordsService, times(1)).deleteBatch(ids);
        assertSuccessResult(result);
    }

    @Test
    void testSelectById() {
        NutritionRecords expected = createTestNutritionRecord();
        when(nutritionRecordsService.selectById(1)).thenReturn(expected);

        Result result = nutritionRecordsController.selectById(1);

        verify(nutritionRecordsService, times(1)).selectById(1);
        assertSuccessResultWithData(result, expected);
    }

    @Test
    void testSelectAll() {
        List<NutritionRecords> expected = Arrays.asList(createTestNutritionRecord());
        when(nutritionRecordsService.selectAll(any())).thenReturn(expected);

        Result result = nutritionRecordsController.selectAll(new NutritionRecords());

        verify(nutritionRecordsService, times(1)).selectAll(any());
        assertSuccessResultWithData(result, expected);
    }

    @Test
    void testSelectPage() {
        List<NutritionRecords> records = Arrays.asList(createTestNutritionRecord());
        PageInfo<NutritionRecords> expected = new PageInfo<>(records);
        when(nutritionRecordsService.selectPage(any(), anyInt(), anyInt())).thenReturn(expected);

        Result result = nutritionRecordsController.selectPage(new NutritionRecords(), 1, 10);

        verify(nutritionRecordsService, times(1)).selectPage(any(), anyInt(), anyInt());
        assertSuccessResultWithData(result, expected);
    }

    @Test
    void testSelectByNutrientName() {
        String nutrientName = "蛋白质";
        List<NutritionRecords> expected = Arrays.asList(createTestNutritionRecord());
        when(nutritionRecordsService.selectByNutrientName(nutrientName)).thenReturn(expected);

        Result result = nutritionRecordsController.selectByNutrientName(nutrientName);

        verify(nutritionRecordsService, times(1)).selectByNutrientName(nutrientName);
        assertSuccessResultWithData(result, expected);
    }

    @Test
    void testSelectByFunctionGoal() {
        String functionGoal = "皮肤管理"; // 假设功能目标对应属性名
        List<NutritionRecords> expected = Arrays.asList(createTestNutritionRecord());
        when(nutritionRecordsService.selectByFunctionGoal(functionGoal)).thenReturn(expected);

        Result result = nutritionRecordsController.selectByFunctionGoal(functionGoal);

        verify(nutritionRecordsService, times(1)).selectByFunctionGoal(functionGoal);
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