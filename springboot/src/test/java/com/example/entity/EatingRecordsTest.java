package com.example.entity;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class EatingRecordsTest {

    @Test
    void testIdGetterSetter () {
        EatingRecords record = new EatingRecords ();
        record.setId (1);
        assertEquals (1, record.getId (), "ID 属性读写测试失败");
    }

    @Test
    void testUserIdGetterSetter () {
        EatingRecords record = new EatingRecords ();
        record.setUserId (1001);
        assertEquals (1001, record.getUserId (), "用户 ID 属性读写测试失败");
    }

    @Test
    void testFoodsNameGetterSetter () {
        EatingRecords record = new EatingRecords ();
        record.setFoodsName ("鸡胸肉沙拉");
        assertEquals ("鸡胸肉沙拉", record.getFoodsName (), "食物名称属性读写测试失败");
    }

    @Test
    void testCalorieGetterSetter () {
        EatingRecords record = new EatingRecords ();
        record.setCalorie (320.5);
        assertEquals (320.5, record.getCalorie (), 0.001, "热量属性读写测试失败");
    }

    @Test
    void testProteinGetterSetter () {
        EatingRecords record = new EatingRecords ();
        record.setProtein (28.5);
        assertEquals (28.5, record.getProtein (), 0.001, "蛋白质属性读写测试失败");
    }

    @Test
    void testFatGetterSetter () {
        EatingRecords record = new EatingRecords ();
        record.setFat (12.3);
        assertEquals (12.3, record.getFat (), 0.001, "脂肪属性读写测试失败");
    }

    @Test
    void testCarbohydrateGetterSetter () {
        EatingRecords record = new EatingRecords ();
        record.setCarbohydrate (15.7);
        assertEquals (15.7, record.getCarbohydrate (), 0.001, "碳水化合物属性读写测试失败");
    }

    @Test
    void testVitaminAGetterSetter () {
        EatingRecords record = new EatingRecords ();
        record.setVitaminA (800);
        assertEquals (800, record.getVitaminA (), "维生素 A 属性读写测试失败");
    }

    @Test
    void testVitaminB1GetterSetter () {
        EatingRecords record = new EatingRecords ();
        record.setVitaminB1 (0.8);
        assertEquals (0.8, record.getVitaminB1 (), 0.001, "维生素 B1 属性读写测试失败");
    }

    @Test
    void testVitaminB2GetterSetter () {
        EatingRecords record = new EatingRecords ();
        record.setVitaminB2 (0.6);
        assertEquals (0.6, record.getVitaminB2 (), 0.001, "维生素 B2 属性读写测试失败");
    }

    @Test
    void testNiacinGetterSetter () {
        EatingRecords record = new EatingRecords ();
        record.setNiacin (15.2);
        assertEquals (15.2, record.getNiacin (), 0.001, "烟酸属性读写测试失败");
    }

    @Test
    void testVitaminCGetterSetter () {
        EatingRecords record = new EatingRecords ();
        record.setVitaminC (65.0);
        assertEquals (65.0, record.getVitaminC (), 0.001, "维生素 C 属性读写测试失败");
    }

    @Test
    void testCalciumGetterSetter () {
        EatingRecords record = new EatingRecords ();
        record.setCalcium (120.5);
        assertEquals (120.5, record.getCalcium (), 0.001, "钙属性读写测试失败");
    }

    @Test
    void testIronGetterSetter () {
        EatingRecords record = new EatingRecords ();
        record.setIron (2.3);
        assertEquals (2.3, record.getIron (), 0.001, "铁属性读写测试失败");
    }

    @Test
    void testDateGetterSetter () {
        EatingRecords record = new EatingRecords ();
        record.setDate ("2023-12-05");
        assertEquals ("2023-12-05", record.getDate (), "记录日期属性读写测试失败");
    }

    @Test
    void testUserNameGetterSetter () {
        EatingRecords record = new EatingRecords ();
        record.setUserName ("健身达人");
        assertEquals ("健身达人", record.getUserName (), "用户名属性读写测试失败");
    }

    @Test
    void testAllPropertiesCombination () {
        EatingRecords record = new EatingRecords ();
        record.setId (1);
        record.setUserId (1001);
        record.setFoodsName ("鸡胸肉沙拉");
        record.setCalorie (320.5);
        record.setProtein (28.5);
        record.setFat (12.3);
        record.setCarbohydrate (15.7);
        record.setVitaminA (800);
        record.setVitaminB1 (0.8);
        record.setVitaminB2 (0.6);
        record.setNiacin (15.2);
        record.setVitaminC (65.0);
        record.setCalcium (120.5);
        record.setIron (2.3);
        record.setDate ("2023-12-05");
        record.setUserName ("健身达人");

        assertEquals (1, record.getId ());
        assertEquals (1001, record.getUserId ());
        assertEquals ("鸡胸肉沙拉", record.getFoodsName ());
        assertEquals (320.5, record.getCalorie (), 0.001);
        assertEquals (28.5, record.getProtein (), 0.001);
        assertEquals (12.3, record.getFat (), 0.001);
        assertEquals (15.7, record.getCarbohydrate (), 0.001);
        assertEquals (800, record.getVitaminA ());
        assertEquals (0.8, record.getVitaminB1 (), 0.001);
        assertEquals (0.6, record.getVitaminB2 (), 0.001);
        assertEquals (15.2, record.getNiacin (), 0.001);
        assertEquals (65.0, record.getVitaminC (), 0.001);
        assertEquals (120.5, record.getCalcium (), 0.001);
        assertEquals (2.3, record.getIron (), 0.001);
        assertEquals ("2023-12-05", record.getDate ());
        assertEquals ("健身达人", record.getUserName ());
    }
}