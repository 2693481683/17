package com.example.budget.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.budget.entity.Budget;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BudgetMapper extends BaseMapper<Budget> {
    List<Budget> findByCategory(@Param("categoryId") Long categoryId);
    List<Budget> findByYear(@Param("year") Integer year);
    List<Budget> findByType(@Param("budgetType") Integer budgetType);
    Budget findByCategoryAndPeriod(@Param("categoryId") Long categoryId, @Param("year") Integer year, @Param("month") Integer month);
}