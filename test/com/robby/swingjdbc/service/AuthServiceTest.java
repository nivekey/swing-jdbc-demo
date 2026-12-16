package com.robby.swingjdbc.service;

import com.robby.swingjdbc.dao.UserDao;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserDao userDao;

    @InjectMocks
    private AuthService authService;

    @Test
    @DisplayName("Test username and password are empty")
    public void authenticate() {
        // when(userDao.login("", "")).thenReturn(false);
        boolean result = authService.authenticate("", "");
        assertEquals(false, result, "Expected authentication to fail for empty username and password");
    }

    @Test
    @DisplayName("Test username empty and wrong password")
    public void authenticate01() {
        // when(userDao.login("", "1234567890")).thenReturn(false);
        boolean result = authService.authenticate("", "1234567890");
        assertEquals(false, result, "Expected false but got " + result);
    }

    @Test
    @DisplayName("Test right username =  kevin.yudo and wrong password = 237")
    public void authenticate02() {
        when(userDao.login("kevin.yudo", "237")).thenReturn(false);
        boolean result = authService.authenticate("kevin.yudo", "237");
        assertEquals(false, result, "Expected false but got " + result);
    }

    @Test
    @DisplayName("Test right username =  kevin.yudo and right password = 2372065")
    public void authenticate03() {
        when(userDao.login("kevin.yudo", "2372065")).thenReturn(true);
        boolean result = authService.authenticate("kevin.yudo", "2372065");
        assertEquals(true, result, "Expected true but got " + result);
    }
}