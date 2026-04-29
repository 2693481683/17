package com.example.learning.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.learning.entity.UserCourse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserCourseMapper extends BaseMapper<UserCourse> {
    IPage<UserCourse> findByUserId(Page<UserCourse> page, @Param("userId") Long userId);
    UserCourse findByUserAndCourse(@Param("userId") Long userId, @Param("courseId") Long courseId);
}