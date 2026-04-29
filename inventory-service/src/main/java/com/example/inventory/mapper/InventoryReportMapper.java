package com.example.inventory.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.inventory.entity.InventoryReport;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface InventoryReportMapper extends BaseMapper<InventoryReport> {
    IPage<InventoryReport> findByReportType(Page<InventoryReport> page, @Param("reportType") Integer reportType);
    InventoryReport findByReportNo(@Param("reportNo") String reportNo);
}