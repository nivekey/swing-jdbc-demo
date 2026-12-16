package com.robby.swingjdbc.service;

import com.robby.swingjdbc.dao.UserDao;

public class AuthService {
    private final UserDao userDao;

    public AuthService(UserDao userDao) {
        this.userDao = userDao;
    }

    public  boolean authenticate(String username, String password) {
        if (username == null || password == null || username.isEmpty() || password.isEmpty()) {
            return false;
        } else {
            return userDao.login(username, password);
        }
    }

}
