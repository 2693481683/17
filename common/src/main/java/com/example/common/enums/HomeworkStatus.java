package com.example.common.enums;

import lombok.Getter;

@Getter
public enum HomeworkStatus {
    
    PENDING(0, "待提交"),
    SUBMITTED(1, "已提交"),
    GRADED(2, "已批改");
    
    private final int code;
    private final String description;
    
    HomeworkStatus(int code, String description) {
        this.code = code;
        this.description = description;
    }
    
    public static HomeworkStatus fromCode(int code) {
        for (HomeworkStatus status : values()) {
            if (status.code == code) {
                return status;
            }
        }
        throw new IllegalArgumentException("未知作业状态码: " + code);
    }
}