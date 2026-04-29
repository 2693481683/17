package com.example.inspection.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("inspection_record")
public class InspectionRecord {
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private Long planId;
    
    private String serviceName;
    
    private Integer serviceType;
    
    private Integer status;
    
    private String qualityScore;
    
    private Integer complaintCount;
    
    private Integer onlineDays;
    
    private String problemDesc;
    
    private String solution;
    
    private Long inspectorId;
    
    private LocalDateTime inspectionTime;
    
    private LocalDateTime createdAt;
}