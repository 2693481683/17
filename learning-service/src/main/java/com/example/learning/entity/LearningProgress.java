package com.example.learning.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("learning_progress")
public class LearningProgress {
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private Long userId;
    
    private Long courseId;
    
    private Long lessonId;
    
    private Integer progress;
    
    private LocalDateTime lastLearningTime;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
}