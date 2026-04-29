package com.example.common.enums;

import lombok.Getter;

@Getter
public enum QuestionStatus {
    
    PENDING(1, "待回答"),
    ANSWERED(2, "已回答");
    
    private final int code;
    private final String description;
    
    QuestionStatus(int code, String description) {
        this.code = code;
        this.description = description;
    }
    
    public static QuestionStatus fromCode(int code) {
        for (QuestionStatus status : values()) {
            if (status.code == code) {
                return status;
            }
        }
        throw new IllegalArgumentException("未知问题状态码: " + code);
    }
}