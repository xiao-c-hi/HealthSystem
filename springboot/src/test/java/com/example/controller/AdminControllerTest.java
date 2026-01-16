package com.example.controller;

import com.example.common.Result;
import com.example.entity.Admin;
import com.example.service.AdminService;
import com.github.pagehelper.PageInfo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class AdminControllerTest {

    @Mock
    private AdminService adminService;

    @InjectMocks
    private AdminController adminController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAdd() {
        Admin admin = createValidAdmin();

        Result result = adminController.add(admin);

        verify(adminService, times(1)).add(admin);
        assertEquals("200", result.getCode());
    }

    @Test
    void testUpdate() {
        Admin admin = createValidAdmin();
        admin.setId(1);

        Result result = adminController.update(admin);

        verify(adminService, times(1)).updateById(admin);
        assertEquals("200", result.getCode());
    }

    @Test
    void testDelete() {
        Result result = adminController.delete(1);

        verify(adminService, times(1)).deleteById(1);
        assertEquals("200", result.getCode());
    }

    @Test
    void testDeleteBatch() {
        List<Integer> ids = Arrays.asList(1, 2, 3);

        Result result = adminController.delete(ids);

        verify(adminService, times(1)).deleteBatch(ids);
        assertEquals("200", result.getCode());
    }

    @Test
    void testSelectById() {
        Admin mockAdmin = createValidAdmin();
        mockAdmin.setId(1);
        when(adminService.selectById(1)).thenReturn(mockAdmin);

        Result result = adminController.selectById(1);

        assertEquals("200", result.getCode());
        assertEquals(mockAdmin, result.getData());
    }

    @Test
    void testSelectAll() {
        List<Admin> mockList = Collections.singletonList(createValidAdmin());
        when(adminService.selectAll(any())).thenReturn(mockList);

        Result result = adminController.selectAll(new Admin());

        assertEquals("200", result.getCode());
        assertEquals(mockList, result.getData());
    }

    @Test
    void testSelectPage() {
        PageInfo<Admin> mockPage = new PageInfo<>(Collections.singletonList(createValidAdmin()));
        when(adminService.selectPage(any(), anyInt(), anyInt())).thenReturn(mockPage);

        Result result = adminController.selectPage(new Admin(), 1, 10);

        assertEquals("200", result.getCode());
        assertEquals(mockPage, result.getData());
    }

    @Test
    void testSelectById_NotFound() {
        when(adminService.selectById(1)).thenReturn(null);

        Result result = adminController.selectById(1);

        assertEquals("200", result.getCode());
        assertNull(result.getData());
    }

    @Test
    void testDelete_NotFound() {
        doNothing().when(adminService).deleteById(999);

        Result result = adminController.delete(999);

        assertEquals("200", result.getCode());
    }

    /**
     * 创建包含所有字段的有效管理员测试数据
     */
    private Admin createValidAdmin() {
        Admin admin = new Admin();
        admin.setId(1);                  // 主键ID
        admin.setUsername("testUser");    // 账号
        admin.setPassword("testPass123"); // 密码
        admin.setName("测试管理员");       // 姓名
        admin.setAvatar("http://avatar.com/test.jpg"); // 头像
        admin.setRole("ROLE_ADMIN");      // 角色
        admin.setPhone("13800138000");    // 电话
        admin.setEmail("test@example.com"); // 邮箱
        return admin;
    }
}