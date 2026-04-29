package com.example.inventory.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.inventory.entity.InventoryRecord;
import com.example.inventory.entity.InventoryReport;

import java.util.List;
import java.util.Map;

public interface InventoryService {
    List<InventoryRecord> checkCourses(Long checkerId);
    List<InventoryRecord> checkTeachers(Long checkerId);
    List<InventoryRecord> checkLearningData(Long checkerId);
    InventoryReport generateReport(Integer reportType, Long creatorId);
    InventoryReport getReportById(Long id);
    IPage<InventoryReport> listReports(Integer reportType, int page, int size);
    Map<String, Object> getInventoryStats();
}