package com.example.entity;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class FoodRecordsTest {

    @Test
    void testIdGetterSetter () {
        FoodRecords record = new FoodRecords ();
        record.setId (1);
        assertEquals (1, record.getId (), "记录 ID 属性读写测试失败");
    }

    @Test
    void testUserIdGetterSetter () {
        FoodRecords record = new FoodRecords ();
        record.setUserId (1001);
        assertEquals (1001, record.getUserId (), "用户 ID 属性读写测试失败");
    }

    @Test
    void testFoodNameGetterSetter () {
        FoodRecords record = new FoodRecords ();
        record.setFoodName ("全麦面包");
        assertEquals ("全麦面包", record.getFoodName (), "食物名称属性读写测试失败");
    }

    @Test
    void testMealTypeGetterSetter () {
        FoodRecords record = new FoodRecords ();
        record.setMealType (1);
        assertEquals (1, record.getMealType (), "餐次类型属性读写测试失败");
    }

    @Test
    void testImageUrlGetterSetter() {
        FoodRecords record = new FoodRecords();
        record.setImageUrl("https://example.com/breakfast.jpg");
        assertEquals("https://example.com/breakfast.jpg", record.getImageUrl ()," 食物图片 URL 属性读写测试失败 ");
    }

    @Test
    void testDateGetterSetter () {
        FoodRecords record = new FoodRecords ();
        record.setDate ("2023-11-25");
        assertEquals ("2023-11-25", record.getDate (), "记录日期属性读写测试失败");
    }

    @Test
    void testUserNameGetterSetter () {
        FoodRecords record = new FoodRecords ();
        record.setUserName ("健康食客");
        assertEquals ("健康食客", record.getUserName (), "用户名属性读写测试失败");
    }

    @Test
    void testAllPropertiesCombination () {
        FoodRecords record = new FoodRecords ();
        record.setId (1);
        record.setUserId (1001);
        record.setFoodName ("全麦面包");
        record.setMealType (1);
        record.setImageUrl ("https://example.com/breakfast.jpg");
        record.setDate ("2023-11-25");
        record.setUserName ("健康食客");

        assertEquals (1, record.getId (), "记录 ID 属性验证失败");
        assertEquals (1001, record.getUserId (), "用户 ID 属性验证失败");
        assertEquals ("全麦面包", record.getFoodName (), "食物名称属性验证失败");
        assertEquals (1, record.getMealType (), "餐次类型属性验证失败");
        assertEquals ("https://example.com/breakfast.jpg", record.getImageUrl ()," 食物图片 URL 属性验证失败 ");
        assertEquals ("2023-11-25", record.getDate (), "记录日期属性验证失败");
        assertEquals ("健康食客", record.getUserName (), "用户名属性验证失败");
    }
}