package com.example.service;

import com.example.common.enums.ResultCodeEnum;
import com.example.entity.Account;
import com.example.entity.User;
import com.example.exception.CustomException;
import com.example.mapper.UserMapper;
import com.example.utils.TokenUtils;
import com.github.pagehelper.PageInfo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

class UserServiceTest {

    @Mock
    private UserMapper userMapper;

    @Mock
    private TokenUtils tokenUtils;

    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    private User createTestUser() {
        User user = new User();
        user.setId(1);
        user.setUsername("testUser");
        user.setPassword("testPassword123");
        user.setName("测试用户");
        user.setAvatar("http://example.com/avatar.jpg");
        user.setRole("USER");
        user.setPhone("13800138000");
        user.setEmail("test@example.com");
        return user;
    }

    private Account createTestAccount() {
        Account account = new Account();
        account.setUsername("testUser");
        account.setPassword("testPassword123");
        account.setNewPassword("newPassword123");
        return account;
    }

    // 【修正点】void 方法用 doNothing + when
    @Test
    void testUpdateById_Success() {
        User user = createTestUser();
        user.setName("更新后的用户名");

        // void 方法模拟：doNothing + when
        doNothing().when(userMapper).updateById(user);

        userService.updateById(user);
        verify(userMapper, times(1)).updateById(user);
    }

    // 【修正点】void 方法用 doNothing + when
    @Test
    void testDeleteById_Success() {
        Integer id = 1;

        // void 方法模拟：doNothing + when
        doNothing().when(userMapper).deleteById(id);

        userService.deleteById(id);
        verify(userMapper, times(1)).deleteById(id);
    }

    @Test
    void testDeleteBatch_Success() {
        List<Integer> ids = Arrays.asList(1, 2, 3);
        doNothing().when(userMapper).deleteById(anyInt());
        userService.deleteBatch(ids);
        verify(userMapper, times(3)).deleteById(anyInt());
    }

    @Test
    void testSelectById_Success() {
        Integer id = 1;
        User expectedUser = createTestUser();
        when(userMapper.selectById(id)).thenReturn(expectedUser);
        User result = userService.selectById(id);
        Assertions.assertEquals(expectedUser, result);
        verify(userMapper, times(1)).selectById(id);
    }

    @Test
    void testSelectById_NotFound() {
        Integer id = 999;
        when(userMapper.selectById(id)).thenReturn(null);
        User result = userService.selectById(id);
        Assertions.assertNull(result);
        verify(userMapper, times(1)).selectById(id);
    }

    @Test
    void testSelectAll_Success() {
        User condition = new User();
        condition.setUsername("test");
        List<User> expectedList = Arrays.asList(createTestUser());
        when(userMapper.selectAll(condition)).thenReturn(expectedList);
        List<User> result = userService.selectAll(condition);
        Assertions.assertEquals(expectedList.size(), result.size());
        verify(userMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectPage_ParameterValidation() {
        User condition = new User();
        int pageNum = 2;
        int pageSize = 5;
        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        when(userMapper.selectAll(captor.capture())).thenReturn(new ArrayList<>());
        userService.selectPage(condition, pageNum, pageSize);
        User capturedCondition = captor.getValue();
        verify(userMapper, times(1)).selectAll(any(User.class));
    }

    @Test
    void testUpdatePassword_Success() {
        Account account = createTestAccount();
        User dbUser = createTestUser();
        when(userMapper.selectByUsername(account.getUsername())).thenReturn(dbUser);

        // void 方法模拟：doNothing + when
        doNothing().when(userMapper).updateById(dbUser);

        userService.updatePassword(account);
        Assertions.assertEquals(account.getNewPassword(), dbUser.getPassword());
        verify(userMapper, times(1)).selectByUsername(account.getUsername());
        verify(userMapper, times(1)).updateById(dbUser);
    }
}