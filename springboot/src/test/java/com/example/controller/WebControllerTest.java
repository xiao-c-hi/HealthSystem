package com.example.controller;

import com.example.common.Result;
import com.example.entity.Account;
import com.example.entity.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class WebControllerTest {


    WebController webController = new WebController();

    @Test
    void testHello() {
        Result result = webController.hello();
        Assertions.assertEquals(new Result(), result);
    }

    @Test
    void testLogin() {
        Result result = webController.login(new Account());
        Assertions.assertEquals(new Result(), result);
    }

    @Test
    void testRegister() {
        Result result = webController.register(new User());
        Assertions.assertEquals(new Result(), result);
    }

    @Test
    void testUpdatePassword() {
        Result result = webController.updatePassword(new Account());
        Assertions.assertEquals(new Result(), result);
    }

    @Test
    void testSelectLine1() {
        Result result = webController.selectLine1();
        Assertions.assertEquals(new Result(), result);
    }

    @Test
    void testSelectLine2() {
        Result result = webController.selectLine2();
        Assertions.assertEquals(new Result(), result);
    }

    @Test
    void testSelectLine3() {
        Result result = webController.selectLine3();
        Assertions.assertEquals(new Result(), result);
    }
}

//Generated with love by TestMe :) Please raise issues & feature requests at: https://weirddev.com/forum#!/testme