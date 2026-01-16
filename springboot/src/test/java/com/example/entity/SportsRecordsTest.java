package com.example.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class SportsRecordsTest {

    @Test
    void testIdGetterSetter() {
        SportsRecords record = new SportsRecords();
        record.setId(1);
        assertEquals(1, record.getId(), "ID getter/setter test failed");
    }

    @Test
    void testUserIdGetterSetter() {
        SportsRecords record = new SportsRecords();
        record.setUserId(1001);
        assertEquals(1001, record.getUserId(), "UserId getter/setter test failed");
    }

    @Test
    void testTypeGetterSetter() {
        SportsRecords record = new SportsRecords();
        record.setType("跑步");
        assertEquals("跑步", record.getType(), "Type getter/setter test failed");
    }

    @Test
    void testDuringGetterSetter() {
        SportsRecords record = new SportsRecords();
        record.setDuring(30);
        assertEquals(30, record.getDuring(), "During getter/setter test failed");
    }

    @Test
    void testDistanceGetterSetter() {
        SportsRecords record = new SportsRecords();
        record.setDistance(5.2);
        assertEquals(5.2, record.getDistance(), 0.001, "Distance getter/setter test failed");
    }

    @Test
    void testCalorieGetterSetter() {
        SportsRecords record = new SportsRecords();
        record.setCalorie(320.5);
        assertEquals(320.5, record.getCalorie(), 0.001, "Calorie getter/setter test failed");
    }

    @Test
    void testDateGetterSetter() {
        SportsRecords record = new SportsRecords();
        record.setDate("2023-05-20");
        assertEquals("2023-05-20", record.getDate(), "Date getter/setter test failed");
    }

    @Test
    void testUserNameGetterSetter() {
        SportsRecords record = new SportsRecords();
        record.setUserName("运动达人");
        assertEquals("运动达人", record.getUserName(), "UserName getter/setter test failed");
    }

    @Test
    void testTotalDuringGetterSetter() {
        SportsRecords record = new SportsRecords();
        record.setTotalDuring(150);
        assertEquals(150, record.getTotalDuring(), "TotalDuring getter/setter test failed");
    }

    @Test
    void testTotalDistanceGetterSetter() {
        SportsRecords record = new SportsRecords();
        record.setTotalDistance(25.8);
        assertEquals(25.8, record.getTotalDistance(), 0.001, "TotalDistance getter/setter test failed");
    }

    @Test
    void testTotalCalorieGetterSetter() {
        SportsRecords record = new SportsRecords();
        record.setTotalCalorie(1680.2);
        assertEquals(1680.2, record.getTotalCalorie(), 0.001, "TotalCalorie getter/setter test failed");
    }

    @Test
    void testAllArgsConstructor() {
        SportsRecords record = new SportsRecords();
        record.setId(1);
        record.setUserId(1001);
        record.setType("跑步");
        record.setDuring(30);
        record.setDistance(5.2);
        record.setCalorie(320.5);
        record.setDate("2023-05-20");
        record.setUserName("运动达人");
        record.setTotalDuring(150);
        record.setTotalDistance(25.8);
        record.setTotalCalorie(1680.2);

        assertEquals(1, record.getId());
        assertEquals(1001, record.getUserId());
        assertEquals("跑步", record.getType());
        assertEquals(30, record.getDuring());
        assertEquals(5.2, record.getDistance(), 0.001);
        assertEquals(320.5, record.getCalorie(), 0.001);
        assertEquals("2023-05-20", record.getDate());
        assertEquals("运动达人", record.getUserName());
        assertEquals(150, record.getTotalDuring());
        assertEquals(25.8, record.getTotalDistance(), 0.001);
        assertEquals(1680.2, record.getTotalCalorie(), 0.001);
    }
}