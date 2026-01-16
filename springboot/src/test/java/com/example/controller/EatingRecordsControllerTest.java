package com.example.controller;

import com.example.common.Result;
import com.example.entity.EatingRecords;
import com.example.service.EatingRecordsService;
import com.github.pagehelper.PageInfo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class EatingRecordsControllerTest {

    @Mock
    private EatingRecordsService eatingRecordsService;

    @InjectMocks
    private EatingRecordsController eatingRecordsController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAdd() {
        EatingRecords records = createValidEatingRecords();
        Result result = eatingRecordsController.add(records);

        verify(eatingRecordsService, times(1)).add(records);
        assertEquals("200", result.getCode());
    }

    @Test
    void testUpdate() {
        EatingRecords records = createValidEatingRecords();
        records.setId(1);
        Result result = eatingRecordsController.update(records);

        verify(eatingRecordsService, times(1)).updateById(records);
        assertEquals("200", result.getCode());
    }

    @Test
    void testDelete() {
        Result result = eatingRecordsController.delete(1);

        verify(eatingRecordsService, times(1)).deleteById(1);
        assertEquals("200", result.getCode());
    }

    @Test
    void testDeleteBatch() {
        List<Integer> ids = Arrays.asList(1, 2, 3);
        Result result = eatingRecordsController.delete(ids);

        verify(eatingRecordsService, times(1)).deleteBatch(ids);
        assertEquals("200", result.getCode());
    }

    @Test
    void testSelectById() {
        EatingRecords mockRecords = createValidEatingRecords();
        mockRecords.setId(1);
        when(eatingRecordsService.selectById(1)).thenReturn(mockRecords);

        Result result = eatingRecordsController.selectById(1);

        assertEquals("200", result.getCode());
        assertEquals(mockRecords, result.getData());
    }

    @Test
    void testSelectAll() {
        List<EatingRecords> mockList = Collections.singletonList(createValidEatingRecords());
        when(eatingRecordsService.selectAll(any())).thenReturn(mockList);

        Result result = eatingRecordsController.selectAll(new EatingRecords());

        assertEquals("200", result.getCode());
        assertEquals(mockList, result.getData());
    }

    @Test
    void testSelectPage() {
        EatingRecords queryParams = new EatingRecords();
        queryParams.setFoodsName("苹果");
        PageInfo<EatingRecords> mockPage = new PageInfo<>(Collections.singletonList(createValidEatingRecords()));
        when(eatingRecordsService.selectPage(queryParams, 1, 10)).thenReturn(mockPage);

        Result result = eatingRecordsController.selectPage(queryParams, 1, 10, "苹果");

        assertEquals("200", result.getCode());
        assertEquals(mockPage, result.getData());
    }

    @Test
    void testSelectFoodsByNutrient() {
        List<EatingRecords> mockList = Collections.singletonList(createValidEatingRecords());
        when(eatingRecordsService.selectFoodsByNutrient("蛋白质")).thenReturn(mockList);

        Result result = eatingRecordsController.selectFoodsByNutrient("蛋白质");

        assertEquals("200", result.getCode());
        assertEquals(mockList, result.getData());
    }

    @Test
    void testSelectById_NotFound() {
        when(eatingRecordsService.selectById(1)).thenReturn(null);

        Result result = eatingRecordsController.selectById(1);

        assertEquals("200", result.getCode());
        assertNull(result.getData());
    }

    @Test
    void testDelete_NotFound() {
        doNothing().when(eatingRecordsService).deleteById(999);

        Result result = eatingRecordsController.delete(999);

        assertEquals("200", result.getCode());
    }

    /**
     * 创建有效饮食记录测试数据
     */
    private EatingRecords createValidEatingRecords() {
        EatingRecords records = new EatingRecords();
        records.setUserId(1);                 // 用户ID
        records.setFoodsName("苹果");          // 食物名称
        records.setCalorie(52.0);              // 热量(kcal/100g)
        records.setProtein(0.2);               // 蛋白质(g/100g)
        records.setFat(0.2);                   // 脂肪(g/100g)
        records.setCarbohydrate(13.6);         // 碳水化合物(g/100g)
        records.setVitaminA(8);                // 维生素A(IU/100g)
        records.setVitaminB1(0.06);            // 维生素B1(mg/100g)
        records.setVitaminB2(0.02);            // 维生素B2(mg/100g)
        records.setNiacin(0.1);                // 烟酸(mg/100g)
        records.setVitaminC(4.0);              // 维生素C(mg/100g)
        records.setCalcium(4.0);               // 钙(mg/100g)
        records.setIron(0.6);                  // 铁(mg/100g)
        records.setDate("2025-06-24");         // 记录日期
        records.setUserName("testUser");       // 用户名
        return records;
    }
}