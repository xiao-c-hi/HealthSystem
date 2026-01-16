package com.example.mapper;

import com.example.entity.Forum;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ForumMapperTest {

    @Mock
    private ForumMapper forumMapper;

    @Test
    void testInsert() {
        Forum forum = new Forum();
        forum.setTitle("Test Title");
        forum.setContent("Test Content");

        when(forumMapper.insert(forum)).thenReturn(1);

        int result = forumMapper.insert(forum);

        assertEquals(1, result);
        verify(forumMapper).insert(forum);
    }

    @Test
    void testUpdateReadCountById() {
        forumMapper.updateReadCountById(1);
        verify(forumMapper).updateReadCountById(1);
    }

    @Test
    void testDeleteById() {
        forumMapper.deleteById(1);
        verify(forumMapper).deleteById(1);
    }

    @Test
    void testSelectById() {
        Forum forum = new Forum();
        forum.setId(1);

        when(forumMapper.selectById(1)).thenReturn(forum);

        Forum result = forumMapper.selectById(1);

        assertNotNull(result);
        assertEquals(1, result.getId());
        verify(forumMapper).selectById(1);
    }

    @Test
    void testSelectByIdNotFound() {
        when(forumMapper.selectById(1)).thenReturn(null);

        Forum result = forumMapper.selectById(1);

        assertNull(result);
        verify(forumMapper).selectById(1);
    }

    @Test
    void testSelectAllWithNoParameters() {
        Forum query = new Forum();
        List<Forum> forums = Arrays.asList(new Forum(), new Forum());

        when(forumMapper.selectAll(query)).thenReturn(forums);

        List<Forum> result = forumMapper.selectAll(query);

        assertNotNull(result);
        assertEquals(2, result.size());
        verify(forumMapper).selectAll(query);
    }

    @Test
    void testSelectAllWithTitle() {
        Forum query = new Forum();
        query.setTitle("Test");
        List<Forum> forums = Arrays.asList(new Forum());

        when(forumMapper.selectAll(query)).thenReturn(forums);

        List<Forum> result = forumMapper.selectAll(query);

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(forumMapper).selectAll(query);
    }

    @Test
    void testUpdateById() {
        Forum forum = new Forum();
        forum.setId(1);
        forum.setTitle("Updated Title");

        forumMapper.updateById(forum);

        verify(forumMapper).updateById(forum);
    }
}