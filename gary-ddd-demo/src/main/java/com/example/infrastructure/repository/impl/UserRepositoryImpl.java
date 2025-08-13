package com.example.infrastructure.repository.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.domain.entities.UserEntity;
import com.example.infrastructure.mapper.UserMapper;
import com.example.infrastructure.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepositoryImpl implements UserRepository {
    private final UserMapper userMapper;

    @Autowired
    public UserRepositoryImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public UserEntity getById(String userId) {
        return userMapper.selectById(userId);
    }

    @Override
    public void save(UserEntity userEntity) {
        if (userEntity.getUserId() != null) {
            userMapper.updateById(userEntity);
        } else {
            userMapper.insert(userEntity);
        }
    }

    @Override
    public void delete(String userId) {
        userMapper.deleteById(userId);
    }
}