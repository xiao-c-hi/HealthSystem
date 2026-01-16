package com.example.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class BodyRecordsTest {
    private BodyRecords bodyRecords;

    @BeforeEach
    void setUp() {
        bodyRecords = new BodyRecords();
    }

    // 测试所有基本字段的 getter/setter
    @Test
    void testGetterAndSetterMethods() {
        bodyRecords.setId(1);
        assertEquals(1, bodyRecords.getId());

        bodyRecords.setUserId(100);
        assertEquals(100, bodyRecords.getUserId());

        bodyRecords.setHeight(175.0);
        assertEquals(175.0, bodyRecords.getHeight());

        bodyRecords.setWeight(70.0);
        assertEquals(70.0, bodyRecords.getWeight());

        bodyRecords.setBodyWater(55.0);
        assertEquals(55.0, bodyRecords.getBodyWater());

        bodyRecords.setProtein(18.0);
        assertEquals(18.0, bodyRecords.getProtein());

        bodyRecords.setFat(25.0);
        assertEquals(25.0, bodyRecords.getFat());

        bodyRecords.setMuscle(50.0);
        assertEquals(50.0, bodyRecords.getMuscle());

        bodyRecords.setBasalMetabolism(1800.0);
        assertEquals(1800.0, bodyRecords.getBasalMetabolism());

        bodyRecords.setVisceralFat(8);
        assertEquals(8, bodyRecords.getVisceralFat());

        bodyRecords.setRecordDate("2023-06-15");
        assertEquals("2023-06-15", bodyRecords.getRecordDate());

        bodyRecords.setDerivedData(28.0);
        assertEquals(28.0, bodyRecords.getDerivedData());

        bodyRecords.setBMI(22.86);
        assertEquals(22.86, bodyRecords.getBMI());

        bodyRecords.setBodyScore(85.0);
        assertEquals(85.0, bodyRecords.getBodyScore());

        bodyRecords.setUserName("JohnDoe");
        assertEquals("JohnDoe", bodyRecords.getUserName());
    }

    // 测试体脂率计算方法
    @ParameterizedTest
    @MethodSource("provideDerivedDataTestCases")
    void testCalculateDerivedData(Double weight, Double fat, Double expected) {
        bodyRecords.setWeight(weight);
        bodyRecords.setFat(fat);

        Double result = bodyRecords.calculateDerivedData();

        if (expected == null) {
            assertNull(result);
        } else {
            assertEquals(expected, result, 0.01);
        }
    }

    private static Stream<Arguments> provideDerivedDataTestCases() {
        return Stream.of(
                // weight, fat, expected
                Arguments.of(70.0, 20.0, 28.57),  // 20/70*100=28.57
                Arguments.of(65.0, 15.0, 23.08),   // 15/65*100=23.08
                Arguments.of(null, 20.0, null),     // weight missing
                Arguments.of(70.0, null, null),     // fat missing
                Arguments.of(0.0, 20.0, null),      // weight zero
                Arguments.of(-5.0, 20.0, null)      // negative weight
        );
    }

    // 测试BMI计算方法
    @ParameterizedTest
    @MethodSource("provideBMITestCases")
    void testCalculateBMI(Double height, Double weight, Double expected) {
        bodyRecords.setHeight(height);
        bodyRecords.setWeight(weight);

        Double result = bodyRecords.calculateBMI();

        if (expected == null) {
            assertNull(result);
        } else {
            assertEquals(expected, result, 0.01);
        }
    }

    private static Stream<Arguments> provideBMITestCases() {
        return Stream.of(
                // height, weight, expected
                Arguments.of(175.0, 70.0, 22.86),  // 70/(1.75*1.75)=22.86
                Arguments.of(180.0, 80.0, 24.69),   // 80/(1.80*1.80)=24.69
                Arguments.of(null, 70.0, null),      // height missing
                Arguments.of(175.0, null, null),    // weight missing
                Arguments.of(0.0, 70.0, null),      // height zero
                Arguments.of(175.0, 0.0, 0.0),      // weight zero
                Arguments.of(-175.0, 70.0, null)    // negative height
        );
    }

    // 测试身体分数计算方法
    @ParameterizedTest
    @MethodSource("provideBodyScoreTestCases")
    void testCalculateBodyScore(Double weight, Double fat, Double height, Double expected) {
        bodyRecords.setWeight(weight);
        bodyRecords.setFat(fat);
        bodyRecords.setHeight(height);

        Double result = bodyRecords.calculateBodyScore();

        if (expected == null) {
            assertNull(result);
        } else {
            assertEquals(expected, result, 0.01);
        }
    }

    private static Stream<Arguments> provideBodyScoreTestCases() {
        return Stream.of(
                // weight, fat, height, expected
                // 健康范围：BMI=22.86(100分), 体脂率=28.57%(100分) -> 100*0.6+100*0.4=100
                Arguments.of(70.0, 20.0, 175.0, 100.0),

                // 超重：BMI=27.78(70分), 体脂率=30.0%(40分) -> 70*0.6+40*0.4=58
                Arguments.of(80.0, 24.0, 170.0, 58.0),

                // 肥胖：BMI=31.25(40分), 体脂率=35.0%(40分) -> 40*0.6+40*0.4=40
                Arguments.of(100.0, 35.0, 180.0, 40.0),

                // 体重不足：BMI=17.0(60分), 体脂率=10.0%(60分) -> 60*0.6+60*0.4=60
                Arguments.of(50.0, 5.0, 170.0, 60.0),

                // 混合情况：BMI=25.0(70分), 体脂率=20.0%(100分) -> 70*0.6+100*0.4=82
                Arguments.of(70.0, 14.0, 170.0, 82.0),

                // 缺失数据
                Arguments.of(null, 20.0, 175.0, null),
                Arguments.of(70.0, null, 175.0, null),
                Arguments.of(70.0, 20.0, null, null)
        );
    }

    // 测试边界值和特殊情况
    @Test
    void testEdgeCases() {
        // 测试空值处理
        bodyRecords.setRecordDate(null);
        assertNull(bodyRecords.getRecordDate());

        bodyRecords.setUserName(null);
        assertNull(bodyRecords.getUserName());

        // 测试极小值
        bodyRecords.setHeight(0.001);
        bodyRecords.setWeight(0.001);
        bodyRecords.setFat(0.0001);
        assertNotNull(bodyRecords.calculateDerivedData());
        assertNotNull(bodyRecords.calculateBMI());

        // 测试极大值
        bodyRecords.setHeight(300.0);
        bodyRecords.setWeight(500.0);
        bodyRecords.setFat(300.0);
        assertNotNull(bodyRecords.calculateDerivedData());
        assertNotNull(bodyRecords.calculateBMI());
    }
}