package com.example.service;

import com.example.common.enums.ResultCodeEnum;
import com.example.entity.Account;
import com.example.entity.Admin;
import com.example.exception.CustomException;
import com.example.mapper.AdminMapper;
import com.example.utils.TokenUtils;
import com.github.pagehelper.PageInfo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

class AdminServiceTest {

    @Mock
    private AdminMapper adminMapper;

    @Mock
    private TokenUtils tokenUtils;

    @InjectMocks
    private AdminService adminService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // 创建测试用的Admin对象
    private Admin createTestAdmin() {
        Admin admin = new Admin();
        admin.setId(1);
        admin.setUsername("admin");
        admin.setPassword("admin123");
        admin.setName("主账户");
        admin.setRole("ADMIN");
        return admin;
    }

    @Test
    void testUpdateById_Success() {
        // 准备测试数据
        Admin admin = createTestAdmin();

        // 模拟更新操作
        doNothing().when(adminMapper).updateById(admin);

        // 执行测试
        adminService.updateById(admin);

        // 验证方法调用
        verify(adminMapper, times(1)).updateById(admin);
    }

    @Test
    void testDeleteById_Success() {
        // 准备测试数据
        Integer id = 1;

        // 模拟删除操作
        doNothing().when(adminMapper).deleteById(id);

        // 执行测试
        adminService.deleteById(id);

        // 验证方法调用
        verify(adminMapper, times(1)).deleteById(id);
    }

    @Test
    void testDeleteBatch_Success() {
        // 准备测试数据
        List<Integer> ids = Arrays.asList(1, 2, 3);

        // 模拟删除操作
        doNothing().when(adminMapper).deleteById(anyInt());

        // 执行测试
        adminService.deleteBatch(ids);

        // 验证方法调用
        verify(adminMapper, times(3)).deleteById(anyInt());
    }

    @Test
    void testSelectById_Success() {
        // 准备测试数据
        Integer id = 1;
        Admin expectedAdmin = createTestAdmin();

        // 模拟查询操作
        when(adminMapper.selectById(id)).thenReturn(expectedAdmin);

        // 执行测试
        Admin result = adminService.selectById(id);

        // 验证结果
        Assertions.assertEquals(expectedAdmin, result);
        verify(adminMapper, times(1)).selectById(id);
    }

    @Test
    void testSelectById_NotFound() {
        // 准备测试数据
        Integer id = 999;

        // 模拟查询操作（返回null）
        when(adminMapper.selectById(id)).thenReturn(null);

        // 执行测试
        Admin result = adminService.selectById(id);

        // 验证结果
        Assertions.assertNull(result);
        verify(adminMapper, times(1)).selectById(id);
    }

    @Test
    void testSelectAll_Success() {
        // 准备测试数据
        Admin condition = new Admin();
        condition.setUsername("admin");
        List<Admin> expectedList = Arrays.asList(createTestAdmin(), createTestAdmin());

        // 模拟查询操作
        when(adminMapper.selectAll(condition)).thenReturn(expectedList);

        // 执行测试
        List<Admin> result = adminService.selectAll(condition);

        // 验证结果
        Assertions.assertEquals(expectedList.size(), result.size());
        verify(adminMapper, times(1)).selectAll(condition);
    }

    @Test
    void testSelectPage_Success() {
        // 准备测试数据
        Admin condition = new Admin();
        int pageNum = 1;
        int pageSize = 10;
        List<Admin> adminList = Arrays.asList(createTestAdmin(), createTestAdmin());
        PageInfo<Admin> expectedPageInfo = new PageInfo<>(adminList);

        // 模拟分页查询
        when(adminMapper.selectAll(condition)).thenReturn(adminList);

        // 执行测试
        PageInfo<Admin> result = adminService.selectPage(condition, pageNum, pageSize);

        // 验证结果
        Assertions.assertEquals(expectedPageInfo.getList().size(), result.getList().size());
        verify(adminMapper, times(1)).selectAll(condition);
    }

    @Test
    void testUpdatePassword_Success() {
        // 准备测试数据
        Account account = new Account();
        account.setUsername("admin");
        account.setPassword("admin123");
        account.setNewPassword("newpassword");

        Admin dbAdmin = createTestAdmin();

        // 模拟数据库查询
        when(adminMapper.selectByUsername(account.getUsername())).thenReturn(dbAdmin);

        // 模拟更新操作
        doNothing().when(adminMapper).updateById(any(Admin.class));

        // 执行测试
        adminService.updatePassword(account);

        // 验证密码已更新
        Assertions.assertEquals("newpassword", dbAdmin.getPassword());

        // 验证方法调用
        verify(adminMapper, times(1)).selectByUsername(account.getUsername());
        verify(adminMapper, times(1)).updateById(any(Admin.class));
    }

}