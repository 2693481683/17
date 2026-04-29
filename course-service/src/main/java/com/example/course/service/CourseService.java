package com.example.course.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.course.entity.Course;
import com.example.course.entity.CourseAudit;

public interface CourseService {
    Course create(Course course);
    Course update(Course course);
    void delete(Long id);
    Course findById(Long id);
    IPage<Course> findByStatus(Integer status, int page, int size);
    IPage<Course> findByCategory(Long categoryId, int page, int size);
    IPage<Course> findByTeacher(Long teacherId, int page, int size);
    CourseAudit audit(Long courseId, Long auditorId, Integer result, String comment);
    Course offline(Long courseId);
}