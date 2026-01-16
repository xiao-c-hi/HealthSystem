package com.example.controller;

import com.example.common.Result;
import com.example.entity.Notice;
import com.example.service.NoticeService;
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

class NoticeControllerTest {

    @Mock
    private NoticeService noticeService;

    @InjectMocks
    private NoticeController noticeController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    private Notice createTestNotice() {
        Notice notice = new Notice();
        notice.setId(1);
        notice.setTitle("测试通知标题");
        notice.setContent("这是一条测试通知内容");
        notice.setTime("2025-06-24 10:00:00");
        return notice;
    }

    @Test
    void testAdd() {
        Notice notice = createTestNotice();

        Result result = noticeController.add(notice);

        verify(noticeService, times(1)).add(notice);
        assertSuccessResult(result);
    }

    @Test
    void testUpdate() {
        Notice notice = createTestNotice();

        Result result = noticeController.update(notice);

        verify(noticeService, times(1)).updateById(notice);
        assertSuccessResult(result);
    }

    @Test
    void testDelete() {
        Result result = noticeController.delete(1);

        verify(noticeService, times(1)).deleteById(1);
        assertSuccessResult(result);
    }

    @Test
    void testDelete2() {
        List<Integer> ids = Arrays.asList(1, 2, 3);
        Result result = noticeController.delete(ids);

        verify(noticeService, times(1)).deleteBatch(ids);
        assertSuccessResult(result);
    }

    @Test
    void testSelectById() {
        Notice expected = createTestNotice();
        when(noticeService.selectById(1)).thenReturn(expected);

        Result result = noticeController.selectById(1);

        verify(noticeService, times(1)).selectById(1);
        assertSuccessResultWithData(result, expected);
    }

    @Test
    void testSelectAll() {
        List<Notice> expected = Arrays.asList(createTestNotice());
        when(noticeService.selectAll(any())).thenReturn(expected);

        Result result = noticeController.selectAll(new Notice());

        verify(noticeService, times(1)).selectAll(any());
        assertSuccessResultWithData(result, expected);
    }

    @Test
    void testSelectPage() {
        List<Notice> notices = Arrays.asList(createTestNotice());
        PageInfo<Notice> expected = new PageInfo<>(notices);
        when(noticeService.selectPage(any(), anyInt(), anyInt())).thenReturn(expected);

        Result result = noticeController.selectPage(new Notice(), 1, 10);

        verify(noticeService, times(1)).selectPage(any(), anyInt(), anyInt());
        assertSuccessResultWithData(result, expected);
    }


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