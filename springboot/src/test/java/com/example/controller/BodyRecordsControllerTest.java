package com.example.controller;

import com.example.common.Result;
import com.example.entity.BodyRecords;
import com.example.service.BodyRecordsService;
import com.github.pagehelper.PageInfo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.*;

class BodyRecordsControllerTest {

    @Mock
    private BodyRecordsService bodyRecordsService;

    @InjectMocks
    private BodyRecordsController bodyRecordsController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAdd() {
        BodyRecords bodyRecords = createValidBodyRecords();

        Result result = bodyRecordsController.add(bodyRecords);

        verify(bodyRecordsService, times(1)).add(bodyRecords);
        Assertions.assertEquals("200", result.getCode()); // 验证成功状态码
    }

    @Test
    void testUpdate() {
        BodyRecords bodyRecords = createValidBodyRecords();
        bodyRecords.setId(1); // 设置ID用于更新

        Result result = bodyRecordsController.update(bodyRecords);

        verify(bodyRecordsService, times(1)).updateById(bodyRecords);
        Assertions.assertEquals("200", result.getCode());
    }

    @Test
    void testDelete() {
        Result result = bodyRecordsController.delete(1);

        verify(bodyRecordsService, times(1)).deleteById(1);
        Assertions.assertEquals("200", result.getCode());
    }

    @Test
    void testDeleteBatch() {
        List<Integer> ids = Arrays.asList(1, 2, 3);

        Result result = bodyRecordsController.delete(ids);

        verify(bodyRecordsService, times(1)).deleteBatch(ids);
        Assertions.assertEquals("200", result.getCode());
    }

    @Test
    void testSelectById() {
        BodyRecords mockRecords = createValidBodyRecords();
        mockRecords.setId(1);
        when(bodyRecordsService.selectById(1)).thenReturn(mockRecords);

        Result result = bodyRecordsController.selectById(1);

        Assertions.assertEquals("200", result.getCode());
        Assertions.assertEquals(mockRecords, result.getData());
    }

    @Test
    void testSelectAll() {
        List<BodyRecords> mockList = Collections.singletonList(createValidBodyRecords());
        when(bodyRecordsService.selectAll(any(BodyRecords.class))).thenReturn(mockList);

        Result result = bodyRecordsController.selectAll(new BodyRecords());

        Assertions.assertEquals("200", result.getCode());
        Assertions.assertEquals(mockList, result.getData());
    }

    @Test
    void testSelectPage() {
        PageInfo<BodyRecords> mockPage = new PageInfo<>(Collections.singletonList(createValidBodyRecords()));
        when(bodyRecordsService.selectPage(any(BodyRecords.class), anyInt(), anyInt())).thenReturn(mockPage);

        Result result = bodyRecordsController.selectPage(new BodyRecords(), 1, 10);

        Assertions.assertEquals("200", result.getCode());
        Assertions.assertEquals(mockPage, result.getData());
    }

    @Test
    void testSelectById_NotFound() {
        when(bodyRecordsService.selectById(1)).thenReturn(null);

        Result result = bodyRecordsController.selectById(1);

        Assertions.assertEquals("200", result.getCode());
        Assertions.assertNull(result.getData());
    }

    @Test
    void testDelete_NotFound() {
        doNothing().when(bodyRecordsService).deleteById(999); // 模拟删除不存在的ID

        Result result = bodyRecordsController.delete(999);

        Assertions.assertEquals("200", result.getCode());
    }

    /**
     * 创建有效身体记录测试数据（仅包含基础字段）
     */
    private BodyRecords createValidBodyRecords() {
        BodyRecords records = new BodyRecords();
        records.setUserId(1);                 // 用户ID
        records.setHeight(175.0);             // 身高(cm)
        records.setWeight(65.5);              // 体重(kg)
        records.setBodyWater(55.0);           // 身体总水分(%)
        records.setProtein(18.0);             // 蛋白质(%)
        records.setFat(20.5);                 // 脂肪(kg)
        records.setMuscle(35.2);              // 肌肉(kg)
        records.setBasalMetabolism(1700.0);   // 基础代谢率(kcal)
        records.setVisceralFat(5);            // 内脏脂肪等级
        records.setRecordDate("2025-06-24");  // 记录日期
        records.setUserName("testUser");      // 用户名
        records.setDerivedData(31.3);         // 体脂率(直接设置计算结果)
        records.setBMI(21.4);                 // BMI(直接设置计算结果)
        records.setBodyScore(82.0);           // 身体分数(直接设置计算结果)
        return records;
    }
}