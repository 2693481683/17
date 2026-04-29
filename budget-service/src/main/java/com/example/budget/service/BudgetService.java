package com.example.budget.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.budget.entity.Budget;
import com.example.budget.entity.BudgetRequest;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface BudgetService {
    Budget create(Budget budget);
    Budget update(Budget budget);
    void delete(Long id);
    Budget findById(Long id);
    List<Budget> findByCategory(Long categoryId);
    List<Budget> findByYear(Integer year);
    BudgetRequest createRequest(BudgetRequest request);
    BudgetRequest approveRequest(Long requestId, Long approverId, String comment);
    BudgetRequest rejectRequest(Long requestId, Long approverId, String comment);
    IPage<BudgetRequest> findPendingRequests(int page, int size);
    Map<String, Object> checkBudget(Long categoryId, BigDecimal amount);
    Map<String, Object> getBudgetStats();
}