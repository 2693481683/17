package com.example.course.service;

import com.example.course.entity.CourseCategory;

import java.util.List;

public interface CourseCategoryService {
    CourseCategory create(CourseCategory category);
    CourseCategory update(CourseCategory category);
    void delete(Long id);
    CourseCategory findById(Long id);
    List<CourseCategory> findAllActive();
    List<CourseCategory> findByParentId(Integer parentId);
}