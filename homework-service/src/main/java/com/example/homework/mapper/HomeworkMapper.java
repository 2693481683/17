package com.example.homework.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.homework.entity.Homework;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface HomeworkMapper extends BaseMapper<Homework> {
    List<Homework> findByCourseId(@Param("courseId") Long courseId);
    List<Homework> findByLessonId(@Param("lessonId") Long lessonId);
}