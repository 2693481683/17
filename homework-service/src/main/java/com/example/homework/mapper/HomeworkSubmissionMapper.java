package com.example.homework.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.homework.entity.HomeworkSubmission;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface HomeworkSubmissionMapper extends BaseMapper<HomeworkSubmission> {
    IPage<HomeworkSubmission> findByHomeworkId(Page<HomeworkSubmission> page, @Param("homeworkId") Long homeworkId);
    IPage<HomeworkSubmission> findByUserId(Page<HomeworkSubmission> page, @Param("userId") Long userId);
    HomeworkSubmission findByHomeworkAndUser(@Param("homeworkId") Long homeworkId, @Param("userId") Long userId);
}