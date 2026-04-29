package com.example.notification.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("reminder_task")
public class ReminderTask {
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private Integer taskType;
    
    private Long userId;
    
    private Long targetId;
    
    private String targetName;
    
    private LocalDateTime remindTime;
    
    private Integer status;
    
    private Integer repeatType;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime executedAt;
}