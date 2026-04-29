package com.example.budget.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.budget.entity.BudgetRequest;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BudgetRequestMapper extends BaseMapper<BudgetRequest> {
    IPage<BudgetRequest> findByStatus(Page<BudgetRequest> page, @Param("status") Integer status);
    IPage<BudgetRequest> findByApprovalLevel(Page<BudgetRequest> page, @Param("approvalLevel") Integer approvalLevel);
    List<BudgetRequest> findPendingRequests();
}