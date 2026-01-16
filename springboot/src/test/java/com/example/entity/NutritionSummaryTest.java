package com.example.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class NutritionSummaryTest {

    @Test
    void testDateGetterSetter() {
        NutritionSummary summary = new NutritionSummary();
        summary.setDate("2023-05-21");
        assertEquals("2023-05-21", summary.getDate(), "Date getter/setter test failed");
    }

    @Test
    void testTotalCalorieGetterSetter() {
        NutritionSummary summary = new NutritionSummary();
        summary.setTotalCalorie(1850);
        assertEquals(1850, summary.getTotalCalorie(), "TotalCalorie getter/setter test failed");
    }

    @Test
    void testTotalProteinGetterSetter() {
        NutritionSummary summary = new NutritionSummary();
        summary.setTotalProtein(75.2);
        assertEquals(75.2, summary.getTotalProtein(), 0.001, "TotalProtein getter/setter test failed");
    }

    @Test
    void testTotalFatGetterSetter() {
        NutritionSummary summary = new NutritionSummary();
        summary.setTotalFat(65.8);
        assertEquals(65.8, summary.getTotalFat(), 0.001, "TotalFat getter/setter test failed");
    }

    @Test
    void testTotalCarbohydrateGetterSetter() {
        NutritionSummary summary = new NutritionSummary();
        summary.setTotalCarbohydrate(245.3);
        assertEquals(245.3, summary.getTotalCarbohydrate(), 0.001, "TotalCarbohydrate getter/setter test failed");
    }

    @Test
    void testTotalVitaminAGetterSetter() {
        NutritionSummary summary = new NutritionSummary();
        summary.setTotalVitaminA(800);
        assertEquals(800, summary.getTotalVitaminA(), "TotalVitaminA getter/setter test failed");
    }

    @Test
    void testTotalVitaminB1GetterSetter() {
        NutritionSummary summary = new NutritionSummary();
        summary.setTotalVitaminB1(1.5);
        assertEquals(1.5, summary.getTotalVitaminB1(), 0.001, "TotalVitaminB1 getter/setter test failed");
    }

    @Test
    void testTotalVitaminB2GetterSetter() {
        NutritionSummary summary = new NutritionSummary();
        summary.setTotalVitaminB2(1.8);
        assertEquals(1.8, summary.getTotalVitaminB2(), 0.001, "TotalVitaminB2 getter/setter test failed");
    }

    @Test
    void testTotalNiacinGetterSetter() {
        NutritionSummary summary = new NutritionSummary();
        summary.setTotalNiacin(16.2);
        assertEquals(16.2, summary.getTotalNiacin(), 0.001, "TotalNiacin getter/setter test failed");
    }

    @Test
    void testTotalVitaminCGetterSetter() {
        NutritionSummary summary = new NutritionSummary();
        summary.setTotalVitaminC(75.0);
        assertEquals(75.0, summary.getTotalVitaminC(), 0.001, "TotalVitaminC getter/setter test failed");
    }

    @Test
    void testTotalCalciumGetterSetter() {
        NutritionSummary summary = new NutritionSummary();
        summary.setTotalCalcium(850.5);
        assertEquals(850.5, summary.getTotalCalcium(), 0.001, "TotalCalcium getter/setter test failed");
    }

    @Test
    void testTotalIronGetterSetter() {
        NutritionSummary summary = new NutritionSummary();
        summary.setTotalIron(14.2);
        assertEquals(14.2, summary.getTotalIron(), 0.001, "TotalIron getter/setter test failed");
    }

    @Test
    void testAllArgsConstructor() {
        NutritionSummary summary = new NutritionSummary();
        summary.setDate("2023-05-21");
        summary.setTotalCalorie(1850);
        summary.setTotalProtein(75.2);
        summary.setTotalFat(65.8);
        summary.setTotalCarbohydrate(245.3);
        summary.setTotalVitaminA(800);
        summary.setTotalVitaminB1(1.5);
        summary.setTotalVitaminB2(1.8);
        summary.setTotalNiacin(16.2);
        summary.setTotalVitaminC(75.0);
        summary.setTotalCalcium(850.5);
        summary.setTotalIron(14.2);

        assertEquals("2023-05-21", summary.getDate());
        assertEquals(1850, summary.getTotalCalorie());
        assertEquals(75.2, summary.getTotalProtein(), 0.001);
        assertEquals(65.8, summary.getTotalFat(), 0.001);
        assertEquals(245.3, summary.getTotalCarbohydrate(), 0.001);
        assertEquals(800, summary.getTotalVitaminA());
        assertEquals(1.5, summary.getTotalVitaminB1(), 0.001);
        assertEquals(1.8, summary.getTotalVitaminB2(), 0.001);
        assertEquals(16.2, summary.getTotalNiacin(), 0.001);
        assertEquals(75.0, summary.getTotalVitaminC(), 0.001);
        assertEquals(850.5, summary.getTotalCalcium(), 0.001);
        assertEquals(14.2, summary.getTotalIron(), 0.001);
    }
}