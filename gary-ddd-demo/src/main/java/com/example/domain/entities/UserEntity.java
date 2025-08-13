package com.example.domain.entities;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.example.domain.valueobjects.Email;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@TableName("user")
public class UserEntity {
    @TableId(type = IdType.ASSIGN_ID)
    private String userId;
    private String name;
    private String email;

    public void changeName(String newName) {
        this.name = newName;
    }

    public void changeEmail(Email newEmail) {
        this.email = newEmail.getValue();
    }
}