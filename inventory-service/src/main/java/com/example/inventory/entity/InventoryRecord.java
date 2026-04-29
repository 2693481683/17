package com.example.inventory.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("inventory_record")
public class InventoryRecord {
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private Integer recordType;
    
    private Long targetId;
    
    private String targetName;
    
    private String bookValue;
    
    private String actualValue;
    
    private String difference;
    
    private String status;
    
    private String remark;
    
    private Long checkerId;
    
    private LocalDateTime checkTime;
    
    private LocalDateTime createdAt;
}