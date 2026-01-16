package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.Comment;
import com.example.mapper.CommentMapper;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CommentServiceTest {

    @Mock
    private CommentMapper commentMapper;

    @InjectMocks
    private CommentService commentService;

    private Comment rootComment;
    private Comment childComment;

    @BeforeEach
    void setUp() {
        // 初始化根评论
        rootComment = new Comment();
        rootComment.setId(1);
        rootComment.setPid(null);
        rootComment.setContent("Root comment");

        // 初始化子评论
        childComment = new Comment();
        childComment.setId(2);
        childComment.setPid(1);
        childComment.setContent("Child comment");
        childComment.setRootId(1);
    }

    @Test
    void add_ShouldSetTimeAndRootId_WhenRootComment() {
        // 模拟当前时间
        String mockTime = "2023-10-01 12:00:00";
        try (MockedStatic<DateUtil> mockedDateUtil = mockStatic(DateUtil.class)) {
            mockedDateUtil.when(DateUtil::now).thenReturn(mockTime);

            // 模拟Mapper插入操作
            doAnswer(invocation -> {
                Comment comment = invocation.getArgument(0);
                comment.setId(100); // 设置模拟ID
                return null;
            }).when(commentMapper).insert(any(Comment.class));

            // 创建根评论
            Comment newComment = new Comment();
            newComment.setContent("New root comment");

            // 执行添加操作
            commentService.add(newComment);

            // 验证
            assertEquals(mockTime, newComment.getTime());
            assertEquals(100, newComment.getRootId()); // 验证rootId设置为自身ID
            verify(commentMapper).insert(newComment);
            verify(commentMapper).updateById(newComment); // 更新rootId
        }
    }

    @Test
    void add_ShouldInheritRootId_WhenChildComment() {
        // 模拟父评论查询
        when(commentMapper.selectById(1)).thenReturn(rootComment);
        rootComment.setRootId(100); // 设置父评论的rootId

        // 执行添加子评论
        childComment.setTime(null);
        commentService.add(childComment);

        // 验证
        assertEquals(100, childComment.getRootId()); // 继承父评论的rootId
        verify(commentMapper).insert(childComment);
        verify(commentMapper, never()).updateById(childComment); // 不应更新
    }

    @Test
    void deleteById_ShouldCallMapper() {
        commentService.deleteById(1);
        verify(commentMapper).deleteById(1);
    }

    @Test
    void deepDelete_ShouldRecursivelyDelete() {
        // 模拟子评论列表
        List<Comment> children = Arrays.asList(childComment);
        when(commentMapper.selectByPid(1)).thenReturn(children);

        // 执行递归删除
        commentService.deepDelete(1);

        // 验证递归调用
        verify(commentMapper).deleteById(1); // 删除自身
        verify(commentMapper).selectByPid(1); // 查询子评论
        verify(commentMapper).deleteById(2); // 删除子评论
    }

    @Test
    void deleteBatch_ShouldDeleteAllIds() {
        List<Integer> ids = Arrays.asList(1, 2, 3);
        commentService.deleteBatch(ids);
        verify(commentMapper, times(3)).deleteById(anyInt());
    }

    @Test
    void selectTree_ShouldBuildHierarchy() {
        // 模拟分页数据
        List<Comment> rootComments = Arrays.asList(rootComment);
        List<Comment> childComments = Arrays.asList(childComment);

        // 模拟Mapper调用
        when(commentMapper.selectRootByFid(any())).thenReturn(rootComments);
        when(commentMapper.selectByRootId(1)).thenReturn(childComments);

        // 执行查询
        PageInfo<Comment> result = commentService.selectTree(new Comment(), 1, 10);

        // 验证树形结构
        assertEquals(1, result.getList().size());
        Comment resultRoot = result.getList().get(0);
        assertEquals(1, resultRoot.getChildren().size());
        assertEquals(childComment, resultRoot.getChildren().get(0));
    }

    @Test
    void updateById_ShouldCallMapper() {
        commentService.updateById(rootComment);
        verify(commentMapper).updateById(rootComment);
    }

    @Test
    void selectById_ShouldReturnComment() {
        when(commentMapper.selectById(1)).thenReturn(rootComment);
        Comment result = commentService.selectById(1);
        assertEquals(rootComment, result);
    }

    @Test
    void selectAll_ShouldReturnList() {
        List<Comment> comments = Arrays.asList(rootComment, childComment);
        when(commentMapper.selectAll(any())).thenReturn(comments);
        List<Comment> result = commentService.selectAll(new Comment());
        assertEquals(2, result.size());
    }

    @Test
    void selectTotal_ShouldReturnCount() {
        when(commentMapper.selectByFid(anyInt())).thenReturn(10);
        int total = commentService.selectTotal(100);
        assertEquals(10, total);
    }
}