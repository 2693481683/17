package com.example.inspection.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.inspection.entity.InspectionRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface InspectionRecordMapper extends BaseMapper<InspectionRecord> {
    IPage<InspectionRecord> findByPlanId(Page<InspectionRecord> page, @Param("planId") Long planId);
    IPage<InspectionRecord> findByServiceName(Page<InspectionRecord> page, @Param("serviceName") String serviceName);
    List<InspectionRecord> findByStatus(@Param("status") Integer status);
}