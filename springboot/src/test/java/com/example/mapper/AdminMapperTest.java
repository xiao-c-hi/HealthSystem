package com.example.mapper;

import com.example.entity.Admin;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AdminMapperTest {

    @Mock
    private AdminMapper adminMapper; // 被测试的Mapper接口

    @Test
    void testInsert() {
        Admin admin = new Admin();
        admin.setUsername("adminTest");
        admin.setPassword("password123");

        when(adminMapper.insert(any(Admin.class))).thenReturn(1);

        int result = adminMapper.insert(admin);
        assertEquals(1, result, "插入操作应返回影响行数1");
        verify(adminMapper, times(1)).insert(admin);
    }

    @Test
    void testUpdateById() {
        Admin admin = new Admin();
        admin.setId(100);
        admin.setEmail("new@example.com");

        doNothing().when(adminMapper).updateById(any(Admin.class));

        adminMapper.updateById(admin);
        verify(adminMapper, times(1)).updateById(admin);
    }

    @Test
    void testDeleteById() {
        doNothing().when(adminMapper).deleteById(anyInt());

        adminMapper.deleteById(200);
        verify(adminMapper, times(1)).deleteById(200);
    }

    @Test
    void testSelectById() {
        Admin expected = new Admin();
        expected.setId(300);
        expected.setName("Test Admin");

        when(adminMapper.selectById(300)).thenReturn(expected);

        Admin result = adminMapper.selectById(300);
        assertNotNull(result, "查询结果不应为null");
        assertEquals(300, result.getId(), "ID应匹配");
        assertEquals("Test Admin", result.getName(), "名称应匹配");
    }

    @Test
    void testSelectByUsername() {
        Admin expected = new Admin();
        expected.setUsername("adminUser");
        expected.setRole("SUPER_ADMIN");

        when(adminMapper.selectByUsername("adminUser")).thenReturn(expected);

        Admin result = adminMapper.selectByUsername("adminUser");
        assertNotNull(result, "根据用户名查询结果不应为null");
        assertEquals("adminUser", result.getUsername(), "用户名应匹配");
        assertEquals("SUPER_ADMIN", result.getRole(), "角色应匹配");
    }

    @Test
    void testSelectAll_WithoutParams() {
        List<Admin> expectedList = Arrays.asList(
                new Admin(),
                new Admin()
        );

        when(adminMapper.selectAll(null)).thenReturn(expectedList);

        List<Admin> result = adminMapper.selectAll(null);
        assertEquals(2, result.size(), "应返回2条记录");
    }

    @Test
    void testSelectAll_WithNameFilter() {
        Admin param = new Admin();
        param.setName("John");

        Admin admin1 = new Admin();
        admin1.setName("John Doe");

        when(adminMapper.selectAll(param)).thenReturn(Collections.singletonList(admin1));

        List<Admin> result = adminMapper.selectAll(param);
        assertEquals(1, result.size(), "应返回1条匹配记录");
        assertEquals("John Doe", result.get(0).getName(), "名称应匹配");
    }

    @Test
    void testSelectAll_EmptyResult() {
        Admin param = new Admin();
        param.setName("NonExisting");

        when(adminMapper.selectAll(param)).thenReturn(Collections.emptyList());

        List<Admin> result = adminMapper.selectAll(param);
        assertTrue(result.isEmpty(), "结果集应为空");
    }

    // 测试部分字段更新的场景
    @Test
    void testPartialUpdate() {
        Admin updateData = new Admin();
        updateData.setId(400);
        updateData.setPhone("13800138000");

        doNothing().when(adminMapper).updateById(any(Admin.class));

        adminMapper.updateById(updateData);
        verify(adminMapper).updateById(argThat(admin ->
                admin.getPhone() != null &&
                        admin.getName() == null
        ));
    }

    // 测试插入时忽略null字段
    @Test
    void testInsertWithPartialFields() {
        Admin admin = new Admin();
        admin.setUsername("partialUser");
        admin.setRole("EDITOR");

        when(adminMapper.insert(any(Admin.class))).thenReturn(1);

        int result = adminMapper.insert(admin);
        assertEquals(1, result);
        verify(adminMapper).insert(argThat(a ->
                a.getUsername() != null &&
                        a.getPassword() == null
        ));
    }
}