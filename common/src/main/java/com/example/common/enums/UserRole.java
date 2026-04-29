package com.example.common.enums;

import lombok.Getter;

@Getter
public enum UserRole {
    
    ADMIN(1, "管理员"),
    TEACHER(2, "讲师"),
    STUDENT(3, "学员");
    
    private final int code;
    private final String description;
    
    UserRole(int code, String description) {
        this.code = code;
        this.description = description;
    }
    
    public static UserRole fromCode(int code) {
        for (UserRole role : values()) {
            if (role.code == code) {
                return role;
            }
        }
        throw new IllegalArgumentException("未知角色码: " + code);
    }
}