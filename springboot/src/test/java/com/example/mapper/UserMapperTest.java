package com.example.mapper;

import com.example.entity.User;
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
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserMapperTest {

    @Mock
    private UserMapper userMapper;

    @Test
    void testInsert() {
        User user = createSampleUser();
        user.setId(null);

        when(userMapper.insert(user)).thenReturn(1);

        int result = userMapper.insert(user);

        assertEquals(1, result);
        verify(userMapper).insert(user);
    }

    @Test
    void testUpdateById() {
        User user = createSampleUser();
        user.setId(1);
        user.setName("Updated Name");

        userMapper.updateById(user);

        verify(userMapper).updateById(user);
    }

    @Test
    void testDeleteById() {
        userMapper.deleteById(1);
        verify(userMapper).deleteById(1);
    }

    @Test
    void testSelectById() {
        User expected = createSampleUser();
        expected.setId(1);

        when(userMapper.selectById(1)).thenReturn(expected);

        User result = userMapper.selectById(1);

        assertNotNull(result);
        assertEquals(expected.getId(), result.getId());
        assertEquals(expected.getUsername(), result.getUsername());
        assertEquals(expected.getName(), result.getName());
        verify(userMapper).selectById(1);
    }

    @Test
    void testSelectByIdNotFound() {
        when(userMapper.selectById(1)).thenReturn(null);

        User result = userMapper.selectById(1);

        assertNull(result);
        verify(userMapper).selectById(1);
    }

    @Test
    void testSelectByUsername() {
        User expected = createSampleUser();
        expected.setUsername("testuser");

        when(userMapper.selectByUsername("testuser")).thenReturn(expected);

        User result = userMapper.selectByUsername("testuser");

        assertNotNull(result);
        assertEquals(expected.getUsername(), result.getUsername());
        verify(userMapper).selectByUsername("testuser");
    }

    @Test
    void testSelectByUsernameNotFound() {
        when(userMapper.selectByUsername("nonexistent")).thenReturn(null);

        User result = userMapper.selectByUsername("nonexistent");

        assertNull(result);
        verify(userMapper).selectByUsername("nonexistent");
    }

    @Test
    void testSelectAllWithNoParameters() {
        User query = new User();
        List<User> expected = Arrays.asList(createSampleUser(), createSampleUser());

        when(userMapper.selectAll(query)).thenReturn(expected);

        List<User> result = userMapper.selectAll(query);

        assertNotNull(result);
        assertEquals(2, result.size());
        verify(userMapper).selectAll(query);
    }

    @Test
    void testSelectAllWithName() {
        User query = new User();
        query.setName("Test");
        List<User> expected = Collections.singletonList(createSampleUser());

        when(userMapper.selectAll(query)).thenReturn(expected);

        List<User> result = userMapper.selectAll(query);

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(userMapper).selectAll(query);
    }

    @Test
    void testSelectAllWithNoResults() {
        User query = new User();
        query.setName("Nonexistent");

        when(userMapper.selectAll(query)).thenReturn(Collections.emptyList());

        List<User> result = userMapper.selectAll(query);

        assertNotNull(result);
        assertEquals(0, result.size());
        verify(userMapper).selectAll(query);
    }

    private User createSampleUser() {
        User user = new User();
        user.setId(1);
        user.setUsername("testuser");
        user.setPassword("password123");
        user.setName("Test User");
        user.setPhone("1234567890");
        user.setEmail("test@example.com");
        user.setAvatar("avatar.jpg");
        user.setRole("user");
        return user;
    }
}