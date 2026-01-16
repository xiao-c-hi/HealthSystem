package com.example.service;

import com.example.common.Result;
import com.example.entity.EatingRecords;
import com.example.exception.CustomException;
import com.example.mapper.EatingRecordsMapper;
import com.github.pagehelper.PageInfo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

class EatingRecordsServiceTest {

    @Mock
    private EatingRecordsMapper eatingRecordsMapper;

    @InjectMocks
    private EatingRecordsService eatingRecordsService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * 创建有效饮食记录测试数据
     */
    private EatingRecords createValidEatingRecords() {
        EatingRecords records = new EatingRecords();
        records.setUserId(1);                 // 用户ID
        records.setFoodsName("苹果");          // 食物名称
        records.setCalorie(52.0);             // 热量(kcal/100g)
        records.setProtein(0.2);              // 蛋白质(g/100g)
        records.setFat(0.2);                  // 脂肪(g/100g)
        records.setCarbohydrate(13.6);        // 碳水化合物(g/100g)
        records.setVitaminA(8);               // 维生素A(IU/100g)
        records.setVitaminB1(0.06);           // 维生素B1(mg/100g)
        records.setVitaminB2(0.02);           // 维生素B2(mg/100g)
        records.setNiacin(0.1);               // 烟酸(mg/100g)
        records.setVitaminC(4.0);             // 维生素C(mg/100g)
        records.setCalcium(4.0);              // 钙(mg/100g)
        records.setIron(0.6);                 // 铁(mg/100g)
        records.setDate("2025-06-24");        // 记录日期
        records.setUserName("testUser");      // 用户名
        return records;
    }

    @Test
    void testAdd_DuplicateRecord() {
        // 准备测试数据
        EatingRecords records = createValidEatingRecords();
        records.setId(null); // 确保是新记录

        // 模拟数据库查询结果（存在相同记录）
        when(eatingRecordsMapper.selectByUserIdAndDate(records.getUserId(), records.getDate()))
                .thenReturn(new EatingRecords());

        // 执行测试并验证异常
        Assertions.assertThrows(CustomException.class, () -> {
            eatingRecordsService.add(records);
        });

        // 验证方法调用
        verify(eatingRecordsMapper, times(1)).selectByUserIdAndDate(records.getUserId(), records.getDate());
        verify(eatingRecordsMapper, never()).insert(records);
    }

    @Test
    void testUpdateById_Success() {
        // 准备测试数据
        EatingRecords records = createValidEatingRecords();
        records.setCalorie(60.0); // 更新卡路里值

        // 模拟更新操作
        doNothing().when(eatingRecordsMapper).updateById(records);

        // 执行测试
        eatingRecordsService.updateById(records);

        // 验证方法调用
        verify(eatingRecordsMapper, times(1)).updateById(records);
    }

    @Test
    void testDeleteById_Success() {
        // 准备测试数据
        Integer id = 1;

        // 模拟删除操作
        doNothing().when(eatingRecordsMapper).deleteById(id);

        // 执行测试
        eatingRecordsService.deleteById(id);

        // 验证方法调用
        verify(eatingRecordsMapper, times(1)).deleteById(id);
    }

    @Test
    void testSelectById_Success() {
        // 准备测试数据
        Integer id = 1;
        EatingRecords expectedRecords = createValidEatingRecords();

        // 模拟查询操作
        when(eatingRecordsMapper.selectById(id)).thenReturn(expectedRecords);

        // 执行测试
        EatingRecords result = eatingRecordsService.selectById(id);

        // 验证结果
        Assertions.assertEquals(expectedRecords, result);
        verify(eatingRecordsMapper, times(1)).selectById(id);
    }

    @Test
    void testSelectAll_Success() {
        // 准备测试数据
        EatingRecords condition = new EatingRecords();
        condition.setUserId(1);
        List<EatingRecords> expectedList = Arrays.asList(createValidEatingRecords());

        // 模拟查询操作
        when(eatingRecordsMapper.selectAll(condition)).thenReturn(expectedList);

        // 执行测试
        List<EatingRecords> result = eatingRecordsService.selectAll(condition);

        // 验证结果
        Assertions.assertEquals(expectedList.size(), result.size());
        verify(eatingRecordsMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectPage_Success() {
        // 准备测试数据
        EatingRecords condition = new EatingRecords();
        int pageNum = 1;
        int pageSize = 10;
        List<EatingRecords> recordsList = Arrays.asList(createValidEatingRecords());
        PageInfo<EatingRecords> expectedPageInfo = new PageInfo<>(recordsList);

        // 模拟分页查询
        when(eatingRecordsMapper.selectAll(condition)).thenReturn(recordsList);

        // 执行测试
        PageInfo<EatingRecords> result = eatingRecordsService.selectPage(condition, pageNum, pageSize);

        // 验证结果
        Assertions.assertEquals(expectedPageInfo.getList().size(), result.getList().size());
        verify(eatingRecordsMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectFoodsByNutrient_Success() {
        // 准备测试数据
        String nutrient = "维生素C";
        List<EatingRecords> expectedList = Arrays.asList(createValidEatingRecords());

        // 模拟查询操作
        when(eatingRecordsMapper.selectFoodsByNutrient(nutrient)).thenReturn(expectedList);

        // 执行测试
        List<EatingRecords> result = eatingRecordsService.selectFoodsByNutrient(nutrient);

        // 验证结果
        Assertions.assertEquals(expectedList.size(), result.size());
        verify(eatingRecordsMapper, times(1)).selectFoodsByNutrient(nutrient);
    }
}