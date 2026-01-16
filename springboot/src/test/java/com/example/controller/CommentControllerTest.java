package com.example.controller;

import com.example.common.Result;
import com.example.entity.Comment;
import com.example.service.CommentService;
import com.github.pagehelper.PageInfo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class CommentControllerTest {

    @Mock
    private CommentService commentService;

    @InjectMocks
    private CommentController commentController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAdd() {
        Comment comment = createValidComment();
        Result result = commentController.add(comment);

        verify(commentService, times(1)).add(comment);
        assertEquals("200", result.getCode());
    }

    @Test
    void testUpdate() {
        Comment comment = createValidComment();
        comment.setId(1);
        Result result = commentController.update(comment);

        verify(commentService, times(1)).updateById(comment);
        assertEquals("200", result.getCode());
    }

    @Test
    void testDelete() {
        Result result = commentController.delete(1);

        verify(commentService, times(1)).deleteById(1);
        assertEquals("200", result.getCode());
    }

    @Test
    void testDeleteBatch() {
        List<Integer> ids = Arrays.asList(1, 2, 3);
        Result result = commentController.delete(ids);

        verify(commentService, times(1)).deleteBatch(ids);
        assertEquals("200", result.getCode());
    }

    @Test
    void testDeepDelete() {
        Result result = commentController.deepDelete(1);

        verify(commentService, times(1)).deepDelete(1);
        assertEquals("200", result.getCode());
    }

    @Test
    void testSelectById() {
        Comment mockComment = createValidComment();
        mockComment.setId(1);
        when(commentService.selectById(1)).thenReturn(mockComment);

        Result result = commentController.selectById(1);

        assertEquals("200", result.getCode());
        assertEquals(mockComment, result.getData());
    }

    @Test
    void testSelectAll() {
        List<Comment> mockList = Collections.singletonList(createValidComment());
        when(commentService.selectAll(any())).thenReturn(mockList);

        Result result = commentController.selectAll(new Comment());

        assertEquals("200", result.getCode());
        assertEquals(mockList, result.getData());
    }

    @Test
    void testSelectPage() {
        PageInfo<Comment> mockPage = new PageInfo<>(Collections.singletonList(createValidComment()));
        when(commentService.selectPage(any(), anyInt(), anyInt())).thenReturn(mockPage);

        Result result = commentController.selectPage(new Comment(), 1, 10);

        assertEquals("200", result.getCode());
        assertEquals(mockPage, result.getData());
    }

    @Test
    void testSelectTotal() {
        when(commentService.selectTotal(1)).thenReturn(10);

        Result result = commentController.selectTotal(1);

        assertEquals("200", result.getCode());
        assertEquals(10, result.getData());
    }

    @Test
    void testSelectTree() {
        PageInfo<Comment> mockPage = new PageInfo<>(Collections.singletonList(createValidComment()));
        when(commentService.selectTree(any(), anyInt(), anyInt())).thenReturn(mockPage);

        Result result = commentController.selectTree(new Comment(), 1, 10);

        assertEquals("200", result.getCode());
        assertEquals(mockPage, result.getData());
    }

    @Test
    void testSelectById_NotFound() {
        when(commentService.selectById(1)).thenReturn(null);

        Result result = commentController.selectById(1);

        assertEquals("200", result.getCode());
        assertNull(result.getData());
    }

    @Test
    void testDelete_NotFound() {
        doNothing().when(commentService).deleteById(999);

        Result result = commentController.delete(999);

        assertEquals("200", result.getCode());
    }

    /**
     * 创建有效评论测试数据（匹配实体类字段）
     */
    private Comment createValidComment() {
        Comment comment = new Comment();
        comment.setContent("测试评论内容");
        comment.setUserId(1);
        comment.setPid(0);          // 父评论ID（0表示根评论）
        comment.setFid(100);       // 关联模块ID
        comment.setRootId(100);    // 根节点ID
        comment.setTime("2025-06-24 10:30:00"); // 评论时间
        comment.setUserName("testUser");      // 用户名
        comment.setForumTitle("测试帖子");     // 帖子名
        comment.setUserAvatar("http://example.com/avatar.jpg"); // 头像URL
        // 设置子评论
        Comment childComment = new Comment();
        childComment.setContent("子评论内容");
        comment.setChildren(Collections.singletonList(childComment));
        return comment;
    }
}