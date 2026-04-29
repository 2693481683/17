package com.example.inventory.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("inventory_report")
public class InventoryReport {
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String reportNo;
    
    private Integer reportType;
    
    private String status;
    
    private Integer totalCount;
    
    private Integer matchCount;
    
    private Integer differenceCount;
    
    private String summary;
    
    private String rectificationSuggestion;
    
    private Long creatorId;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
}