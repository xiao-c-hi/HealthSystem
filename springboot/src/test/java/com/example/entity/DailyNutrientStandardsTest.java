package com.example.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DailyNutrientStandardsTest {

    @Test
    void testGetterAndSetterMethods() {
        DailyNutrientStandards standards = new DailyNutrientStandards();

        // 测试所有字段的 getter 和 setter
        standards.setId(1001);
        assertEquals(1001, standards.getId());

        standards.setUserId(2001);
        assertEquals(2001, standards.getUserId());

        standards.setDate("2025-06-24");
        assertEquals("2025-06-24", standards.getDate());

        standards.setAgeRange("18-30");
        assertEquals("18-30", standards.getAgeRange());

        standards.setGender(2);
        assertEquals(2, standards.getGender());

        standards.setWeight(65);
        assertEquals(65, standards.getWeight());

        standards.setHeight(175);
        assertEquals(175, standards.getHeight());

        standards.setEnergy(2500);
        assertEquals(2500, standards.getEnergy());

        standards.setProtein(56000);
        assertEquals(56000, standards.getProtein());

        standards.setVitaminA(900);
        assertEquals(900, standards.getVitaminA());

        standards.setVitaminD(15);
        assertEquals(15, standards.getVitaminD());

        standards.setVitaminE(15);
        assertEquals(15, standards.getVitaminE());

        standards.setVitaminC(90);
        assertEquals(90, standards.getVitaminC());

        standards.setFolicAcid(400);
        assertEquals(400, standards.getFolicAcid());

        standards.setNiacin(16);
        assertEquals(16, standards.getNiacin());

        standards.setVitaminB1(1);
        assertEquals(1, standards.getVitaminB1());

        standards.setVitaminB2(1);
        assertEquals(1, standards.getVitaminB2());

        standards.setVitaminB12(2);
        assertEquals(2, standards.getVitaminB12());

        standards.setCalcium(1000);
        assertEquals(1000, standards.getCalcium());

        standards.setPhosphorus(700);
        assertEquals(700, standards.getPhosphorus());

        standards.setIodine(150);
        assertEquals(150, standards.getIodine());

        standards.setIron(18);
        assertEquals(18, standards.getIron());

        standards.setMagnesium(400);
        assertEquals(400, standards.getMagnesium());

        standards.setZinc(11);
        assertEquals(11, standards.getZinc());

        standards.setUserName("TestUser");
        assertEquals("TestUser", standards.getUserName());
    }

    @Test
    void testGenderBoundaryValues() {
        DailyNutrientStandards standards = new DailyNutrientStandards();

        // 测试有效性别值
        standards.setGender(1);
        assertEquals(1, standards.getGender());

        standards.setGender(4);
        assertEquals(4, standards.getGender());

        // 测试无效性别值（应正常存储）
        standards.setGender(99);
        assertEquals(99, standards.getGender());
    }

    @Test
    void testNullHandling() {
        DailyNutrientStandards standards = new DailyNutrientStandards();

        // 测试可空字段
        standards.setDate(null);
        assertNull(standards.getDate());

        standards.setAgeRange(null);
        assertNull(standards.getAgeRange());

        standards.setUserName(null);
        assertNull(standards.getUserName());
    }
}