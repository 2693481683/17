package com.example.homework.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("homework_submission")
public class HomeworkSubmission {
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private Long homeworkId;
    
    private Long userId;
    
    private String content;
    
    private String attachment;
    
    private Integer score;
    
    private String feedback;
    
    private Integer status;
    
    private LocalDateTime submittedAt;
    
    private LocalDateTime gradedAt;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
}