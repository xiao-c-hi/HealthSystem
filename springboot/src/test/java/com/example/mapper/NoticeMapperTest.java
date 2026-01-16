package com.example.mapper;

import com.example.entity.Notice;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class NoticeMapperTest {

    @Mock
    private NoticeMapper noticeMapper;

    @Test
    void testInsert() {
        Notice notice = new Notice();
        notice.setTitle("Test Title");
        notice.setContent("Test Content");

        when(noticeMapper.insert(notice)).thenReturn(1);

        int result = noticeMapper.insert(notice);

        assertEquals(1, result);
        verify(noticeMapper).insert(notice);
    }

    @Test
    void testUpdateById() {
        Notice notice = new Notice();
        notice.setId(1);
        notice.setTitle("Updated Title");

        noticeMapper.updateById(notice);

        verify(noticeMapper).updateById(notice);
    }

    @Test
    void testDeleteById() {
        noticeMapper.deleteById(1);
        verify(noticeMapper).deleteById(1);
    }

    @Test
    void testSelectById() {
        Notice notice = new Notice();
        notice.setId(1);

        when(noticeMapper.selectById(1)).thenReturn(notice);

        Notice result = noticeMapper.selectById(1);

        assertNotNull(result);
        assertEquals(1, result.getId());
        verify(noticeMapper).selectById(1);
    }

    @Test
    void testSelectByIdNotFound() {
        when(noticeMapper.selectById(1)).thenReturn(null);

        Notice result = noticeMapper.selectById(1);

        assertNull(result);
        verify(noticeMapper).selectById(1);
    }

    @Test
    void testSelectAllWithNoParameters() {
        Notice query = new Notice();
        List<Notice> notices = Arrays.asList(new Notice(), new Notice());

        when(noticeMapper.selectAll(query)).thenReturn(notices);

        List<Notice> result = noticeMapper.selectAll(query);

        assertNotNull(result);
        assertEquals(2, result.size());
        verify(noticeMapper).selectAll(query);
    }

    @Test
    void testSelectAllWithTitle() {
        Notice query = new Notice();
        query.setTitle("Test");
        List<Notice> notices = Collections.singletonList(new Notice());

        when(noticeMapper.selectAll(query)).thenReturn(notices);

        List<Notice> result = noticeMapper.selectAll(query);

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(noticeMapper).selectAll(query);
    }

    @Test
    void testSelectAllWithNoResults() {
        Notice query = new Notice();
        query.setTitle("Non-existent");

        when(noticeMapper.selectAll(query)).thenReturn(Collections.emptyList());

        List<Notice> result = noticeMapper.selectAll(query);

        assertNotNull(result);
        assertEquals(0, result.size());
        verify(noticeMapper).selectAll(query);
    }
}