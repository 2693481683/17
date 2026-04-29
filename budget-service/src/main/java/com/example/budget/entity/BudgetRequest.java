package com.example.budget.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("budget_request")
public class BudgetRequest {
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private Long budgetId;
    
    private Long categoryId;
    
    private BigDecimal amount;
    
    private String reason;
    
    private Integer status;
    
    private Integer approvalLevel;
    
    private Long approverId;
    
    private String approvalComment;
    
    private LocalDateTime submittedAt;
    
    private LocalDateTime approvedAt;
    
    private LocalDateTime createdAt;
}