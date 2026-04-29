package com.example.inventory.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.inventory.entity.InventoryRecord;
import com.example.inventory.entity.InventoryReport;
import com.example.inventory.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @PostMapping("/check/courses")
    public ResponseEntity<List<InventoryRecord>> checkCourses(@RequestBody Map<String, Long> request) {
        Long checkerId = request.get("checkerId");
        return ResponseEntity.ok(inventoryService.checkCourses(checkerId));
    }

    @PostMapping("/check/teachers")
    public ResponseEntity<List<InventoryRecord>> checkTeachers(@RequestBody Map<String, Long> request) {
        Long checkerId = request.get("checkerId");
        return ResponseEntity.ok(inventoryService.checkTeachers(checkerId));
    }

    @PostMapping("/check/learning-data")
    public ResponseEntity<List<InventoryRecord>> checkLearningData(@RequestBody Map<String, Long> request) {
        Long checkerId = request.get("checkerId");
        return ResponseEntity.ok(inventoryService.checkLearningData(checkerId));
    }

    @PostMapping("/report")
    public ResponseEntity<InventoryReport> generateReport(@RequestBody Map<String, Object> request) {
        Integer reportType = (Integer) request.get("reportType");
        Long creatorId = Long.parseLong(request.get("creatorId").toString());
        return ResponseEntity.ok(inventoryService.generateReport(reportType, creatorId));
    }

    @GetMapping("/report/{id}")
    public ResponseEntity<InventoryReport> getReport(@PathVariable Long id) {
        return ResponseEntity.ok(inventoryService.getReportById(id));
    }

    @GetMapping("/reports")
    public ResponseEntity<IPage<InventoryReport>> listReports(
            @RequestParam(required = false) Integer reportType,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(inventoryService.listReports(reportType, page, size));
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        return ResponseEntity.ok(inventoryService.getInventoryStats());
    }
}