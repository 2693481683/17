package com.example.course.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CourseAuditRequest {
    
    @NotNull(message = "审核人ID不能为空")
    @Positive(message = "审核人ID必须为正整数")
    private Long auditorId;
    
    @NotNull(message = "审核结果不能为空")
    @Min(value = 0, message = "审核结果必须为0或1")
    @Max(value = 1, message = "审核结果必须为0或1")
    private Integer result;
    
    private String comment;
}