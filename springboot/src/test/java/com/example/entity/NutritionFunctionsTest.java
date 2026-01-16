package com.example.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class NutritionFunctionsTest {

    @Test
    void testIdGetterSetter () {
        NutritionFunctions functions = new NutritionFunctions ();
        functions.setId (1);
        assertEquals (1, functions.getId (), "ID getter/setter 测试失败");
    }

    @Test
    void testUserIdGetterSetter () {
        NutritionFunctions functions = new NutritionFunctions ();
        functions.setUserId (1001);
        assertEquals (1001, functions.getUserId (), "用户 ID getter/setter 测试失败");
    }

    @Test
    void testNutrientNameGetterSetter () {
        NutritionFunctions functions = new NutritionFunctions ();
        functions.setNutrientName ("维生素 C");
        assertEquals ("维生素 C", functions.getNutrientName (), "营养素名称 getter/setter 测试失败");
    }

    @Test
    void testFunctionDescriptionGetterSetter () {
        NutritionFunctions functions = new NutritionFunctions ();
        functions.setFunctionDescription ("增强免疫力，促进胶原蛋白合成");
        assertEquals ("增强免疫力，促进胶原蛋白合成", functions.getFunctionDescription (), "作用描述 getter/setter 测试失败");
    }

    @Test
    void testDateGetterSetter () {
        NutritionFunctions functions = new NutritionFunctions ();
        functions.setDate ("2023-06-24");
        assertEquals ("2023-06-24", functions.getDate (), "记录日期 getter/setter 测试失败");
    }

    @Test
    void testAllArgsConstructor () {
        NutritionFunctions functions = new NutritionFunctions ();
        functions.setId (1);
        functions.setUserId (1001);
        functions.setNutrientName ("维生素 C");
        functions.setFunctionDescription ("增强免疫力，促进胶原蛋白合成");
        functions.setDate ("2023-06-24");

        assertEquals (1, functions.getId ());
        assertEquals (1001, functions.getUserId ());
        assertEquals ("维生素 C", functions.getNutrientName ());
        assertEquals ("增强免疫力，促进胶原蛋白合成", functions.getFunctionDescription ());
        assertEquals ("2023-06-24", functions.getDate ());
    }
}