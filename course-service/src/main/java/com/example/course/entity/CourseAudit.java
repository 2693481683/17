package com.example.course.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("course_audit")
public class CourseAudit {
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private Long courseId;
    
    private Long auditorId;
    
    private Integer auditType;
    
    private Integer auditResult;
    
    private String auditComment;
    
    private LocalDateTime auditTime;
    
    private LocalDateTime createdAt;
}