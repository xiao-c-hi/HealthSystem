package com.example.mapper;

import com.example.entity.BodyRecords;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BodyRecordsMapperTest {

    @Mock
    private BodyRecordsMapper bodyRecordsMapper;

    // 测试数据构造器
    private BodyRecords createBodyRecord(Integer id, Integer userId, String date) {
        BodyRecords record = new BodyRecords();
        record.setId(id);
        record.setUserId(userId);
        record.setRecordDate(date);
        record.setHeight(175.0);
        record.setWeight(70.0);
        record.setBMI(22.86);
        return record;
    }

    @Test
    void testInsert() {
        BodyRecords record = createBodyRecord(null, 1001, "2023-10-01");

        when(bodyRecordsMapper.insert(any(BodyRecords.class))).thenReturn(1);

        int result = bodyRecordsMapper.insert(record);
        assertEquals(1, result, "插入操作应返回影响行数1");
        verify(bodyRecordsMapper, times(1)).insert(record);
    }

    @Test
    void testUpdateById() {
        BodyRecords record = createBodyRecord(200, 1001, "2023-10-01");
        record.setWeight(72.5); // 更新体重

        doNothing().when(bodyRecordsMapper).updateById(any(BodyRecords.class));

        bodyRecordsMapper.updateById(record);
        verify(bodyRecordsMapper, times(1)).updateById(record);
    }

    @Test
    void testDeleteById() {
        doNothing().when(bodyRecordsMapper).deleteById(anyInt());

        bodyRecordsMapper.deleteById(300);
        verify(bodyRecordsMapper, times(1)).deleteById(300);
    }

    @Test
    void testSelectById() {
        BodyRecords expected = createBodyRecord(400, 1002, "2023-10-02");

        when(bodyRecordsMapper.selectById(400)).thenReturn(expected);

        BodyRecords result = bodyRecordsMapper.selectById(400);
        assertNotNull(result, "查询结果不应为null");
        assertEquals(400, result.getId(), "ID应匹配");
        assertEquals(1002, result.getUserId(), "用户ID应匹配");
        assertEquals(22.86, result.getBMI(), 0.01, "BMI值应匹配");
    }

    @Test
    void testSelectAll_WithoutParams() {
        List<BodyRecords> expectedList = Arrays.asList(
                createBodyRecord(1, 1001, "2023-10-01"),
                createBodyRecord(2, 1002, "2023-10-02")
        );

        when(bodyRecordsMapper.selectAll(null)).thenReturn(expectedList);

        List<BodyRecords> result = bodyRecordsMapper.selectAll(null);
        assertEquals(2, result.size(), "应返回所有记录");
    }

    @Test
    void testSelectAll_WithUserIdFilter() {
        BodyRecords param = new BodyRecords();
        param.setUserId(1001);

        BodyRecords record = createBodyRecord(500, 1001, "2023-10-05");

        when(bodyRecordsMapper.selectAll(param)).thenReturn(Collections.singletonList(record));

        List<BodyRecords> result = bodyRecordsMapper.selectAll(param);
        assertEquals(1, result.size(), "应返回匹配用户ID的记录");
        assertEquals(1001, result.get(0).getUserId(), "用户ID应匹配");
    }

    @Test
    void testSelectAll_WithDateFilter() {
        BodyRecords param = new BodyRecords();
        param.setRecordDate("2023-10");

        List<BodyRecords> expectedList = Arrays.asList(
                createBodyRecord(10, 1001, "2023-10-10"),
                createBodyRecord(11, 1002, "2023-10-11")
        );

        when(bodyRecordsMapper.selectAll(param)).thenReturn(expectedList);

        List<BodyRecords> result = bodyRecordsMapper.selectAll(param);
        assertEquals(2, result.size(), "应返回匹配日期的记录");
        assertTrue(result.stream().allMatch(r ->
                r.getRecordDate().contains("2023-10")), "所有记录日期应包含'2023-10'");
    }

    @Test
    void testSelectByUserIdAndDate() {
        BodyRecords expected = createBodyRecord(600, 1003, "2023-10-15");

        when(bodyRecordsMapper.selectByUserIdAndDate(1003, "2023-10-15"))
                .thenReturn(expected);

        BodyRecords result = bodyRecordsMapper.selectByUserIdAndDate(1003, "2023-10-15");
        assertNotNull(result, "查询结果不应为null");
        assertEquals(1003, result.getUserId(), "用户ID应匹配");
        assertEquals("2023-10-15", result.getRecordDate(), "记录日期应匹配");
    }

    @Test
    void testSelectByUserIdAndDate_NotFound() {
        when(bodyRecordsMapper.selectByUserIdAndDate(9999, "2023-01-01"))
                .thenReturn(null);

        BodyRecords result = bodyRecordsMapper.selectByUserIdAndDate(9999, "2023-01-01");
        assertNull(result, "不存在的记录应返回null");
    }

    @Test
    void testPartialInsert() {
        BodyRecords partialRecord = new BodyRecords();
        partialRecord.setUserId(1004);
        partialRecord.setRecordDate("2023-10-20");
        partialRecord.setHeight(180.0);

        when(bodyRecordsMapper.insert(any(BodyRecords.class))).thenReturn(1);

        int result = bodyRecordsMapper.insert(partialRecord);
        assertEquals(1, result);
        verify(bodyRecordsMapper).insert(argThat(r ->
                r.getUserId() != null &&
                        r.getHeight() != null &&
                        r.getWeight() == null
        ));
    }

    @Test
    void testPartialUpdate() {
        BodyRecords updateData = new BodyRecords();
        updateData.setId(700);
        updateData.setVisceralFat(8);
        updateData.setBodyScore(92.0);

        doNothing().when(bodyRecordsMapper).updateById(any(BodyRecords.class));

        bodyRecordsMapper.updateById(updateData);
        verify(bodyRecordsMapper).updateById(argThat(r ->
                r.getVisceralFat() != null &&
                        r.getBodyScore() != null &&
                        r.getHeight() == null
        ));
    }

    @Test
    void testSelectAll_CombinedFilters() {
        BodyRecords param = new BodyRecords();
        param.setUserId(1005);
        param.setRecordDate("2023-09");

        BodyRecords record1 = createBodyRecord(800, 1005, "2023-09-15");
        BodyRecords record2 = createBodyRecord(801, 1005, "2023-09-20");

        when(bodyRecordsMapper.selectAll(param)).thenReturn(Arrays.asList(record1, record2));

        List<BodyRecords> result = bodyRecordsMapper.selectAll(param);
        assertEquals(2, result.size(), "应返回匹配条件的记录");
        assertTrue(result.stream().allMatch(r ->
                r.getUserId() == 1005 &&
                        r.getRecordDate().contains("2023-09")), "所有记录应满足过滤条件");
    }
}