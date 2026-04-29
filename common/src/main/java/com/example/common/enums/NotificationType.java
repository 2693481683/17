package com.example.common.enums;

import lombok.Getter;

@Getter
public enum NotificationType {
    
    LEARNING_REMINDER(0, "课程学习提醒"),
    HOMEWORK_REMINDER(1, "作业提交预警"),
    APPROVAL_REMINDER(2, "审批待办"),
    COURSE_UPDATE(3, "课程更新通知"),
    ANSWER_REMINDER(4, "答疑回复提醒"),
    PAYMENT_REMINDER(5, "订单支付提醒");
    
    private final int code;
    private final String description;
    
    NotificationType(int code, String description) {
        this.code = code;
        this.description = description;
    }
    
    public static NotificationType fromCode(int code) {
        for (NotificationType type : values()) {
            if (type.code == code) {
                return type;
            }
        }
        throw new IllegalArgumentException("未知通知类型码: " + code);
    }
}