package com.example.inventory.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.inventory.entity.InventoryRecord;
import com.example.inventory.entity.InventoryReport;
import com.example.inventory.mapper.InventoryRecordMapper;
import com.example.inventory.mapper.InventoryReportMapper;
import com.example.inventory.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class InventoryServiceImpl implements InventoryService {

    @Autowired
    private InventoryRecordMapper recordMapper;
    
    @Autowired
    private InventoryReportMapper reportMapper;

    @Override
    public List<InventoryRecord> checkCourses(Long checkerId) {
        List<InventoryRecord> records = new ArrayList<>();
        int simulatedCourseCount = 150;
        int simulatedOnlineCount = 148;
        
        for (int i = 1; i <= simulatedCourseCount; i++) {
            InventoryRecord record = new InventoryRecord();
            record.setRecordType(1);
            record.setTargetId((long) i);
            record.setTargetName("课程" + i);
            record.setBookValue("1");
            
            boolean hasDifference = (i == 50 || i == 100);
            record.setActualValue(hasDifference ? "0" : "1");
            record.setDifference(hasDifference ? "-1" : "0");
            record.setStatus(hasDifference ? "差异" : "匹配");
            record.setRemark(hasDifference ? "实际不存在" : "");
            record.setCheckerId(checkerId);
            record.setCheckTime(LocalDateTime.now());
            record.setCreatedAt(LocalDateTime.now());
            
            recordMapper.insert(record);
            records.add(record);
        }
        
        return records;
    }

    @Override
    public List<InventoryRecord> checkTeachers(Long checkerId) {
        List<InventoryRecord> records = new ArrayList<>();
        int simulatedTeacherCount = 50;
        
        for (int i = 1; i <= simulatedTeacherCount; i++) {
            InventoryRecord record = new InventoryRecord();
            record.setRecordType(2);
            record.setTargetId((long) i);
            record.setTargetName("讲师" + i);
            record.setBookValue("1");
            record.setActualValue("1");
            record.setDifference("0");
            record.setStatus("匹配");
            record.setCheckerId(checkerId);
            record.setCheckTime(LocalDateTime.now());
            record.setCreatedAt(LocalDateTime.now());
            
            recordMapper.insert(record);
            records.add(record);
        }
        
        return records;
    }

    @Override
    public List<InventoryRecord> checkLearningData(Long checkerId) {
        List<InventoryRecord> records = new ArrayList<>();
        int simulatedRecordCount = 1000;
        
        for (int i = 1; i <= Math.min(100, simulatedRecordCount / 10); i++) {
            InventoryRecord record = new InventoryRecord();
            record.setRecordType(3);
            record.setTargetId((long) i);
            record.setTargetName("学习记录批次" + i);
            record.setBookValue(String.valueOf(simulatedRecordCount));
            record.setActualValue(String.valueOf(simulatedRecordCount - 5));
            record.setDifference("-5");
            record.setStatus("差异");
            record.setRemark("部分记录丢失");
            record.setCheckerId(checkerId);
            record.setCheckTime(LocalDateTime.now());
            record.setCreatedAt(LocalDateTime.now());
            
            recordMapper.insert(record);
            records.add(record);
        }
        
        return records;
    }

    @Override
    public InventoryReport generateReport(Integer reportType, Long creatorId) {
        List<InventoryRecord> records = recordMapper.findByRecordType(reportType);
        
        int totalCount = records.size();
        int matchCount = (int) records.stream().filter(r -> "匹配".equals(r.getStatus())).count();
        int differenceCount = totalCount - matchCount;
        
        String summary = String.format("共盘点%d项，匹配%d项，差异%d项", totalCount, matchCount, differenceCount);
        String suggestion = differenceCount > 0 ? "建议对差异项进行逐一核对并修正数据" : "数据一致，无需整改";
        
        InventoryReport report = new InventoryReport();
        report.setReportNo(generateReportNo());
        report.setReportType(reportType);
        report.setStatus(differenceCount > 0 ? "待整改" : "已完成");
        report.setTotalCount(totalCount);
        report.setMatchCount(matchCount);
        report.setDifferenceCount(differenceCount);
        report.setSummary(summary);
        report.setRectificationSuggestion(suggestion);
        report.setCreatorId(creatorId);
        report.setCreatedAt(LocalDateTime.now());
        report.setUpdatedAt(LocalDateTime.now());
        
        reportMapper.insert(report);
        
        return report;
    }

    @Override
    public InventoryReport getReportById(Long id) {
        return reportMapper.selectById(id);
    }

    @Override
    public IPage<InventoryReport> listReports(Integer reportType, int page, int size) {
        if (reportType != null) {
            return reportMapper.findByReportType(new Page<>(page, size), reportType);
        }
        return reportMapper.selectPage(new Page<>(page, size), null);
    }

    @Override
    public Map<String, Object> getInventoryStats() {
        List<InventoryRecord> records = recordMapper.selectList(null);
        Map<String, Object> stats = new HashMap<>();
        
        long totalCount = records.size();
        long matchCount = records.stream().filter(r -> "匹配".equals(r.getStatus())).count();
        long differenceCount = totalCount - matchCount;
        
        stats.put("totalCount", totalCount);
        stats.put("matchCount", matchCount);
        stats.put("differenceCount", differenceCount);
        stats.put("matchRate", totalCount > 0 ? (matchCount * 100.0 / totalCount) : 0);
        
        return stats;
    }

    private String generateReportNo() {
        return "RPT" + System.currentTimeMillis() + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    }
}