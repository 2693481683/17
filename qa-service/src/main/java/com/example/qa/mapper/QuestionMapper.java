package com.example.qa.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.qa.entity.Question;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface QuestionMapper extends BaseMapper<Question> {
    IPage<Question> findByCourseId(Page<Question> page, @Param("courseId") Long courseId);
    IPage<Question> findByUserId(Page<Question> page, @Param("userId") Long userId);
    List<Question> findUnanswered();
}