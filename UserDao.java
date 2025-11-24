package com.onlinefood.dao;

import com.onlinefood.model.User;

public interface UserDao {
    User findByUsernameAndPassword(String username, String password) throws Exception;
}
