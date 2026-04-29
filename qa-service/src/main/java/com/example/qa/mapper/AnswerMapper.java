package com.example.qa.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.qa.entity.Answer;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface AnswerMapper extends BaseMapper<Answer> {
    List<Answer> findByQuestionId(@Param("questionId") Long questionId);
    List<Answer> findByUserId(@Param("userId") Long userId);
}