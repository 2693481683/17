package com.example.inspection.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.inspection.entity.InspectionPlan;
import com.example.inspection.entity.InspectionRecord;
import com.example.inspection.mapper.InspectionPlanMapper;
import com.example.inspection.mapper.InspectionRecordMapper;
import com.example.inspection.service.InspectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class InspectionServiceImpl implements InspectionService {

    @Autowired
    private InspectionPlanMapper planMapper;
    
    @Autowired
    private InspectionRecordMapper recordMapper;

    @Override
    public InspectionPlan createPlan(InspectionPlan plan) {
        plan.setStatus(1);
        plan.setNextInspectionTime(LocalDateTime.now());
        plan.setCreatedAt(LocalDateTime.now());
        plan.setUpdatedAt(LocalDateTime.now());
        planMapper.insert(plan);
        return plan;
    }

    @Override
    public InspectionPlan updatePlan(InspectionPlan plan) {
        plan.setUpdatedAt(LocalDateTime.now());
        planMapper.updateById(plan);
        return plan;
    }

    @Override
    public void deletePlan(Long id) {
        planMapper.deleteById(id);
    }

    @Override
    public InspectionPlan findPlanById(Long id) {
        return planMapper.selectById(id);
    }

    @Override
    public List<InspectionPlan> findAllPlans() {
        return planMapper.selectList(null);
    }

    @Override
    public InspectionRecord executeInspection(Long planId, Long inspectorId) {
        InspectionPlan plan = planMapper.selectById(planId);
        if (plan == null) {
            throw new RuntimeException("巡检计划不存在");
        }
        
        String[] services = plan.getServiceNames().split(",");
        String serviceName = services[new Random().nextInt(services.length)];
        
        int status = new Random().nextInt(3);
        String qualityScore = String.valueOf(80 + new Random().nextInt(20));
        int complaintCount = new Random().nextInt(10);
        int onlineDays = 30 + new Random().nextInt(365);
        
        String problemDesc = "";
        String solution = "";
        if (status == 1) {
            problemDesc = "服务响应时间略有延迟";
            solution = "建议优化数据库查询";
        } else if (status == 2) {
            problemDesc = "部分接口异常";
            solution = "建议紧急修复";
        }
        
        InspectionRecord record = new InspectionRecord();
        record.setPlanId(planId);
        record.setServiceName(serviceName);
        record.setServiceType(plan.getServiceType());
        record.setStatus(status);
        record.setQualityScore(qualityScore);
        record.setComplaintCount(complaintCount);
        record.setOnlineDays(onlineDays);
        record.setProblemDesc(problemDesc);
        record.setSolution(solution);
        record.setInspectorId(inspectorId);
        record.setInspectionTime(LocalDateTime.now());
        record.setCreatedAt(LocalDateTime.now());
        
        recordMapper.insert(record);
        
        plan.setNextInspectionTime(LocalDateTime.now().plusDays(plan.getFrequency()));
        planMapper.updateById(plan);
        
        return record;
    }

    @Override
    public InspectionRecord updateInspection(Long recordId, String solution) {
        InspectionRecord record = recordMapper.selectById(recordId);
        if (record == null) {
            throw new RuntimeException("巡检记录不存在");
        }
        
        record.setSolution(solution);
        record.setStatus(0);
        recordMapper.updateById(record);
        
        return record;
    }

    @Override
    public IPage<InspectionRecord> findRecordsByPlan(Long planId, int page, int size) {
        return recordMapper.findByPlanId(new Page<>(page, size), planId);
    }

    @Override
    public List<InspectionRecord> findProblematicRecords() {
        return recordMapper.findByStatus(1);
    }

    @Override
    public Map<String, Object> getInspectionStats() {
        List<InspectionRecord> records = recordMapper.selectList(null);
        Map<String, Object> stats = new HashMap<>();
        
        long totalCount = records.size();
        long normalCount = records.stream().filter(r -> r.getStatus() == 0).count();
        long warningCount = records.stream().filter(r -> r.getStatus() == 1).count();
        long errorCount = records.stream().filter(r -> r.getStatus() == 2).count();
        
        double avgQualityScore = records.stream()
                .mapToDouble(r -> Double.parseDouble(r.getQualityScore()))
                .average()
                .orElse(0);
        
        int totalComplaints = records.stream()
                .mapToInt(InspectionRecord::getComplaintCount)
                .sum();
        
        stats.put("totalInspections", totalCount);
        stats.put("normalCount", normalCount);
        stats.put("warningCount", warningCount);
        stats.put("errorCount", errorCount);
        stats.put("avgQualityScore", avgQualityScore);
        stats.put("totalComplaints", totalComplaints);
        
        return stats;
    }
}