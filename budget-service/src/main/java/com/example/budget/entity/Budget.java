package com.example.budget.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("budget")
public class Budget {
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private Long categoryId;
    
    private String categoryName;
    
    private Integer budgetType;
    
    private Integer year;
    
    private Integer month;
    
    private BigDecimal amount;
    
    private BigDecimal usedAmount;
    
    private BigDecimal warningThreshold;
    
    private Integer status;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
}