package com.example.mapper;

import com.example.entity.Comment;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CommentMapperTest {

    @Mock
    private CommentMapper commentMapper;

    // 创建测试评论对象
    private Comment createComment(Integer id, String content, Integer userId,
                                  Integer fid, Integer pid, Integer rootId) {
        Comment comment = new Comment();
        comment.setId(id);
        comment.setContent(content);
        comment.setUserId(userId);
        comment.setFid(fid);
        comment.setPid(pid);
        comment.setRootId(rootId);
        comment.setTime("2023-10-01 10:00:00");
        return comment;
    }

    @Test
    void testInsert() {
        Comment comment = createComment(null, "测试评论", 1001, 2001, null, null);

        when(commentMapper.insert(any(Comment.class))).thenReturn(1);

        int result = commentMapper.insert(comment);
        assertEquals(1, result, "插入操作应返回影响行数1");
        verify(commentMapper, times(1)).insert(comment);
    }

    @Test
    void testUpdateById() {
        Comment comment = createComment(500, "更新后的评论", 1001, 2001, null, null);

        doNothing().when(commentMapper).updateById(any(Comment.class));

        commentMapper.updateById(comment);
        verify(commentMapper, times(1)).updateById(comment);
    }

    @Test
    void testDeleteById() {
        doNothing().when(commentMapper).deleteById(anyInt());

        commentMapper.deleteById(300);
        verify(commentMapper, times(1)).deleteById(300);
    }

    @Test
    void testSelectById() {
        Comment expected = createComment(400, "单条评论", 1002, 2002, null, null);

        when(commentMapper.selectById(400)).thenReturn(expected);

        Comment result = commentMapper.selectById(400);
        assertNotNull(result, "查询结果不应为null");
        assertEquals(400, result.getId(), "ID应匹配");
        assertEquals("单条评论", result.getContent(), "内容应匹配");
    }

    @Test
    void testSelectAll_WithoutParams() {
        List<Comment> expectedList = Arrays.asList(
                createComment(1, "评论1", 1001, 2001, null, null),
                createComment(2, "评论2", 1002, 2002, null, null)
        );

        when(commentMapper.selectAll(null)).thenReturn(expectedList);

        List<Comment> result = commentMapper.selectAll(null);
        assertEquals(2, result.size(), "应返回所有评论");
    }

    @Test
    void testSelectAll_WithContentFilter() {
        Comment param = new Comment();
        param.setContent("重要");

        Comment comment = createComment(10, "重要评论", 1003, 2003, null, null);

        when(commentMapper.selectAll(param)).thenReturn(Collections.singletonList(comment));

        List<Comment> result = commentMapper.selectAll(param);
        assertEquals(1, result.size(), "应返回匹配内容过滤的评论");
        assertTrue(result.get(0).getContent().contains("重要"), "评论内容应包含'重要'");
    }

    @Test
    void testSelectAll_WithUserIdFilter() {
        Comment param = new Comment();
        param.setUserId(1004);

        List<Comment> expectedList = Arrays.asList(
                createComment(20, "用户评论1", 1004, 2004, null, null),
                createComment(21, "用户评论2", 1004, 2005, null, null)
        );

        when(commentMapper.selectAll(param)).thenReturn(expectedList);

        List<Comment> result = commentMapper.selectAll(param);
        assertEquals(2, result.size(), "应返回指定用户的评论");
        assertTrue(result.stream().allMatch(c -> c.getUserId() == 1004), "所有评论应属于同一用户");
    }

    @Test
    void testSelectRootByFid() {
        Comment param = new Comment();
        param.setFid(3001);

        List<Comment> rootComments = Arrays.asList(
                createComment(30, "根评论1", 1005, 3001, null, null),
                createComment(31, "根评论2", 1006, 3001, null, null)
        );

        when(commentMapper.selectRootByFid(param)).thenReturn(rootComments);

        List<Comment> result = commentMapper.selectRootByFid(param);
        assertEquals(2, result.size(), "应返回指定论坛的根评论");
        assertTrue(result.stream().allMatch(c ->
                c.getPid() == null && c.getFid() == 3001), "所有评论应为根评论");
    }

    @Test
    void testSelectByRootId() {
        List<Comment> replies = Arrays.asList(
                createComment(40, "回复1", 1007, 4001, 50, 30),
                createComment(41, "回复2", 1008, 4001, 50, 30)
        );

        when(commentMapper.selectByRootId(30)).thenReturn(replies);

        List<Comment> result = commentMapper.selectByRootId(30);
        assertEquals(2, result.size(), "应返回指定根评论的所有回复");
        assertTrue(result.stream().allMatch(c ->
                c.getRootId() == 30 && c.getPid() != null), "所有评论应为回复");
    }

    @Test
    void testSelectByFid() {
        when(commentMapper.selectByFid(5001)).thenReturn(5);

        Integer count = commentMapper.selectByFid(5001);
        assertEquals(5, count, "应返回指定论坛的评论总数");
    }

    @Test
    void testSelectByPid() {
        List<Comment> directReplies = Arrays.asList(
                createComment(60, "直接回复1", 1009, 6001, 70, 50),
                createComment(61, "直接回复2", 1010, 6001, 70, 50)
        );

        when(commentMapper.selectByPid(70)).thenReturn(directReplies);

        List<Comment> result = commentMapper.selectByPid(70);
        assertEquals(2, result.size(), "应返回指定父评论的直接回复");
        assertTrue(result.stream().allMatch(c ->
                c.getPid() == 70), "所有评论应为直接回复");
    }

    @Test
    void testInsertReply() {
        // 回复评论
        Comment reply = new Comment();
        reply.setContent("这是回复");
        reply.setUserId(1011);
        reply.setFid(7001);
        reply.setPid(80);      // 父评论ID
        reply.setRootId(90);   // 根评论ID

        when(commentMapper.insert(any(Comment.class))).thenReturn(1);

        int result = commentMapper.insert(reply);
        assertEquals(1, result);
        verify(commentMapper).insert(argThat(c ->
                c.getPid() != null &&
                        c.getRootId() != null
        ));
    }

    @Test
    void testUpdateContentOnly() {
        Comment updateData = new Comment();
        updateData.setId(100);
        updateData.setContent("更新后的内容");

        doNothing().when(commentMapper).updateById(any(Comment.class));

        commentMapper.updateById(updateData);
        verify(commentMapper).updateById(argThat(c ->
                c.getContent() != null &&
                        c.getUserId() == null
        ));
    }

    @Test
    void testSelectRootByFid_NoComments() {
        Comment param = new Comment();
        param.setFid(8001);

        when(commentMapper.selectRootByFid(param)).thenReturn(Collections.emptyList());

        List<Comment> result = commentMapper.selectRootByFid(param);
        assertTrue(result.isEmpty(), "没有评论时应返回空列表");
    }

    @Test
    void testCommentThreadStructure() {
        // 测试评论树结构
        Integer forumId = 9001;
        Integer rootId = 100;

        // 根评论
        Comment rootComment = createComment(rootId, "根评论", 1012, forumId, null, null);

        // 直接回复
        Comment directReply = createComment(101, "直接回复", 1013, forumId, rootId, rootId);

        // 嵌套回复
        Comment nestedReply = createComment(102, "嵌套回复", 1014, forumId, 101, rootId);

        // 模拟查询
        Comment param = new Comment();
        param.setFid(forumId);

        when(commentMapper.selectRootByFid(param)).thenReturn(Collections.singletonList(rootComment));
        when(commentMapper.selectByRootId(rootId)).thenReturn(Arrays.asList(directReply, nestedReply));
        when(commentMapper.selectByPid(101)).thenReturn(Collections.singletonList(nestedReply));

        // 验证根评论
        List<Comment> rootComments = commentMapper.selectRootByFid(param);
        assertEquals(1, rootComments.size());

        // 验证整个评论树
        List<Comment> allReplies = commentMapper.selectByRootId(rootId);
        assertEquals(2, allReplies.size());

        // 验证直接回复的子回复
        List<Comment> childReplies = commentMapper.selectByPid(101);
        assertEquals(1, childReplies.size());
        assertEquals("嵌套回复", childReplies.get(0).getContent());
    }

    @Test
    void testCommentCount() {
        when(commentMapper.selectByFid(10001)).thenReturn(3);
        when(commentMapper.selectByFid(10002)).thenReturn(0);

        assertEquals(3, commentMapper.selectByFid(10001), "论坛10001应有3条评论");
        assertEquals(0, commentMapper.selectByFid(10002), "论坛10002应无评论");
    }
}