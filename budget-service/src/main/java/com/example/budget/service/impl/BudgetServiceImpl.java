package com.example.budget.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.budget.entity.Budget;
import com.example.budget.entity.BudgetRequest;
import com.example.budget.mapper.BudgetMapper;
import com.example.budget.mapper.BudgetRequestMapper;
import com.example.budget.service.BudgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class BudgetServiceImpl implements BudgetService {

    @Autowired
    private BudgetMapper budgetMapper;
    
    @Autowired
    private BudgetRequestMapper requestMapper;

    @Override
    public Budget create(Budget budget) {
        budget.setUsedAmount(BigDecimal.ZERO);
        budget.setStatus(1);
        budget.setCreatedAt(LocalDateTime.now());
        budget.setUpdatedAt(LocalDateTime.now());
        budgetMapper.insert(budget);
        return budget;
    }

    @Override
    public Budget update(Budget budget) {
        budget.setUpdatedAt(LocalDateTime.now());
        budgetMapper.updateById(budget);
        return budget;
    }

    @Override
    public void delete(Long id) {
        budgetMapper.deleteById(id);
    }

    @Override
    public Budget findById(Long id) {
        return budgetMapper.selectById(id);
    }

    @Override
    public List<Budget> findByCategory(Long categoryId) {
        return budgetMapper.findByCategory(categoryId);
    }

    @Override
    public List<Budget> findByYear(Integer year) {
        return budgetMapper.findByYear(year);
    }

    @Override
    public BudgetRequest createRequest(BudgetRequest request) {
        Budget budget = budgetMapper.selectById(request.getBudgetId());
        if (budget == null) {
            throw new RuntimeException("预算不存在");
        }
        
        BigDecimal remaining = budget.getAmount().subtract(budget.getUsedAmount());
        if (request.getAmount().compareTo(remaining) > 0) {
            request.setStatus(3);
            request.setApprovalLevel(0);
        } else {
            BigDecimal threshold = budget.getWarningThreshold();
            if (threshold != null && request.getAmount().compareTo(threshold) > 0) {
                request.setApprovalLevel(2);
            } else {
                request.setApprovalLevel(1);
            }
            request.setStatus(0);
        }
        
        request.setSubmittedAt(LocalDateTime.now());
        request.setCreatedAt(LocalDateTime.now());
        requestMapper.insert(request);
        
        return request;
    }

    @Override
    public BudgetRequest approveRequest(Long requestId, Long approverId, String comment) {
        BudgetRequest request = requestMapper.selectById(requestId);
        if (request == null) {
            throw new RuntimeException("申请不存在");
        }
        
        request.setApproverId(approverId);
        request.setApprovalComment(comment);
        
        if (request.getApprovalLevel() == 2) {
            request.setApprovalLevel(3);
            request.setStatus(0);
        } else {
            request.setStatus(1);
            request.setApprovedAt(LocalDateTime.now());
            
            Budget budget = budgetMapper.selectById(request.getBudgetId());
            budget.setUsedAmount(budget.getUsedAmount().add(request.getAmount()));
            budgetMapper.updateById(budget);
        }
        
        request.setUpdatedAt(LocalDateTime.now());
        requestMapper.updateById(request);
        
        return request;
    }

    @Override
    public BudgetRequest rejectRequest(Long requestId, Long approverId, String comment) {
        BudgetRequest request = requestMapper.selectById(requestId);
        if (request == null) {
            throw new RuntimeException("申请不存在");
        }
        
        request.setStatus(2);
        request.setApproverId(approverId);
        request.setApprovalComment(comment);
        request.setUpdatedAt(LocalDateTime.now());
        requestMapper.updateById(request);
        
        return request;
    }

    @Override
    public IPage<BudgetRequest> findPendingRequests(int page, int size) {
        return requestMapper.findByStatus(new Page<>(page, size), 0);
    }

    @Override
    public Map<String, Object> checkBudget(Long categoryId, BigDecimal amount) {
        List<Budget> budgets = budgetMapper.findByCategory(categoryId);
        Map<String, Object> result = new HashMap<>();
        
        BigDecimal totalBudget = BigDecimal.ZERO;
        BigDecimal totalUsed = BigDecimal.ZERO;
        
        for (Budget budget : budgets) {
            totalBudget = totalBudget.add(budget.getAmount());
            totalUsed = totalUsed.add(budget.getUsedAmount());
        }
        
        BigDecimal remaining = totalBudget.subtract(totalUsed);
        boolean exceeds = amount.compareTo(remaining) > 0;
        
        result.put("totalBudget", totalBudget);
        result.put("totalUsed", totalUsed);
        result.put("remaining", remaining);
        result.put("exceeds", exceeds);
        result.put("needsApproval", exceeds);
        
        return result;
    }

    @Override
    public Map<String, Object> getBudgetStats() {
        List<Budget> budgets = budgetMapper.selectList(null);
        Map<String, Object> stats = new HashMap<>();
        
        BigDecimal totalBudget = BigDecimal.ZERO;
        BigDecimal totalUsed = BigDecimal.ZERO;
        int warningCount = 0;
        int exceedCount = 0;
        
        for (Budget budget : budgets) {
            totalBudget = totalBudget.add(budget.getAmount());
            totalUsed = totalUsed.add(budget.getUsedAmount());
            
            BigDecimal remaining = budget.getAmount().subtract(budget.getUsedAmount());
            BigDecimal threshold = budget.getWarningThreshold();
            
            if (threshold != null && remaining.compareTo(threshold) < 0) {
                warningCount++;
            }
            
            if (remaining.compareTo(BigDecimal.ZERO) < 0) {
                exceedCount++;
            }
        }
        
        stats.put("totalBudget", totalBudget);
        stats.put("totalUsed", totalUsed);
        stats.put("remaining", totalBudget.subtract(totalUsed));
        stats.put("warningCount", warningCount);
        stats.put("exceedCount", exceedCount);
        
        return stats;
    }
}