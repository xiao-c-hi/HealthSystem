package com.example.controller;

import com.example.common.Result;
import com.example.entity.Forum;
import com.example.service.ForumService;
import com.github.pagehelper.PageInfo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.junit.jupiter.api.Assertions.*;

class ForumControllerTest {

    private MockMvc mockMvc;

    @Mock
    private ForumService forumService;

    @InjectMocks
    private ForumController forumController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(forumController).build();
    }

    @Test
    void addForumSuccess() throws Exception {
        Forum forum = createSampleForum();

        mockMvc.perform(post("/forum/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(asJsonString(forum)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code", is("200")))
                .andExpect(jsonPath("$.msg", is("请求成功")));

        // 使用ArgumentCaptor验证传入的参数
        ArgumentCaptor<Forum> captor = ArgumentCaptor.forClass(Forum.class);
        verify(forumService, times(1)).add(captor.capture());

        Forum capturedForum = captor.getValue();
        assertEquals(forum.getTitle(), capturedForum.getTitle());
        assertEquals(forum.getDescription(), capturedForum.getDescription());
        assertEquals(forum.getImg(), capturedForum.getImg());
        assertEquals(forum.getContent(), capturedForum.getContent());
        assertEquals(forum.getUserId(), capturedForum.getUserId());
        assertEquals(forum.getTime(), capturedForum.getTime());
        assertEquals(forum.getReadCount(), capturedForum.getReadCount());
        assertEquals(forum.getUserName(), capturedForum.getUserName());
        assertEquals(forum.getUserAvatar(), capturedForum.getUserAvatar());
        assertEquals(forum.getStatus(), capturedForum.getStatus());
    }

    @Test
    void updateForumSuccess() throws Exception {
        Forum forum = createSampleForum();
        forum.setId(1);

        mockMvc.perform(put("/forum/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(asJsonString(forum)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code", is("200")))
                .andExpect(jsonPath("$.msg", is("请求成功")));

        // 使用ArgumentCaptor验证传入的参数
        ArgumentCaptor<Forum> captor = ArgumentCaptor.forClass(Forum.class);
        verify(forumService, times(1)).updateById(captor.capture());

        Forum capturedForum = captor.getValue();
        assertEquals(forum.getId(), capturedForum.getId());
        assertEquals(forum.getTitle(), capturedForum.getTitle());
        assertEquals(forum.getDescription(), capturedForum.getDescription());
        assertEquals(forum.getImg(), capturedForum.getImg());
        assertEquals(forum.getContent(), capturedForum.getContent());
        assertEquals(forum.getUserId(), capturedForum.getUserId());
        assertEquals(forum.getTime(), capturedForum.getTime());
        assertEquals(forum.getReadCount(), capturedForum.getReadCount());
        assertEquals(forum.getUserName(), capturedForum.getUserName());
        assertEquals(forum.getUserAvatar(), capturedForum.getUserAvatar());
        assertEquals(forum.getStatus(), capturedForum.getStatus());
    }

    @Test
    void deleteForumSuccess() throws Exception {
        mockMvc.perform(delete("/forum/delete/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code", is("200")))
                .andExpect(jsonPath("$.msg", is("请求成功")));

        verify(forumService, times(1)).deleteById(1);
    }

    @Test
    void deleteBatchSuccess() throws Exception {
        List<Integer> ids = Arrays.asList(1, 2, 3);

        mockMvc.perform(delete("/forum/delete/batch")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(asJsonString(ids)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code", is("200")))
                .andExpect(jsonPath("$.msg", is("请求成功")));

        verify(forumService, times(1)).deleteBatch(ids);
    }

    @Test
    void selectByIdSuccess() throws Exception {
        Forum forum = createSampleForum();
        forum.setId(1);

        when(forumService.selectById(1)).thenReturn(forum);

        mockMvc.perform(get("/forum/selectById/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code", is("200")))
                .andExpect(jsonPath("$.msg", is("请求成功")))
                .andExpect(jsonPath("$.data.id", is(1)));

        verify(forumService, times(1)).selectById(1);
    }

    @Test
    void selectAllSuccess() throws Exception {
        Forum forum1 = createSampleForum();
        forum1.setId(1);
        Forum forum2 = createSampleForum();
        forum2.setId(2);
        List<Forum> forums = Arrays.asList(forum1, forum2);

        when(forumService.selectAll(any(Forum.class))).thenReturn(forums);

        mockMvc.perform(get("/forum/selectAll"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code", is("200")))
                .andExpect(jsonPath("$.msg", is("请求成功")))
                .andExpect(jsonPath("$.data", hasSize(2)));

        verify(forumService, times(1)).selectAll(any(Forum.class));
    }

    @Test
    void selectPageSuccess() throws Exception {
        Forum forum = createSampleForum();
        List<Forum> forums = Arrays.asList(forum);
        PageInfo<Forum> pageInfo = new PageInfo<>(forums);

        when(forumService.selectPage(any(Forum.class), anyInt(), anyInt())).thenReturn(pageInfo);

        mockMvc.perform(get("/forum/selectPage")
                        .param("pageNum", "1")
                        .param("pageSize", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code", is("200")))
                .andExpect(jsonPath("$.msg", is("请求成功")))
                .andExpect(jsonPath("$.data.list", hasSize(1)));

        verify(forumService, times(1)).selectPage(any(Forum.class), eq(1), eq(10));
    }

    private Forum createSampleForum() {
        Forum forum = new Forum();
        forum.setTitle("Test Title");
        forum.setDescription("Test Description");
        forum.setImg("test.jpg");
        forum.setContent("Test Content");
        forum.setUserId(1);
        forum.setTime("2023-01-01");
        forum.setReadCount(100);
        forum.setUserName("Test User");
        forum.setUserAvatar("avatar.jpg");
        forum.setStatus("active");
        return forum;
    }

    private String asJsonString(final Object obj) {
        try {
            return new com.fasterxml.jackson.databind.ObjectMapper().writeValueAsString(obj);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}