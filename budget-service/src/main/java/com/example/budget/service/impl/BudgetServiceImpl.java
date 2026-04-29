package com.example.budget.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.budget.entity.Budget;
import com.example.budget.entity.BudgetRequest;
import com.example.budget.mapper.BudgetMapper;
import com.example.budget.mapper.BudgetRequestMapper;
import com.example.budget.service.BudgetService;
import com.example.common.config.BudgetApprovalConfig;
import com.example.common.enums.ResultCode;
import com.example.common.exception.BusinessException;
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
    
    @Autowired
    private BudgetApprovalConfig approvalConfig;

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
        Budget existing = budgetMapper.selectById(budget.getId());
        if (existing == null) {
            throw new BusinessException(ResultCode.BUDGET_NOT_FOUND);
        }
        budget.setUpdatedAt(LocalDateTime.now());
        budgetMapper.updateById(budget);
        return budget;
    }

    @Override
    public void delete(Long id) {
        Budget budget = budgetMapper.selectById(id);
        if (budget == null) {
            throw new BusinessException(ResultCode.BUDGET_NOT_FOUND);
        }
        budgetMapper.deleteById(id);
    }

    @Override
    public Budget findById(Long id) {
        Budget budget = budgetMapper.selectById(id);
        if (budget == null) {
            throw new BusinessException(ResultCode.BUDGET_NOT_FOUND);
        }
        return budget;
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
            throw new BusinessException(ResultCode.BUDGET_NOT_FOUND);
        }
        
        BigDecimal remaining = budget.getAmount().subtract(budget.getUsedAmount());
        if (request.getAmount().compareTo(remaining) > 0) {
            request.setStatus(3);
            request.setApprovalLevel(0);
        } else {
            int approvalLevel = approvalConfig.determineApprovalLevel(request.getAmount().doubleValue());
            request.setApprovalLevel(approvalLevel);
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
            throw new BusinessException(ResultCode.BAD_REQUEST, "申请不存在");
        }
        
        request.setApproverId(approverId);
        request.setApprovalComment(comment);
        
        int currentLevel = request.getApprovalLevel();
        int nextLevel = approvalConfig.determineApprovalLevel(request.getAmount().doubleValue());
        
        if (currentLevel < nextLevel) {
            request.setApprovalLevel(currentLevel + 1);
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
            throw new BusinessException(ResultCode.BAD_REQUEST, "申请不存在");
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
        Page<BudgetRequest> pageObj = new Page<>(page, size);
        pageObj.setDesc("created_at");
        return requestMapper.findByStatus(pageObj, 0);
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
        result.put("needsApproval", exceeds || amount.doubleValue() >= approvalConfig.getHighAmountThreshold());
        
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