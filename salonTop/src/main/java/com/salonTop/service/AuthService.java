package com.salonTop.service;

import com.salonTop.entity.User;

public interface AuthService {
    User register(User user);
    String login(String username, String password);
}
