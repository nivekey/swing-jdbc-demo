package com.robby.swingjdbc.dao;

public class UserDao {
    public boolean login(String username, String password) {
        return username.equals("kevin.yudo") && password.equals("2372065");
    }
}
