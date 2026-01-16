package com.example.service;

import com.example.entity.Suggest;
import com.example.mapper.SuggestMapper;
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

class SuggestServiceTest {

    @Mock
    private SuggestMapper suggestMapper;

    @InjectMocks
    private SuggestService suggestService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * 创建测试用的Suggest对象
     */
    private Suggest createTestSuggest() {
        Suggest suggest = new Suggest();
        suggest.setId(1);
        suggest.setMealType(1); // 早餐
        suggest.setTitle("健康早餐建议");
        suggest.setDescription("营养丰富的早餐建议");
        suggest.setImg("http://example.com/breakfast.jpg");
        suggest.setContent("早餐应包含蛋白质、碳水化合物和健康脂肪...");
        suggest.setUserId(100);
        suggest.setTime("2025-06-24 10:30:00");
        suggest.setReadCount(100);
        suggest.setUserName("testUser");
        suggest.setUserAvatar("http://example.com/avatar.jpg");
        return suggest;
    }

    @Test
    void testUpdateById_Success() {
        // 准备测试数据
        Suggest suggest = createTestSuggest();
        suggest.setTitle("更新后的早餐建议");

        // 模拟更新操作
        doNothing().when(suggestMapper).updateById(suggest);

        // 执行测试
        suggestService.updateById(suggest);

        // 验证方法调用
        verify(suggestMapper, times(1)).updateById(suggest);
    }

    @Test
    void testDeleteById_Success() {
        // 准备测试数据
        Integer id = 1;

        // 模拟删除操作
        doNothing().when(suggestMapper).deleteById(id);

        // 执行测试
        suggestService.deleteById(id);

        // 验证方法调用
        verify(suggestMapper, times(1)).deleteById(id);
    }

    @Test
    void testDeleteBatch_Success() {
        // 准备测试数据
        List<Integer> ids = Arrays.asList(1, 2, 3);

        // 模拟删除操作
        doNothing().when(suggestMapper).deleteById(anyInt());

        // 执行测试
        suggestService.deleteBatch(ids);

        // 验证方法调用
        verify(suggestMapper, times(3)).deleteById(anyInt());
    }

    @Test
    void testSelectById_Success() {
        // 准备测试数据
        Integer id = 1;
        Suggest expectedSuggest = createTestSuggest();

        // 模拟查询和更新操作
        doNothing().when(suggestMapper).updateReadCountById(id);
        when(suggestMapper.selectById(id)).thenReturn(expectedSuggest);

        // 执行测试
        Suggest result = suggestService.selectById(id);

        // 验证结果
        Assertions.assertEquals(expectedSuggest, result);
        verify(suggestMapper, times(1)).updateReadCountById(id);
        verify(suggestMapper, times(1)).selectById(id);
    }

    @Test
    void testSelectById_NotFound() {
        // 准备测试数据
        Integer id = 999;

        // 模拟查询和更新操作（查询返回null）
        doNothing().when(suggestMapper).updateReadCountById(id);
        when(suggestMapper.selectById(id)).thenReturn(null);

        // 执行测试
        Suggest result = suggestService.selectById(id);

        // 验证结果
        Assertions.assertNull(result);
        verify(suggestMapper, times(1)).updateReadCountById(id);
        verify(suggestMapper, times(1)).selectById(id);
    }

    @Test
    void testSelectAll_Success() {
        // 准备测试数据
        Suggest condition = new Suggest();
        condition.setUserId(100);
        List<Suggest> expectedList = Arrays.asList(createTestSuggest());

        // 模拟查询操作
        when(suggestMapper.selectAll(condition)).thenReturn(expectedList);

        // 执行测试
        List<Suggest> result = suggestService.selectAll(condition);

        // 验证结果
        Assertions.assertEquals(expectedList.size(), result.size());
        verify(suggestMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectAll_EmptyResult() {
        // 准备测试数据
        Suggest condition = new Suggest();

        // 模拟查询操作（返回空列表）
        when(suggestMapper.selectAll(condition)).thenReturn(List.of());

        // 执行测试
        List<Suggest> result = suggestService.selectAll(condition);

        // 验证结果
        Assertions.assertTrue(result.isEmpty());
        verify(suggestMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectPage_Success() {
        // 准备测试数据
        Suggest condition = new Suggest();
        int pageNum = 1;
        int pageSize = 10;
        List<Suggest> suggestList = Arrays.asList(createTestSuggest());
        PageInfo<Suggest> expectedPageInfo = new PageInfo<>(suggestList);

        // 模拟分页查询
        when(suggestMapper.selectAll(condition)).thenReturn(suggestList);

        // 执行测试
        PageInfo<Suggest> result = suggestService.selectPage(condition, pageNum, pageSize);

        // 验证结果
        Assertions.assertEquals(expectedPageInfo.getList().size(), result.getList().size());
        verify(suggestMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectPage_HandleNullReadCount() {
        // 准备测试数据 - 阅读量为null的建议
        Suggest suggest = createTestSuggest();
        suggest.setReadCount(null);
        List<Suggest> suggestList = Arrays.asList(suggest);
        PageInfo<Suggest> expectedPageInfo = new PageInfo<>(suggestList);

        // 模拟分页查询
        when(suggestMapper.selectAll(any(Suggest.class))).thenReturn(suggestList);

        // 执行测试
        PageInfo<Suggest> result = suggestService.selectPage(new Suggest(), 1, 10);

        // 验证阅读量已被设置为0
        Assertions.assertEquals(0, result.getList().get(0).getReadCount());
        verify(suggestMapper, times(1)).selectAll(any(Suggest.class));
    }
}