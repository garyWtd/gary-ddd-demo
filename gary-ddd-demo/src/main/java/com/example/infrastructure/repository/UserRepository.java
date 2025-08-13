package com.example.infrastructure.repository;

import com.example.domain.entities.UserEntity;

public interface UserRepository {
    UserEntity getById(String userId);
    void save(UserEntity userEntity);
    void delete(String userId);
}