package com.example.homework.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HomeworkCreateRequest {
    
    @NotNull(message = "课程ID不能为空")
    @Positive(message = "课程ID必须为正整数")
    private Long courseId;
    
    private Long lessonId;
    
    @NotBlank(message = "作业标题不能为空")
    private String title;
    
    @NotBlank(message = "作业内容不能为空")
    private String content;
    
    private String attachment;
    
    @NotNull(message = "截止时间不能为空")
    private LocalDateTime deadline;
    
    @NotNull(message = "满分不能为空")
    @Positive(message = "满分必须为正整数")
    private Integer maxScore;
}