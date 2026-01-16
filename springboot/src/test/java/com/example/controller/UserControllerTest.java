package com.example.controller;

import com.example.common.Result;
import com.example.entity.User;
import com.example.service.UserService;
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

class UserControllerTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    private User createTestUser() {
        User user = new User();
        user.setId(1);
        user.setUsername("testuser");
        user.setPassword("testpassword");
        user.setName("测试用户");
        user.setAvatar("https://example.com/avatar.png");
        user.setRole("普通用户");
        user.setPhone("13800138000");
        user.setEmail("test@example.com");
        return user;
    }

    @Test
    void testAdd() {
        User user = createTestUser();

        Result result = userController.add(user);

        verify(userService, times(1)).add(user);
        assertSuccessResult(result);
    }

    @Test
    void testUpdate() {
        User user = createTestUser();

        Result result = userController.update(user);

        verify(userService, times(1)).updateById(user);
        assertSuccessResult(result);
    }

    @Test
    void testDelete() {
        Result result = userController.delete(1);

        verify(userService, times(1)).deleteById(1);
        assertSuccessResult(result);
    }

    @Test
    void testDelete2() {
        List<Integer> ids = Arrays.asList(1, 2, 3);
        Result result = userController.delete(ids);

        verify(userService, times(1)).deleteBatch(ids);
        assertSuccessResult(result);
    }

    @Test
    void testSelectById() {
        User expected = createTestUser();
        when(userService.selectById(1)).thenReturn(expected);

        Result result = userController.selectById(1);

        verify(userService, times(1)).selectById(1);
        assertSuccessResultWithData(result, expected);
    }

    @Test
    void testSelectAll() {
        List<User> expected = Arrays.asList(createTestUser());
        when(userService.selectAll(any())).thenReturn(expected);

        Result result = userController.selectAll(new User());

        verify(userService, times(1)).selectAll(any());
        assertSuccessResultWithData(result, expected);
    }

    @Test
    void testSelectPage() {
        List<User> users = Arrays.asList(createTestUser());
        PageInfo<User> expected = new PageInfo<>(users);
        when(userService.selectPage(any(), anyInt(), anyInt())).thenReturn(expected);

        Result result = userController.selectPage(new User(), 1, 10);

        verify(userService, times(1)).selectPage(any(), anyInt(), anyInt());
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