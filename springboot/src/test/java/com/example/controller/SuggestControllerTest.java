package com.example.controller;

import com.example.common.Result;
import com.example.entity.Suggest;
import com.example.service.SuggestService;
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

class SuggestControllerTest {

    @Mock
    private SuggestService suggestService;

    @InjectMocks
    private SuggestController suggestController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // 创建测试用的建议对象
    private Suggest createTestSuggest() {
        Suggest suggest = new Suggest();
        suggest.setId(1);
        suggest.setMealType(1); // 早餐
        suggest.setTitle("健康早餐建议");
        suggest.setDescription("一份营养均衡的早餐食谱");
        suggest.setImg("https://example.com/breakfast.jpg");
        suggest.setContent("早餐应包含蛋白质、碳水化合物和健康脂肪...");
        suggest.setUserId(1001);
        suggest.setTime("2025-06-24 08:30:00");
        suggest.setReadCount(100);
        suggest.setUserName("营养师");
        suggest.setUserAvatar("https://example.com/avatar.jpg");
        return suggest;
    }

    @Test
    void testAdd() {
        Suggest suggest = createTestSuggest();

        Result result = suggestController.add(suggest);

        verify(suggestService, times(1)).add(suggest);
        assertSuccessResult(result);
    }

    @Test
    void testUpdate() {
        Suggest suggest = createTestSuggest();

        Result result = suggestController.update(suggest);

        verify(suggestService, times(1)).updateById(suggest);
        assertSuccessResult(result);
    }

    @Test
    void testDelete() {
        Result result = suggestController.delete(1);

        verify(suggestService, times(1)).deleteById(1);
        assertSuccessResult(result);
    }

    @Test
    void testDelete2() {
        List<Integer> ids = Arrays.asList(1, 2, 3);
        Result result = suggestController.delete(ids);

        verify(suggestService, times(1)).deleteBatch(ids);
        assertSuccessResult(result);
    }

    @Test
    void testSelectById() {
        Suggest expected = createTestSuggest();
        when(suggestService.selectById(1)).thenReturn(expected);

        Result result = suggestController.selectById(1);

        verify(suggestService, times(1)).selectById(1);
        assertSuccessResultWithData(result, expected);
    }

    @Test
    void testSelectAll() {
        List<Suggest> expected = Arrays.asList(createTestSuggest());
        when(suggestService.selectAll(any())).thenReturn(expected);

        Result result = suggestController.selectAll(new Suggest());

        verify(suggestService, times(1)).selectAll(any());
        assertSuccessResultWithData(result, expected);
    }

    @Test
    void testSelectPage() {
        List<Suggest> suggests = Arrays.asList(createTestSuggest());
        PageInfo<Suggest> expected = new PageInfo<>(suggests);
        when(suggestService.selectPage(any(), anyInt(), anyInt())).thenReturn(expected);

        Result result = suggestController.selectPage(new Suggest(), 1, 10);

        verify(suggestService, times(1)).selectPage(any(), anyInt(), anyInt());
        assertSuccessResultWithData(result, expected);
    }

    // 辅助断言方法
    private void assertSuccessResult(Result result) {
        Assertions.assertNotNull(result);
        Assertions.assertEquals("200", result.getCode());
        Assertions.assertEquals("请求成功", result.getMsg());
        Assertions.assertNull(result.getData());
    }

    private void assertSuccessResultWithData(Result result, Object expectedData) {
        Assertions.assertNotNull(result);
        Assertions.assertEquals("200", result.getCode());
        Assertions.assertEquals("请求成功", result.getMsg());
        Assertions.assertEquals(expectedData, result.getData());
    }

    private void assertErrorResult(Result result, String expectedCode, String expectedMsg) {
        Assertions.assertNotNull(result);
        Assertions.assertEquals(expectedCode, result.getCode());
        Assertions.assertEquals(expectedMsg, result.getMsg());
        Assertions.assertNull(result.getData());
    }
}