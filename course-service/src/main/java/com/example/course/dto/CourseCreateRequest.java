package com.example.course.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CourseCreateRequest {
    
    @NotBlank(message = "课程标题不能为空")
    @Size(max = 200, message = "课程标题长度不能超过200")
    private String title;
    
    @Size(max = 2000, message = "课程描述长度不能超过2000")
    private String description;
    
    private String coverImage;
    
    @NotNull(message = "分类ID不能为空")
    @Positive(message = "分类ID必须为正整数")
    private Long categoryId;
    
    @NotNull(message = "讲师ID不能为空")
    @Positive(message = "讲师ID必须为正整数")
    private Long teacherId;
    
    @NotNull(message = "课程价格不能为空")
    private BigDecimal price;
    
    private BigDecimal originalPrice;
    
    @Positive(message = "课程时长必须为正整数")
    private Integer duration;
}