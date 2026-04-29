package com.example.auth.service;

import com.example.auth.entity.User;

public interface UserService {
    User register(User user);
    User login(String username, String password);
    User findById(Long id);
    User findByUsername(String username);
    User update(User user);
    void delete(Long id);
}