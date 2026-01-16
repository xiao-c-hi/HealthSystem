package com.example.controller;

import com.example.common.Result;
import com.example.entity.FoodRecords;
import com.example.entity.NutritionSummary;
import com.example.service.FoodRecordsService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import com.github.pagehelper.PageInfo;

import java.time.LocalDate;
import java.time.Month;
import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

class FoodRecordsControllerTest {

    @Mock
    private FoodRecordsService foodRecordsService;

    @InjectMocks
    private FoodRecordsController foodRecordsController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // 辅助方法：创建测试用的FoodRecords对象
    private FoodRecords createTestFoodRecord() {
        FoodRecords record = new FoodRecords();
        record.setId(1);
        record.setUserId(100);
        record.setFoodName("测试食物");
        record.setMealType(1);
        record.setDate("2025-06-24");
        return record;
    }

    @Test
    void testAdd() {
        FoodRecords foodRecords = createTestFoodRecord();

        Result result = foodRecordsController.add(foodRecords);

        verify(foodRecordsService, times(1)).add(foodRecords);
        assertSuccessResult(result);
    }

    @Test
    void testUpdate() {
        FoodRecords foodRecords = createTestFoodRecord();

        Result result = foodRecordsController.update(foodRecords);

        verify(foodRecordsService, times(1)).updateById(foodRecords);
        assertSuccessResult(result);
    }

    @Test
    void testDelete() {
        Result result = foodRecordsController.delete(1);

        verify(foodRecordsService, times(1)).deleteById(1);
        assertSuccessResult(result);
    }

    @Test
    void testDelete2() {
        List<Integer> ids = Arrays.asList(1, 2, 3);
        Result result = foodRecordsController.delete(ids);

        verify(foodRecordsService, times(1)).deleteBatch(ids);
        assertSuccessResult(result);
    }

    @Test
    void testSelectById() {
        FoodRecords expected = createTestFoodRecord();
        when(foodRecordsService.selectById(1)).thenReturn(expected);

        Result result = foodRecordsController.selectById(1);

        verify(foodRecordsService, times(1)).selectById(1);
        assertSuccessResultWithData(result, expected);
    }

    @Test
    void testSelectAll() {
        List<FoodRecords> expected = Arrays.asList(createTestFoodRecord());
        when(foodRecordsService.selectAll(any())).thenReturn(expected);

        Result result = foodRecordsController.selectAll(new FoodRecords());

        verify(foodRecordsService, times(1)).selectAll(any());
        assertSuccessResultWithData(result, expected);
    }

    @Test
    void testSelectPage() {
        List<FoodRecords> records = Arrays.asList(createTestFoodRecord());
        PageInfo<FoodRecords> expected = new PageInfo<>(records);
        when(foodRecordsService.selectPage(any(), anyInt(), anyInt())).thenReturn(expected);

        Result result = foodRecordsController.selectPage(new FoodRecords(), 1, 10);

        verify(foodRecordsService, times(1)).selectPage(any(), anyInt(), anyInt());
        assertSuccessResultWithData(result, expected);
    }

    @Test
    void testGetDailyNutritionSummary() {
        LocalDate date = LocalDate.of(2025, Month.JUNE, 23);
        NutritionSummary expected = new NutritionSummary();
        when(foodRecordsService.getDailyNutritionSummary(1, "2025-06-23")).thenReturn(expected);

        Result result = foodRecordsController.getDailyNutritionSummary(1, date);

        verify(foodRecordsService, times(1)).getDailyNutritionSummary(1, "2025-06-23");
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