package com.example.course.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.course.entity.Course;
import com.example.course.entity.CourseAudit;
import com.example.course.mapper.CourseAuditMapper;
import com.example.course.mapper.CourseMapper;
import com.example.course.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseMapper courseMapper;
    
    @Autowired
    private CourseAuditMapper courseAuditMapper;

    @Override
    public Course create(Course course) {
        course.setStatus(0);
        course.setAuditStatus(0);
        course.setCreatedAt(LocalDateTime.now());
        course.setUpdatedAt(LocalDateTime.now());
        courseMapper.insert(course);
        return course;
    }

    @Override
    public Course update(Course course) {
        course.setUpdatedAt(LocalDateTime.now());
        courseMapper.updateById(course);
        return course;
    }

    @Override
    public void delete(Long id) {
        courseMapper.deleteById(id);
    }

    @Override
    public Course findById(Long id) {
        return courseMapper.selectById(id);
    }

    @Override
    public IPage<Course> findByStatus(Integer status, int page, int size) {
        return courseMapper.findByStatus(new Page<>(page, size), status);
    }

    @Override
    public IPage<Course> findByCategory(Long categoryId, int page, int size) {
        return courseMapper.findByCategory(new Page<>(page, size), categoryId);
    }

    @Override
    public IPage<Course> findByTeacher(Long teacherId, int page, int size) {
        return courseMapper.findByTeacher(new Page<>(page, size), teacherId);
    }

    @Override
    public CourseAudit audit(Long courseId, Long auditorId, Integer result, String comment) {
        Course course = courseMapper.selectById(courseId);
        if (course == null) {
            throw new RuntimeException("课程不存在");
        }
        
        CourseAudit audit = new CourseAudit();
        audit.setCourseId(courseId);
        audit.setAuditorId(auditorId);
        audit.setAuditType(1);
        audit.setAuditResult(result);
        audit.setAuditComment(comment);
        audit.setAuditTime(LocalDateTime.now());
        audit.setCreatedAt(LocalDateTime.now());
        courseAuditMapper.insert(audit);
        
        course.setAuditStatus(result);
        if (result == 1) {
            course.setStatus(1);
            course.setPublishedAt(LocalDateTime.now());
        } else {
            course.setStatus(0);
            course.setAuditMessage(comment);
        }
        course.setUpdatedAt(LocalDateTime.now());
        courseMapper.updateById(course);
        
        return audit;
    }

    @Override
    public Course offline(Long courseId) {
        Course course = courseMapper.selectById(courseId);
        if (course == null) {
            throw new RuntimeException("课程不存在");
        }
        
        course.setStatus(2);
        course.setUpdatedAt(LocalDateTime.now());
        courseMapper.updateById(course);
        
        CourseAudit audit = new CourseAudit();
        audit.setCourseId(courseId);
        audit.setAuditType(2);
        audit.setAuditResult(2);
        audit.setAuditComment("课程下架");
        audit.setAuditTime(LocalDateTime.now());
        audit.setCreatedAt(LocalDateTime.now());
        courseAuditMapper.insert(audit);
        
        return course;
    }
}