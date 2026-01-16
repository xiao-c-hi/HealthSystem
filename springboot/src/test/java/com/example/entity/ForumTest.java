package com.example.entity;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ForumTest {

    @Test
    void testIdGetterSetter () {
        Forum forum = new Forum ();
        forum.setId (1);
        assertEquals (1, forum.getId (), "ID 属性读写测试失败");
    }

    @Test
    void testTitleGetterSetter () {
        Forum forum = new Forum ();
        forum.setTitle ("健康饮食交流");
        assertEquals ("健康饮食交流", forum.getTitle (), "标题属性读写测试失败");
    }

    @Test
    void testDescriptionGetterSetter () {
        Forum forum = new Forum ();
        forum.setDescription ("分享健康饮食心得和食谱");
        assertEquals ("分享健康饮食心得和食谱", forum.getDescription (), "简介属性读写测试失败");
    }

    @Test
    void testImgGetterSetter () {
        Forum forum = new Forum ();
        forum.setImg ("health_food.jpg");
        assertEquals ("health_food.jpg", forum.getImg (), "封面属性读写测试失败");
    }

    @Test
    void testContentGetterSetter () {
        Forum forum = new Forum ();
        forum.setContent ("今天分享一款高蛋白早餐食谱：鸡蛋 + 全麦面包 + 牛奶...");
        assertEquals ("今天分享一款高蛋白早餐食谱：鸡蛋 + 全麦面包 + 牛奶...", forum.getContent (), "内容属性读写测试失败");
    }

    @Test
    void testUserIdGetterSetter () {
        Forum forum = new Forum ();
        forum.setUserId (1001);
        assertEquals (1001, forum.getUserId (), "用户 ID 属性读写测试失败");
    }

    @Test
    void testTimeGetterSetter () {
        Forum forum = new Forum ();
        forum.setTime ("2023-11-20 14:30:00");
        assertEquals ("2023-11-20 14:30:00", forum.getTime (), "发帖时间属性读写测试失败");
    }

    @Test
    void testReadCountGetterSetter () {
        Forum forum = new Forum ();
        forum.setReadCount (256);
        assertEquals (256, forum.getReadCount (), "浏览量属性读写测试失败");
    }

    @Test
    void testStatusGetterSetter () {
        Forum forum = new Forum ();
        forum.setStatus ("已发布");
        assertEquals ("已发布", forum.getStatus (), "状态属性读写测试失败");
    }

    @Test
    void testUserNameGetterSetter () {
        Forum forum = new Forum ();
        forum.setUserName ("营养达人");
        assertEquals ("营养达人", forum.getUserName (), "用户名属性读写测试失败");
    }

    @Test
    void testUserAvatarGetterSetter () {
        Forum forum = new Forum ();
        forum.setUserAvatar ("user_avatar.png");
        assertEquals ("user_avatar.png", forum.getUserAvatar (), "头像属性读写测试失败");
    }

    @Test
    void testAllPropertiesCombination () {
        Forum forum = new Forum ();
        forum.setId (1);
        forum.setTitle ("健康饮食交流");
        forum.setDescription ("分享健康饮食心得和食谱");
        forum.setImg ("health_food.jpg");
        forum.setContent ("今天分享一款高蛋白早餐食谱：鸡蛋 + 全麦面包 + 牛奶...");
        forum.setUserId (1001);
        forum.setTime ("2023-11-20 14:30:00");
        forum.setReadCount (256);
        forum.setStatus ("已发布");
        forum.setUserName ("营养达人");
        forum.setUserAvatar ("user_avatar.png");

        assertEquals (1, forum.getId (), "ID 属性验证失败");
        assertEquals ("健康饮食交流", forum.getTitle (), "标题属性验证失败");
        assertEquals ("分享健康饮食心得和食谱", forum.getDescription (), "简介属性验证失败");
        assertEquals ("health_food.jpg", forum.getImg (), "封面属性验证失败");
        assertEquals ("今天分享一款高蛋白早餐食谱：鸡蛋 + 全麦面包 + 牛奶...", forum.getContent (), "内容属性验证失败");
        assertEquals (1001, forum.getUserId (), "用户 ID 属性验证失败");
        assertEquals ("2023-11-20 14:30:00", forum.getTime (), "发帖时间属性验证失败");
        assertEquals (256, forum.getReadCount (), "浏览量属性验证失败");
        assertEquals ("已发布", forum.getStatus (), "状态属性验证失败");
        assertEquals ("营养达人", forum.getUserName (), "用户名属性验证失败");
        assertEquals ("user_avatar.png", forum.getUserAvatar (), "头像属性验证失败");
    }
}