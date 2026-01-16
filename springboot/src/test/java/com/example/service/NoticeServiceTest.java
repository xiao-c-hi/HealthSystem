package com.example.service;

import com.example.entity.Notice;
import com.example.mapper.NoticeMapper;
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

class NoticeServiceTest {

    @Mock
    private NoticeMapper noticeMapper;

    @InjectMocks
    private NoticeService noticeService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * 创建测试用的Notice对象
     */
    private Notice createTestNotice() {
        Notice notice = new Notice();
        notice.setId(1);
        notice.setTitle("测试通知");
        notice.setContent("这是一条测试通知的内容");
        notice.setTime("2025-06-24 10:30:00");
        return notice;
    }

    @Test
    void testUpdateById_Success() {
        // 准备测试数据
        Notice notice = createTestNotice();
        notice.setTitle("更新后的通知");

        // 模拟更新操作
        doNothing().when(noticeMapper).updateById(notice);

        // 执行测试
        noticeService.updateById(notice);

        // 验证方法调用
        verify(noticeMapper, times(1)).updateById(notice);
    }

    @Test
    void testDeleteById_Success() {
        // 准备测试数据
        Integer id = 1;

        // 模拟删除操作
        doNothing().when(noticeMapper).deleteById(id);

        // 执行测试
        noticeService.deleteById(id);

        // 验证方法调用
        verify(noticeMapper, times(1)).deleteById(id);
    }

    @Test
    void testDeleteBatch_Success() {
        // 准备测试数据
        List<Integer> ids = Arrays.asList(1, 2, 3);

        // 模拟删除操作
        doNothing().when(noticeMapper).deleteById(anyInt());

        // 执行测试
        noticeService.deleteBatch(ids);

        // 验证方法调用
        verify(noticeMapper, times(3)).deleteById(anyInt());
    }

    @Test
    void testSelectById_Success() {
        // 准备测试数据
        Integer id = 1;
        Notice expectedNotice = createTestNotice();

        // 模拟查询操作
        when(noticeMapper.selectById(id)).thenReturn(expectedNotice);

        // 执行测试
        Notice result = noticeService.selectById(id);

        // 验证结果
        Assertions.assertEquals(expectedNotice, result);
        verify(noticeMapper, times(1)).selectById(id);
    }

    @Test
    void testSelectById_NotFound() {
        // 准备测试数据
        Integer id = 999;

        // 模拟查询操作（返回null）
        when(noticeMapper.selectById(id)).thenReturn(null);

        // 执行测试
        Notice result = noticeService.selectById(id);

        // 验证结果
        Assertions.assertNull(result);
        verify(noticeMapper, times(1)).selectById(id);
    }

    @Test
    void testSelectAll_Success() {
        // 准备测试数据
        Notice condition = new Notice();
        condition.setTitle("测试");
        List<Notice> expectedList = Arrays.asList(createTestNotice());

        // 模拟查询操作
        when(noticeMapper.selectAll(condition)).thenReturn(expectedList);

        // 执行测试
        List<Notice> result = noticeService.selectAll(condition);

        // 验证结果
        Assertions.assertEquals(expectedList.size(), result.size());
        verify(noticeMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectAll_EmptyResult() {
        // 准备测试数据
        Notice condition = new Notice();

        // 模拟查询操作（返回空列表）
        when(noticeMapper.selectAll(condition)).thenReturn(List.of());

        // 执行测试
        List<Notice> result = noticeService.selectAll(condition);

        // 验证结果
        Assertions.assertTrue(result.isEmpty());
        verify(noticeMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectPage_Success() {
        // 准备测试数据
        Notice condition = new Notice();
        int pageNum = 1;
        int pageSize = 10;
        List<Notice> noticeList = Arrays.asList(createTestNotice());
        PageInfo<Notice> expectedPageInfo = new PageInfo<>(noticeList);

        // 模拟分页查询
        when(noticeMapper.selectAll(condition)).thenReturn(noticeList);

        // 执行测试
        PageInfo<Notice> result = noticeService.selectPage(condition, pageNum, pageSize);

        // 验证结果
        Assertions.assertEquals(expectedPageInfo.getList().size(), result.getList().size());
        verify(noticeMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectPage_EmptyResult() {
        // 准备测试数据
        Notice condition = new Notice();
        int pageNum = 1;
        int pageSize = 10;

        // 模拟分页查询（返回空列表）
        when(noticeMapper.selectAll(condition)).thenReturn(List.of());

        // 执行测试
        PageInfo<Notice> result = noticeService.selectPage(condition, pageNum, pageSize);

        // 验证结果
        Assertions.assertTrue(result.getList().isEmpty());
        verify(noticeMapper, times(1)).selectAll(condition);
    }
}