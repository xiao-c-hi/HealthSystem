package com.example.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AccountTest {
    private Account account;

    @BeforeEach
    void setUp() {
        account = new Account();
    }

    @Test
    void testGetterAndSetterMethods() {
        // 测试所有字段的 getter/setter
        account.setId(1001);
        assertEquals(1001, account.getId());

        account.setUsername("john_doe");
        assertEquals("john_doe", account.getUsername());

        account.setPassword("oldPassword123");
        assertEquals("oldPassword123", account.getPassword());

        account.setRole("ADMIN");
        assertEquals("ADMIN", account.getRole());

        account.setNewPassword("newSecurePassword456");
        assertEquals("newSecurePassword456", account.getNewPassword());

        account.setToken("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...");
        assertEquals("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...", account.getToken());
    }

    @Test
    void testNullAndEmptyValues() {
        // 测试空值处理
        account.setUsername(null);
        assertNull(account.getUsername());

        account.setPassword("");
        assertEquals("", account.getPassword());

        account.setRole("   ");
        assertEquals("   ", account.getRole());

        account.setNewPassword(null);
        assertNull(account.getNewPassword());

        account.setToken("");
        assertEquals("", account.getToken());
    }

    @Test
    void testFieldBoundaries() {
        // 测试长字符串边界
        String longString = "a".repeat(1000);

        account.setUsername(longString);
        assertEquals(longString, account.getUsername());

        account.setPassword(longString);
        assertEquals(longString, account.getPassword());

        account.setNewPassword(longString);
        assertEquals(longString, account.getNewPassword());

        account.setToken(longString);
        assertEquals(longString, account.getToken());
    }

    @Test
    void testRoleValues() {
        // 测试各种角色值
        account.setRole("USER");
        assertEquals("USER", account.getRole());

        account.setRole("MODERATOR");
        assertEquals("MODERATOR", account.getRole());

        account.setRole("SUPER_ADMIN");
        assertEquals("SUPER_ADMIN", account.getRole());

        account.setRole("guest");
        assertEquals("guest", account.getRole());
    }

    @Test
    void testPasswordChangeScenario() {
        // 测试密码更改场景
        account.setPassword("currentPassword");
        account.setNewPassword("updatedPassword");

        assertEquals("currentPassword", account.getPassword());
        assertEquals("updatedPassword", account.getNewPassword());
    }

    @Test
    void testTokenFormat() {
        // 测试不同格式的token
        account.setToken("simple_token_123");
        assertEquals("simple_token_123", account.getToken());

        account.setToken("Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiaWF0IjoxNTE2MjM5MDIyfQ.SflKxwRJSMeKKF2QT4fwpMeJf36POk6yJV_adQssw5c");
        assertTrue(account.getToken().startsWith("Bearer"));
    }

    @Test
    void testSpecialCharacters() {
        // 测试特殊字符
        String specialString = "!@#$%^&*()_+-=[]{}|;:,.<>?~`";

        account.setUsername(specialString);
        assertEquals(specialString, account.getUsername());

        account.setPassword(specialString);
        assertEquals(specialString, account.getPassword());

        account.setNewPassword(specialString);
        assertEquals(specialString, account.getNewPassword());
    }

    @Test
    void testConcurrentAccess() throws InterruptedException {
        // 测试线程安全性（基本验证）
        Thread thread1 = new Thread(() -> {
            account.setUsername("thread1_user");
            account.setToken("token1");
        });

        Thread thread2 = new Thread(() -> {
            account.setUsername("thread2_user");
            account.setToken("token2");
        });

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        // 验证最后设置的值
        assertTrue(account.getUsername().matches("thread[12]_user"));
        assertTrue(account.getToken().matches("token[12]"));
    }
}