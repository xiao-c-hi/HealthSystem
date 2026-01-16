package com.example.controller;

import com.example.common.Result;
import com.example.entity.NutritionFunctions;
import com.example.service.NutritionFunctionsService;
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

class NutritionFunctionsControllerTest {

    @Mock
    private NutritionFunctionsService nutritionFunctionsService;

    @InjectMocks
    private NutritionFunctionsController nutritionFunctionsController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // 创建测试用的营养功能对象
    private NutritionFunctions createTestNutritionFunction() {
        NutritionFunctions function = new NutritionFunctions();
        function.setId(1);
        function.setUserId(1001);
        function.setNutrientName("蛋白质");
        function.setFunctionDescription("构成机体的重要生物活性物质");
        function.setDate("2025-06-24");
        return function;
    }

    @Test
    void testAdd() {
        NutritionFunctions function = createTestNutritionFunction();

        Result result = nutritionFunctionsController.add(function);

        verify(nutritionFunctionsService, times(1)).add(function);
        assertSuccessResult(result);
    }

    @Test
    void testUpdate() {
        NutritionFunctions function = createTestNutritionFunction();

        Result result = nutritionFunctionsController.update(function);

        verify(nutritionFunctionsService, times(1)).updateById(function);
        assertSuccessResult(result);
    }

    @Test
    void testDelete() {
        Result result = nutritionFunctionsController.delete(1);

        verify(nutritionFunctionsService, times(1)).deleteById(1);
        assertSuccessResult(result);
    }

    @Test
    void testDelete2() {
        List<Integer> ids = Arrays.asList(1, 2, 3);
        Result result = nutritionFunctionsController.delete(ids);

        verify(nutritionFunctionsService, times(1)).deleteBatch(ids);
        assertSuccessResult(result);
    }

    @Test
    void testSelectById() {
        NutritionFunctions expected = createTestNutritionFunction();
        when(nutritionFunctionsService.selectById(1)).thenReturn(expected);

        Result result = nutritionFunctionsController.selectById(1);

        verify(nutritionFunctionsService, times(1)).selectById(1);
        assertSuccessResultWithData(result, expected);
    }

    @Test
    void testSelectAll() {
        List<NutritionFunctions> expected = Arrays.asList(createTestNutritionFunction());
        when(nutritionFunctionsService.selectAll(any())).thenReturn(expected);

        Result result = nutritionFunctionsController.selectAll(new NutritionFunctions());

        verify(nutritionFunctionsService, times(1)).selectAll(any());
        assertSuccessResultWithData(result, expected);
    }

    @Test
    void testSelectPage() {
        List<NutritionFunctions> functions = Arrays.asList(createTestNutritionFunction());
        PageInfo<NutritionFunctions> expected = new PageInfo<>(functions);
        when(nutritionFunctionsService.selectPage(any(), anyInt(), anyInt())).thenReturn(expected);

        Result result = nutritionFunctionsController.selectPage(new NutritionFunctions(), 1, 10);

        verify(nutritionFunctionsService, times(1)).selectPage(any(), anyInt(), anyInt());
        assertSuccessResultWithData(result, expected);
    }

    @Test
    void testSelectByNutrientName() {
        String nutrientName = "蛋白质";
        List<NutritionFunctions> expected = Arrays.asList(createTestNutritionFunction());
        when(nutritionFunctionsService.selectByNutrientName(nutrientName)).thenReturn(expected);

        Result result = nutritionFunctionsController.selectByNutrientName(nutrientName);

        verify(nutritionFunctionsService, times(1)).selectByNutrientName(nutrientName);
        assertSuccessResultWithData(result, expected);
    }

    @Test
    void testSelectByFunctionDescription() {
        String functionDescription = "构成机体的重要生物活性物质";
        List<NutritionFunctions> expected = Arrays.asList(createTestNutritionFunction());
        when(nutritionFunctionsService.selectByFunctionDescription(functionDescription)).thenReturn(expected);

        Result result = nutritionFunctionsController.selectByFunctionDescription(functionDescription);

        verify(nutritionFunctionsService, times(1)).selectByFunctionDescription(functionDescription);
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