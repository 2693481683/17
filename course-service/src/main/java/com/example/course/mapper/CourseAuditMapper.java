package com.example.course.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.course.entity.CourseAudit;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CourseAuditMapper extends BaseMapper<CourseAudit> {
    List<CourseAudit> findByCourseId(@Param("courseId") Long courseId);
}