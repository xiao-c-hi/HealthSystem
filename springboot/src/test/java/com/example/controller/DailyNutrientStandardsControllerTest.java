package com.example.controller;

import com.example.common.Result;
import com.example.entity.DailyNutrientStandards;
import com.example.service.DailyNutrientStandardsService;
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

class DailyNutrientStandardsControllerTest {

    @Mock
    private DailyNutrientStandardsService dailyNutrientStandardsService;

    @InjectMocks
    private DailyNutrientStandardsController dailyNutrientStandardsController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAdd() {
        DailyNutrientStandards standards = createValidStandards();
        Result result = dailyNutrientStandardsController.add(standards);

        verify(dailyNutrientStandardsService, times(1)).add(standards);
        assertEquals("200", result.getCode());
    }

    @Test
    void testUpdate() {
        DailyNutrientStandards standards = createValidStandards();
        standards.setId(1);
        Result result = dailyNutrientStandardsController.update(standards);

        verify(dailyNutrientStandardsService, times(1)).updateById(standards);
        assertEquals("200", result.getCode());
    }

    @Test
    void testDelete() {
        Result result = dailyNutrientStandardsController.delete(1);

        verify(dailyNutrientStandardsService, times(1)).deleteById(1);
        assertEquals("200", result.getCode());
    }

    @Test
    void testDeleteBatch() {
        List<Integer> ids = Arrays.asList(1, 2, 3);
        Result result = dailyNutrientStandardsController.delete(ids);

        verify(dailyNutrientStandardsService, times(1)).deleteBatch(ids);
        assertEquals("200", result.getCode());
    }

    @Test
    void testSelectById() {
        DailyNutrientStandards mockStandards = createValidStandards();
        mockStandards.setId(1);
        when(dailyNutrientStandardsService.selectById(1)).thenReturn(mockStandards);

        Result result = dailyNutrientStandardsController.selectById(1);

        assertEquals("200", result.getCode());
        assertEquals(mockStandards, result.getData());
    }

    @Test
    void testSelectAll() {
        List<DailyNutrientStandards> mockList = Collections.singletonList(createValidStandards());
        when(dailyNutrientStandardsService.selectAll(any())).thenReturn(mockList);

        Result result = dailyNutrientStandardsController.selectAll(new DailyNutrientStandards());

        assertEquals("200", result.getCode());
        assertEquals(mockList, result.getData());
    }

    @Test
    void testSelectPage() {
        PageInfo<DailyNutrientStandards> mockPage = new PageInfo<>(Collections.singletonList(createValidStandards()));
        when(dailyNutrientStandardsService.selectPage(any(), anyInt(), anyInt())).thenReturn(mockPage);

        Result result = dailyNutrientStandardsController.selectPage(new DailyNutrientStandards(), 1, 10);

        assertEquals("200", result.getCode());
        assertEquals(mockPage, result.getData());
    }

    @Test
    void testQueryByCondition() {
        List<DailyNutrientStandards> mockList = Collections.singletonList(createValidStandards());
        when(dailyNutrientStandardsService.selectByCondition("18-25", 1, 60, 170)).thenReturn(mockList);

        Result result = dailyNutrientStandardsController.queryByCondition("18-25", 1, 60, 170);

        assertEquals("200", result.getCode());
        assertEquals(mockList, result.getData());
    }

    @Test
    void testQueryByCondition2() {
        List<DailyNutrientStandards> mockList = Collections.singletonList(createValidStandards());
        when(dailyNutrientStandardsService.selectByCondition2("30-40", 0)).thenReturn(mockList);

        Result result = dailyNutrientStandardsController.queryByCondition2("30-40", 0);

        assertEquals("200", result.getCode());
        assertEquals(mockList, result.getData());
    }

    @Test
    void testSelectById_NotFound() {
        when(dailyNutrientStandardsService.selectById(1)).thenReturn(null);

        Result result = dailyNutrientStandardsController.selectById(1);

        assertEquals("200", result.getCode());
        assertNull(result.getData());
    }

    @Test
    void testDelete_NotFound() {
        doNothing().when(dailyNutrientStandardsService).deleteById(999);

        Result result = dailyNutrientStandardsController.delete(999);

        assertEquals("200", result.getCode());
    }

    private DailyNutrientStandards createValidStandards() {
        DailyNutrientStandards standards = new DailyNutrientStandards();
        standards.setUserId(1);           // 用户ID
        standards.setDate("2025-06-24");  // 记录日期
        standards.setAgeRange("18-25");   // 年龄范围
        standards.setGender(1);           // 性别：1-男
        standards.setWeight(70);          // 体重(kg)
        standards.setHeight(175);         // 身高(cm)
        standards.setEnergy(2200);        // 热能(kcal)
        standards.setProtein(75);         // 蛋白质(g)
        standards.setVitaminA(900);       // 维生素A(μg)
        standards.setVitaminD(15);        // 维生素D(μg)
        standards.setVitaminE(15);        // 维生素E(mg)
        standards.setVitaminC(90);        // 维生素C(mg)
        standards.setFolicAcid(400);      // 叶酸(μg)
        standards.setNiacin(16);          // 烟酸(mg)
        standards.setVitaminB1(1);      // 维生素B1(mg)
        standards.setVitaminB2(1);      // 维生素B2(mg)
        standards.setVitaminB12(2);     // 维生素B12(μg)
        standards.setCalcium(1000);       // 钙(mg)
        standards.setPhosphorus(700);     // 磷(mg)
        standards.setIodine(150);         // 碘(μg)
        standards.setIron(8);             // 铁(mg)
        standards.setMagnesium(400);      // 镁(mg)
        standards.setZinc(11);            // 锌(mg)
        standards.setUserName("testUser");// 用户名
        return standards;
    }
}