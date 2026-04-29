package com.example.learning.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class ProgressUpdateRequest {
    
    @NotNull(message = "用户ID不能为空")
    @Positive(message = "用户ID必须为正整数")
    private Long userId;
    
    @NotNull(message = "课程ID不能为空")
    @Positive(message = "课程ID必须为正整数")
    private Long courseId;
    
    @NotNull(message = "课时ID不能为空")
    @Positive(message = "课时ID必须为正整数")
    private Long lessonId;
    
    @NotNull(message = "进度不能为空")
    @Min(value = 0, message = "进度必须在0-100之间")
    @Max(value = 100, message = "进度必须在0-100之间")
    private Integer progress;
}