package com.example.application.impl;

import com.example.application.UserService;
import com.example.domain.aggregates.UserAggregate;
import com.example.domain.entities.UserEntity;
import com.example.domain.services.UserDomainService;
import com.example.domain.valueobjects.Email;
import com.example.infrastructure.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserDomainService userDomainService;

    @Autowired
    public UserServiceImpl(UserRepository userRepository, UserDomainService userDomainService) {
        this.userRepository = userRepository;
        this.userDomainService = userDomainService;
    }

    @Override
    public UserAggregate getUserById(String userId) {
        UserEntity userEntity = userRepository.getById(userId);
        return userEntity != null ? new UserAggregate(userEntity) : null;
    }

    @Override
    public void updateUserName(String userId, String newName) {
        UserEntity userEntity = userRepository.getById(userId);
        if (userEntity != null) {
            userEntity.changeName(newName);
            userRepository.save(userEntity);
        }
    }

    @Override
    public void updateUserEmail(String userId, String newEmail) {
        UserAggregate userAggregate = getUserById(userId);
        if (userAggregate != null) {
            Email email = new Email(newEmail);
            userDomainService.updateUserEmail(userAggregate, email);
            userRepository.save(userAggregate.getUserEntity());
        }
    }

    @Override
    public UserAggregate createUser(String name, String email) {
        UserEntity userEntity = new UserEntity();
        userEntity.setName(name);
        userEntity.setEmail(new Email(email).getValue());
        userRepository.save(userEntity);
        return new UserAggregate(userEntity);
    }
}