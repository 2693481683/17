package com.example.order.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class OrderCreateRequest {
    
    @NotNull(message = "用户ID不能为空")
    @Positive(message = "用户ID必须为正整数")
    private Long userId;
    
    @NotNull(message = "课程ID不能为空")
    @Positive(message = "课程ID必须为正整数")
    private Long courseId;
}