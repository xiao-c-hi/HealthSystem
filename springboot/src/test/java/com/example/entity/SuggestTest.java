package com.example.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class SuggestTest {

    @Test
    void testIdGetterSetter() {
        Suggest suggest = new Suggest();
        suggest.setId(1);
        assertEquals(1, suggest.getId(), "ID getter/setter test failed");
    }

    @Test
    void testMealTypeGetterSetter() {
        Suggest suggest = new Suggest();
        suggest.setMealType(2);
        assertEquals(2, suggest.getMealType(), "MealType getter/setter test failed");
    }

    @Test
    void testTitleGetterSetter() {
        Suggest suggest = new Suggest();
        suggest.setTitle("健康早餐建议");
        assertEquals("健康早餐建议", suggest.getTitle(), "Title getter/setter test failed");
    }

    @Test
    void testDescriptionGetterSetter() {
        Suggest suggest = new Suggest();
        suggest.setDescription("简单又营养的早餐搭配");
        assertEquals("简单又营养的早餐搭配", suggest.getDescription(), "Description getter/setter test failed");
    }

    @Test
    void testImgGetterSetter() {
        Suggest suggest = new Suggest();
        suggest.setImg("breakfast.jpg");
        assertEquals("breakfast.jpg", suggest.getImg(), "Img getter/setter test failed");
    }

    @Test
    void testContentGetterSetter() {
        Suggest suggest = new Suggest();
        suggest.setContent("早餐建议包含全麦面包、鸡蛋和水果...");
        assertEquals("早餐建议包含全麦面包、鸡蛋和水果...", suggest.getContent(), "Content getter/setter test failed");
    }

    @Test
    void testUserIdGetterSetter() {
        Suggest suggest = new Suggest();
        suggest.setUserId(1001);
        assertEquals(1001, suggest.getUserId(), "UserId getter/setter test failed");
    }

    @Test
    void testTimeGetterSetter() {
        Suggest suggest = new Suggest();
        suggest.setTime("2023-05-15 08:30:00");
        assertEquals("2023-05-15 08:30:00", suggest.getTime(), "Time getter/setter test failed");
    }

    @Test
    void testReadCountGetterSetter() {
        Suggest suggest = new Suggest();
        suggest.setReadCount(150);
        assertEquals(150, suggest.getReadCount(), "ReadCount getter/setter test failed");
    }

    @Test
    void testUserNameGetterSetter() {
        Suggest suggest = new Suggest();
        suggest.setUserName("营养师小王");
        assertEquals("营养师小王", suggest.getUserName(), "UserName getter/setter test failed");
    }

    @Test
    void testUserAvatarGetterSetter() {
        Suggest suggest = new Suggest();
        suggest.setUserAvatar("nutritionist_avatar.png");
        assertEquals("nutritionist_avatar.png", suggest.getUserAvatar(), "UserAvatar getter/setter test failed");
    }

    @Test
    void testAllArgsConstructor() {
        Suggest suggest = new Suggest();
        suggest.setId(1);
        suggest.setMealType(1);
        suggest.setTitle("健康早餐建议");
        suggest.setDescription("简单又营养的早餐搭配");
        suggest.setImg("breakfast.jpg");
        suggest.setContent("早餐建议包含全麦面包、鸡蛋和水果...");
        suggest.setUserId(1001);
        suggest.setTime("2023-05-15 08:30:00");
        suggest.setReadCount(150);
        suggest.setUserName("营养师小王");
        suggest.setUserAvatar("nutritionist_avatar.png");

        assertEquals(1, suggest.getId());
        assertEquals(1, suggest.getMealType());
        assertEquals("健康早餐建议", suggest.getTitle());
        assertEquals("简单又营养的早餐搭配", suggest.getDescription());
        assertEquals("breakfast.jpg", suggest.getImg());
        assertEquals("早餐建议包含全麦面包、鸡蛋和水果...", suggest.getContent());
        assertEquals(1001, suggest.getUserId());
        assertEquals("2023-05-15 08:30:00", suggest.getTime());
        assertEquals(150, suggest.getReadCount());
        assertEquals("营养师小王", suggest.getUserName());
        assertEquals("nutritionist_avatar.png", suggest.getUserAvatar());
    }
}