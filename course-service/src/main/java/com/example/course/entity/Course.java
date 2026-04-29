package com.example.course.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("course")
public class Course {
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String title;
    
    private String description;
    
    private String coverImage;
    
    private Long categoryId;
    
    private Long teacherId;
    
    private BigDecimal price;
    
    private BigDecimal originalPrice;
    
    private Integer duration;
    
    private Integer status;
    
    private Integer auditStatus;
    
    private String auditMessage;
    
    private Integer totalStudents;
    
    private Integer totalLessons;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
    
    private LocalDateTime publishedAt;
}