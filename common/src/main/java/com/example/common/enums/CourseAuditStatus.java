package com.example.common.enums;

import lombok.Getter;

@Getter
public enum CourseAuditStatus {
    
    PENDING(0, "待审核"),
    APPROVED(1, "审核通过"),
    REJECTED(2, "审核拒绝");
    
    private final int code;
    private final String description;
    
    CourseAuditStatus(int code, String description) {
        this.code = code;
        this.description = description;
    }
    
    public static CourseAuditStatus fromCode(int code) {
        for (CourseAuditStatus status : values()) {
            if (status.code == code) {
                return status;
            }
        }
        throw new IllegalArgumentException("未知审核状态码: " + code);
    }
}