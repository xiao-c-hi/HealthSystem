package com.example.entity;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class NoticeTest {

    @Test
    void testIdGetterSetter () {
        Notice notice = new Notice ();
        notice.setId (1);
        assertEquals (1, notice.getId (), "ID 属性读写测试失败");
    }

    @Test
    void testTitleGetterSetter () {
        Notice notice = new Notice ();
        notice.setTitle ("系统公告");
        assertEquals ("系统公告", notice.getTitle (), "标题属性读写测试失败");
    }

    @Test
    void testContentGetterSetter () {
        Notice notice = new Notice ();
        notice.setContent ("平台将于 2023 年 12 月 25 日进行系统升级");
        assertEquals ("平台将于 2023 年 12 月 25 日进行系统升级", notice.getContent (), "内容属性读写测试失败");
    }

    @Test
    void testTimeGetterSetter () {
        Notice notice = new Notice ();
        notice.setTime ("2023-12-20 10:30:00");
        assertEquals ("2023-12-20 10:30:00", notice.getTime (), "时间属性读写测试失败");
    }

    @Test
    void testAllPropertiesCombination () {
        Notice notice = new Notice ();
        notice.setId (1);
        notice.setTitle ("重要通知");
        notice.setContent ("请用户及时更新 APP 至最新版本");
        notice.setTime ("2023-11-15 09:00:00");

        assertEquals (1, notice.getId (), "ID 属性验证失败");
        assertEquals ("重要通知", notice.getTitle (), "标题属性验证失败");
        assertEquals ("请用户及时更新 APP 至最新版本", notice.getContent (), "内容属性验证失败");
        assertEquals ("2023-11-15 09:00:00", notice.getTime (), "时间属性验证失败");
    }
}