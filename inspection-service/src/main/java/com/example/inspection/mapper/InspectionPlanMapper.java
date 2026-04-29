package com.example.inspection.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.inspection.entity.InspectionPlan;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface InspectionPlanMapper extends BaseMapper<InspectionPlan> {
    List<InspectionPlan> findByServiceType(@Param("serviceType") Integer serviceType);
    List<InspectionPlan> findDuePlans();
}