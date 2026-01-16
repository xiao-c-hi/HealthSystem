package com.example.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class UserTest {

    @Test
    void testUserInheritance() {
        assertTrue(new User() instanceof Account, "User should inherit from Account");
    }

    @Test
    void testIdGetterSetter() {
        User user = new User();
        user.setId(1);
        assertEquals(1, user.getId(), "ID getter/setter test failed");
    }

    @Test
    void testUsernameGetterSetter() {
        User user = new User();
        user.setUsername("testUser");
        assertEquals("testUser", user.getUsername(), "Username getter/setter test failed");
    }

    @Test
    void testPasswordGetterSetter() {
        User user = new User();
        user.setPassword("password123");
        assertEquals("password123", user.getPassword(), "Password getter/setter test failed");
    }

    @Test
    void testNameGetterSetter() {
        User user = new User();
        user.setName("Test Name");
        assertEquals("Test Name", user.getName(), "Name getter/setter test failed");
    }

    @Test
    void testAvatarGetterSetter() {
        User user = new User();
        user.setAvatar("avatar.png");
        assertEquals("avatar.png", user.getAvatar(), "Avatar getter/setter test failed");
    }

    @Test
    void testRoleGetterSetter() {
        User user = new User();
        user.setRole("ADMIN");
        assertEquals("ADMIN", user.getRole(), "Role getter/setter test failed");
    }

    @Test
    void testPhoneGetterSetter() {
        User user = new User();
        user.setPhone("123-456-7890");
        assertEquals("123-456-7890", user.getPhone(), "Phone getter/setter test failed");
    }

    @Test
    void testEmailGetterSetter() {
        User user = new User();
        user.setEmail("test@example.com");
        assertEquals("test@example.com", user.getEmail(), "Email getter/setter test failed");
    }

    @Test
    void testAllArgsConstructor() {
        User user = new User();
        user.setId(1);
        user.setUsername("testUser");
        user.setPassword("password123");
        user.setName("Test Name");
        user.setAvatar("avatar.png");
        user.setRole("USER");
        user.setPhone("123-456-7890");
        user.setEmail("test@example.com");

        assertEquals(1, user.getId());
        assertEquals("testUser", user.getUsername());
        assertEquals("password123", user.getPassword());
        assertEquals("Test Name", user.getName());
        assertEquals("avatar.png", user.getAvatar());
        assertEquals("USER", user.getRole());
        assertEquals("123-456-7890", user.getPhone());
        assertEquals("test@example.com", user.getEmail());
    }
}