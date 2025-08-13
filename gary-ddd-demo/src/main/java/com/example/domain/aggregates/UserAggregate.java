package com.example.domain.aggregates;

import com.example.domain.entities.UserEntity;
import com.example.domain.valueobjects.Email;
import lombok.Getter;

@Getter
public class UserAggregate {
    private final UserEntity userEntity;

    public UserAggregate(UserEntity userEntity) {
        this.userEntity = userEntity;
    }

    public void changeName(String newName) {
        userEntity.changeName(newName);
    }

    public void changeEmail(Email newEmail) {
        userEntity.changeEmail(newEmail);
    }

    public String getUserId() {
        return userEntity.getUserId();
    }

    public String getName() {
        return userEntity.getName();
    }

    public Email getEmail() {
        return new Email(userEntity.getEmail());
    }
}