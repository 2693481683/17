package com.example.qa.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("question")
public class Question {
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private Long userId;
    
    private Long courseId;
    
    private Long lessonId;
    
    private String title;
    
    private String content;
    
    private Integer status;
    
    private Integer answerCount;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
}