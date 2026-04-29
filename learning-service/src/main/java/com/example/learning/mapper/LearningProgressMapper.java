package com.example.learning.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.learning.entity.LearningProgress;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface LearningProgressMapper extends BaseMapper<LearningProgress> {
    LearningProgress findByUserAndLesson(@Param("userId") Long userId, @Param("lessonId") Long lessonId);
    List<LearningProgress> findByUserAndCourse(@Param("userId") Long userId, @Param("courseId") Long courseId);
}