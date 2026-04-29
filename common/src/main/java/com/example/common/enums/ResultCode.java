package com.example.common.enums;

import lombok.Getter;

@Getter
public enum ResultCode {
    
    SUCCESS(200, "操作成功"),
    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未登录或登录已过期"),
    FORBIDDEN(403, "无权限访问"),
    NOT_FOUND(404, "资源不存在"),
    INTERNAL_ERROR(500, "系统内部错误"),
    
    USER_NOT_FOUND(1001, "用户不存在"),
    USER_EXISTS(1002, "用户已存在"),
    PASSWORD_ERROR(1003, "密码错误"),
    USER_DISABLED(1004, "用户已被禁用"),
    
    COURSE_NOT_FOUND(2001, "课程不存在"),
    COURSE_NOT_PUBLISHED(2002, "课程未上架"),
    COURSE_AUDIT_FAILED(2003, "课程审核未通过"),
    
    ORDER_NOT_FOUND(3001, "订单不存在"),
    ORDER_STATUS_ERROR(3002, "订单状态不正确"),
    
    HOMEWORK_NOT_FOUND(4001, "作业不存在"),
    
    BUDGET_NOT_FOUND(5001, "预算不存在"),
    BUDGET_EXCEEDED(5002, "预算已超支"),
    BUDGET_INSUFFICIENT(5003, "预算不足"),
    
    VALIDATION_ERROR(9001, "参数校验失败");
    
    private final int code;
    private final String message;
    
    ResultCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}