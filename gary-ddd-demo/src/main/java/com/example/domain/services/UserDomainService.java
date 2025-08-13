package com.example.domain.services;

import com.example.domain.aggregates.UserAggregate;
import com.example.domain.valueobjects.Email;
import org.springframework.stereotype.Service;

@Service
public class UserDomainService {
    public boolean validateEmailChange(UserAggregate user, Email newEmail) {
        // 检查邮箱是否已被使用
        // 在实际应用中，这里可能需要调用基础设施层的仓储来检查
        return !user.getEmail().equals(newEmail);
    }

    public void updateUserEmail(UserAggregate user, Email newEmail) {
        if (validateEmailChange(user, newEmail)) {
            user.changeEmail(newEmail);
        } else {
            throw new IllegalArgumentException("New email is the same as current email");
        }
    }
}