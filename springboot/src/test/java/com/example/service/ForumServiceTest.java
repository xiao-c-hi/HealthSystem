package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.Forum;
import com.example.mapper.ForumMapper;
import com.github.pagehelper.PageInfo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

import static org.mockito.Mockito.*;

class ForumServiceTest {

    @Mock
    private ForumMapper forumMapper;

    @InjectMocks
    private ForumService forumService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * 创建测试用的Forum对象
     */
    private Forum createTestForum() {
        Forum forum = new Forum();
        forum.setId(1);
        forum.setTitle("测试论坛帖子");
        forum.setDescription("这是一个测试帖子的简介");
        forum.setImg("http://example.com/cover.jpg");
        forum.setContent("这是一个测试帖子的内容");
        forum.setUserId(1);
        forum.setTime(DateUtil.now());
        forum.setReadCount(100);
        forum.setStatus("1");
        forum.setUserName("testUser");
        forum.setUserAvatar("http://example.com/avatar.jpg");
        return forum;
    }

    @Test
    void testUpdateById_Success() {
        // 准备测试数据
        Forum forum = createTestForum();
        forum.setTitle("更新后的标题");

        // 模拟更新操作
        doNothing().when(forumMapper).updateById(forum);

        // 执行测试
        forumService.updateById(forum);

        // 验证方法调用
        verify(forumMapper, times(1)).updateById(forum);
    }

    @Test
    void testDeleteById_Success() {
        // 准备测试数据
        Integer id = 1;

        // 模拟删除操作
        doNothing().when(forumMapper).deleteById(id);

        // 执行测试
        forumService.deleteById(id);

        // 验证方法调用
        verify(forumMapper, times(1)).deleteById(id);
    }

    @Test
    void testDeleteBatch_Success() {
        // 准备测试数据
        List<Integer> ids = Arrays.asList(1, 2, 3);

        // 模拟删除操作
        doNothing().when(forumMapper).deleteById(anyInt());

        // 执行测试
        forumService.deleteBatch(ids);

        // 验证方法调用
        verify(forumMapper, times(3)).deleteById(anyInt());
    }

    @Test
    void testSelectAll_Success() {
        // 准备测试数据
        Forum condition = new Forum();
        condition.setUserId(1);
        List<Forum> expectedList = Arrays.asList(createTestForum());

        // 模拟查询操作
        when(forumMapper.selectAll(condition)).thenReturn(expectedList);

        // 执行测试
        List<Forum> result = forumService.selectAll(condition);

        // 验证结果
        Assertions.assertEquals(expectedList.size(), result.size());
        verify(forumMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectPage_Success() {
        // 准备测试数据
        Forum condition = new Forum();
        int pageNum = 1;
        int pageSize = 10;
        List<Forum> forumList = Arrays.asList(createTestForum());
        PageInfo<Forum> expectedPageInfo = new PageInfo<>(forumList);

        // 模拟分页查询
        when(forumMapper.selectAll(condition)).thenReturn(forumList);

        // 执行测试
        PageInfo<Forum> result = forumService.selectPage(condition, pageNum, pageSize);

        // 验证结果
        Assertions.assertEquals(expectedPageInfo.getList().size(), result.getList().size());
        verify(forumMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectPage_HandleNullReadCount() {
        // 准备测试数据 - 阅读量为null的论坛帖子
        Forum forum = createTestForum();
        forum.setReadCount(null);
        List<Forum> forumList = Arrays.asList(forum);
        PageInfo<Forum> expectedPageInfo = new PageInfo<>(forumList);

        // 模拟分页查询
        when(forumMapper.selectAll(any(Forum.class))).thenReturn(forumList);

        // 执行测试
        PageInfo<Forum> result = forumService.selectPage(new Forum(), 1, 10);

        // 验证阅读量已被设置为0
        Assertions.assertEquals(0, result.getList().get(0).getReadCount());
        verify(forumMapper, times(1)).selectAll(any(Forum.class));
    }

    @Test
    void testSelectById_Success() {
        // 准备测试数据
        Integer id = 1;
        Forum expectedForum = createTestForum();

        // 模拟查询和更新操作
        doNothing().when(forumMapper).updateReadCountById(id);
        when(forumMapper.selectById(id)).thenReturn(expectedForum);

        // 执行测试
        Forum result = forumService.selectById(id);

        // 验证结果
        Assertions.assertEquals(expectedForum, result);
        verify(forumMapper, times(1)).updateReadCountById(id);
        verify(forumMapper, times(1)).selectById(id);
    }

    @Test
    void testSelectById_NotFound() {
        // 准备测试数据
        Integer id = 999;

        // 模拟查询和更新操作（查询返回null）
        doNothing().when(forumMapper).updateReadCountById(id);
        when(forumMapper.selectById(id)).thenReturn(null);

        // 执行测试
        Forum result = forumService.selectById(id);

        // 验证结果
        Assertions.assertNull(result);
        verify(forumMapper, times(1)).updateReadCountById(id);
        verify(forumMapper, times(1)).selectById(id);
    }
}