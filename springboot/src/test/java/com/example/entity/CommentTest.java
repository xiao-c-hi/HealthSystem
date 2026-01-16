package com.example.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CommentTest {
    @Mock
    List<Comment> children;

    @InjectMocks
    Comment comment;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetterAndSetterMethods() {
        // 测试基本字段
        comment.setId(1);
        assertEquals(1, comment.getId());

        comment.setContent("Great post!");
        assertEquals("Great post!", comment.getContent());

        comment.setUserId(100);
        assertEquals(100, comment.getUserId());

        comment.setTime("2023-06-15 10:30:00");
        assertEquals("2023-06-15 10:30:00", comment.getTime());

        comment.setPid(5);
        assertEquals(5, comment.getPid());

        comment.setFid(20);
        assertEquals(20, comment.getFid());

        comment.setRootId(2);
        assertEquals(2, comment.getRootId());

        comment.setUserName("JohnDoe");
        assertEquals("JohnDoe", comment.getUserName());

        comment.setForumTitle("Nutrition Guide");
        assertEquals("Nutrition Guide", comment.getForumTitle());

        comment.setUserAvatar("avatar.jpg");
        assertEquals("avatar.jpg", comment.getUserAvatar());

        // 测试children列表
        assertSame(children, comment.getChildren());
    }

    @Test
    void testChildrenListInteraction() {
        // 创建两个子评论
        Comment child1 = new Comment();
        child1.setId(11);
        Comment child2 = new Comment();
        child2.setId(12);

        // 设置模拟行为
        when(children.size()).thenReturn(2);
        when(children.get(0)).thenReturn(child1);
        when(children.get(1)).thenReturn(child2);

        // 设置子评论列表
        comment.setChildren(children);

        // 验证children列表行为
        assertSame(children, comment.getChildren());
        assertEquals(2, comment.getChildren().size());
        assertEquals(11, comment.getChildren().get(0).getId());
        assertEquals(12, comment.getChildren().get(1).getId());

        // 验证模拟交互
        verify(children, times(2)).size();
        verify(children, times(1)).get(0);
        verify(children, times(1)).get(1);
    }

    @Test
    void testNullHandling() {
        // 测试null值处理
        comment.setContent(null);
        assertNull(comment.getContent());

        comment.setTime(null);
        assertNull(comment.getTime());

        comment.setUserName(null);
        assertNull(comment.getUserName());

        comment.setForumTitle(null);
        assertNull(comment.getForumTitle());

        comment.setUserAvatar(null);
        assertNull(comment.getUserAvatar());

        comment.setChildren(null);
        assertNull(comment.getChildren());
    }

    @Test
    void testCommentHierarchy() {
        // 创建父评论
        Comment parent = new Comment();
        parent.setId(1);
        parent.setContent("Parent comment");

        // 设置当前评论为子评论
        comment.setPid(parent.getId());
        comment.setRootId(parent.getId());
        comment.setContent("Child comment");

        // 验证层级关系
        assertEquals(1, comment.getPid());
        assertEquals(1, comment.getRootId());
        assertEquals("Child comment", comment.getContent());
    }
}