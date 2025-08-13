package com.example.application;

import com.example.domain.aggregates.UserAggregate;

public interface UserService {
    UserAggregate getUserById(String userId);
    void updateUserName(String userId, String newName);
    void updateUserEmail(String userId, String newEmail);
    UserAggregate createUser(String name, String email);
}