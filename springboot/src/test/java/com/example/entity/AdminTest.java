package com.example.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AdminTest {
    private Admin admin;

    @BeforeEach
    void setUp() {
        admin = new Admin();
    }

    @Test
    void testGetterAndSetterMethods() {
        // 测试父类字段
        admin.setId(1001);
        assertEquals(1001, admin.getId());

        admin.setUsername("admin_user");
        assertEquals("admin_user", admin.getUsername());

        admin.setPassword("securePassword123");
        assertEquals("securePassword123", admin.getPassword());

        admin.setRole("SUPER_ADMIN");
        assertEquals("SUPER_ADMIN", admin.getRole());

        // 测试子类特有字段
        admin.setName("John Doe");
        assertEquals("John Doe", admin.getName());

        admin.setAvatar("avatar.jpg");
        assertEquals("avatar.jpg", admin.getAvatar());

        admin.setPhone("13800138000");
        assertEquals("13800138000", admin.getPhone());

        admin.setEmail("admin@example.com");
        assertEquals("admin@example.com", admin.getEmail());
    }

    @Test
    void testInheritanceRelationship() {
        // 验证继承关系
        assertTrue(admin instanceof Account);

        // 验证字段覆盖
        admin.setUsername("admin_override");
        assertEquals("admin_override", admin.getUsername());
    }

    @Test
    void testNullAndEmptyValues() {
        // 测试空值处理
        admin.setUsername(null);
        assertNull(admin.getUsername());

        admin.setPassword("");
        assertEquals("", admin.getPassword());

        admin.setName("   ");
        assertEquals("   ", admin.getName());

        admin.setAvatar(null);
        assertNull(admin.getAvatar());

        admin.setRole("");
        assertEquals("", admin.getRole());

        admin.setPhone(null);
        assertNull(admin.getPhone());

        admin.setEmail("");
        assertEquals("", admin.getEmail());
    }

    @Test
    void testFieldBoundaries() {
        // 测试长字符串边界
        String longString = "a".repeat(1000);

        admin.setUsername(longString);
        assertEquals(longString, admin.getUsername());

        admin.setPassword(longString);
        assertEquals(longString, admin.getPassword());

        admin.setName(longString);
        assertEquals(longString, admin.getName());

        admin.setAvatar(longString);
        assertEquals(longString, admin.getAvatar());
    }

    @Test
    void testContactInformation() {
        // 测试电话号码格式
        admin.setPhone("+86-10-12345678");
        assertEquals("+86-10-12345678", admin.getPhone());

        admin.setPhone("123-4567");
        assertEquals("123-4567", admin.getPhone());

        // 测试电子邮件格式
        admin.setEmail("john.doe+test@example.co.uk");
        assertEquals("john.doe+test@example.co.uk", admin.getEmail());

        admin.setEmail("user@localhost");
        assertEquals("user@localhost", admin.getEmail());
    }

    @Test
    void testRoleManagement() {
        // 测试各种角色值
        admin.setRole("SYSTEM_ADMIN");
        assertEquals("SYSTEM_ADMIN", admin.getRole());

        admin.setRole("CONTENT_MODERATOR");
        assertEquals("CONTENT_MODERATOR", admin.getRole());

        admin.setRole("REPORT_VIEWER");
        assertEquals("REPORT_VIEWER", admin.getRole());
    }

    @Test
    void testAvatarUrlHandling() {
        // 测试不同格式的头像URL
        admin.setAvatar("https://example.com/avatar.png");
        assertEquals("https://example.com/avatar.png", admin.getAvatar());

        admin.setAvatar("/resources/images/admin.png");
        assertEquals("/resources/images/admin.png", admin.getAvatar());

        admin.setAvatar("data:image/png;base64,iVBORw0KGgoAAA...");
        assertTrue(admin.getAvatar().startsWith("data:image"));
    }

    @Test
    void testAdminSpecificFeatures() {
        // 模拟管理员特有操作
        admin.setName("Administrator");
        admin.setEmail("admin@system.local");

        assertEquals("Administrator", admin.getName());
        assertEquals("admin@system.local", admin.getEmail());
        assertEquals("SUPER_ADMIN", admin.getRole()); // 默认角色
    }

    @Test
    void testEqualsAndHashCode() {
        // 准备两个相同ID的管理员
        Admin admin1 = new Admin();
        admin1.setId(100);
        admin1.setUsername("admin1");

        Admin admin2 = new Admin();
        admin2.setId(100);
        admin2.setUsername("admin2");

        Admin admin3 = new Admin();
        admin3.setId(101);
        admin3.setUsername("admin1");

        // 验证ID相同则对象相等
        assertEquals(admin1, admin2);
        assertEquals(admin1.hashCode(), admin2.hashCode());

        // 验证不同ID的对象不相等
        assertNotEquals(admin1, admin3);
        assertNotEquals(admin1.hashCode(), admin3.hashCode());

        // 验证与非Admin对象比较
        assertNotEquals(admin1, new Object());
    }

    @Test
    void testToString() {
        admin.setId(100);
        admin.setUsername("test_admin");
        admin.setName("Test Admin");

        String toString = admin.toString();

        // 验证包含关键信息
        assertTrue(toString.contains("100"));
        assertTrue(toString.contains("test_admin"));
        assertTrue(toString.contains("Test Admin"));
    }
}