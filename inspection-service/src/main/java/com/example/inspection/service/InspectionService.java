package com.example.inspection.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.inspection.entity.InspectionPlan;
import com.example.inspection.entity.InspectionRecord;

import java.util.List;
import java.util.Map;

public interface InspectionService {
    InspectionPlan createPlan(InspectionPlan plan);
    InspectionPlan updatePlan(InspectionPlan plan);
    void deletePlan(Long id);
    InspectionPlan findPlanById(Long id);
    List<InspectionPlan> findAllPlans();
    InspectionRecord executeInspection(Long planId, Long inspectorId);
    InspectionRecord updateInspection(Long recordId, String solution);
    IPage<InspectionRecord> findRecordsByPlan(Long planId, int page, int size);
    List<InspectionRecord> findProblematicRecords();
    Map<String, Object> getInspectionStats();
}