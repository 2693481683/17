package com.example.course.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.course.entity.Course;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CourseMapper extends BaseMapper<Course> {
    IPage<Course> findByStatus(Page<Course> page, @Param("status") Integer status);
    IPage<Course> findByCategory(Page<Course> page, @Param("categoryId") Long categoryId);
    IPage<Course> findByTeacher(Page<Course> page, @Param("teacherId") Long teacherId);
    List<Course> findNeedAudit();
}