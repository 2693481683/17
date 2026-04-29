package com.example.learning.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.learning.entity.CourseLesson;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CourseLessonMapper extends BaseMapper<CourseLesson> {
    List<CourseLesson> findByCourseId(@Param("courseId") Long courseId);
    int countByCourseId(@Param("courseId") Long courseId);
}