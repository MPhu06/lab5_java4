package com.poly.lab5.dao;

import com.poly.lab5.entity.User;

public interface UserDAO {
    User findById(String id);
}
