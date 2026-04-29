package com.example.course.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.course.dto.CourseAuditRequest;
import com.example.course.dto.CourseCreateRequest;
import com.example.course.entity.Course;
import com.example.course.entity.CourseAudit;
import com.example.course.mapper.CourseAuditMapper;
import com.example.course.mapper.CourseMapper;
import com.example.course.service.CourseService;
import com.example.common.enums.CourseAuditStatus;
import com.example.common.enums.CourseStatus;
import com.example.common.enums.ResultCode;
import com.example.common.exception.BusinessException;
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
    public Course create(CourseCreateRequest request) {
        Course course = new Course();
        course.setTitle(request.getTitle());
        course.setDescription(request.getDescription());
        course.setCoverImage(request.getCoverImage());
        course.setCategoryId(request.getCategoryId());
        course.setTeacherId(request.getTeacherId());
        course.setPrice(request.getPrice());
        course.setOriginalPrice(request.getOriginalPrice());
        course.setDuration(request.getDuration());
        course.setStatus(CourseStatus.DRAFT.getCode());
        course.setAuditStatus(CourseAuditStatus.PENDING.getCode());
        course.setCreatedAt(LocalDateTime.now());
        course.setUpdatedAt(LocalDateTime.now());
        courseMapper.insert(course);
        return course;
    }

    @Override
    public Course update(Course course) {
        Course existing = courseMapper.selectById(course.getId());
        if (existing == null) {
            throw new BusinessException(ResultCode.COURSE_NOT_FOUND);
        }
        course.setUpdatedAt(LocalDateTime.now());
        courseMapper.updateById(course);
        return course;
    }

    @Override
    public void delete(Long id) {
        Course course = courseMapper.selectById(id);
        if (course == null) {
            throw new BusinessException(ResultCode.COURSE_NOT_FOUND);
        }
        courseMapper.deleteById(id);
    }

    @Override
    public Course findById(Long id) {
        Course course = courseMapper.selectById(id);
        if (course == null) {
            throw new BusinessException(ResultCode.COURSE_NOT_FOUND);
        }
        return course;
    }

    @Override
    public IPage<Course> findByStatus(Integer status, int page, int size) {
        Page<Course> pageObj = new Page<>(page, size);
        pageObj.setDesc("created_at");
        return courseMapper.findByStatus(pageObj, status);
    }

    @Override
    public IPage<Course> findByCategory(Long categoryId, int page, int size) {
        Page<Course> pageObj = new Page<>(page, size);
        pageObj.setDesc("created_at");
        return courseMapper.findByCategory(pageObj, categoryId);
    }

    @Override
    public IPage<Course> findByTeacher(Long teacherId, int page, int size) {
        Page<Course> pageObj = new Page<>(page, size);
        pageObj.setDesc("created_at");
        return courseMapper.findByTeacher(pageObj, teacherId);
    }

    @Override
    public CourseAudit audit(Long courseId, CourseAuditRequest request) {
        Course course = courseMapper.selectById(courseId);
        if (course == null) {
            throw new BusinessException(ResultCode.COURSE_NOT_FOUND);
        }
        
        CourseAudit audit = new CourseAudit();
        audit.setCourseId(courseId);
        audit.setAuditorId(request.getAuditorId());
        audit.setAuditType(1);
        audit.setAuditResult(request.getResult());
        audit.setAuditComment(request.getComment());
        audit.setAuditTime(LocalDateTime.now());
        audit.setCreatedAt(LocalDateTime.now());
        courseAuditMapper.insert(audit);
        
        course.setAuditStatus(request.getResult());
        if (request.getResult() == CourseAuditStatus.APPROVED.getCode()) {
            course.setStatus(CourseStatus.PUBLISHED.getCode());
            course.setPublishedAt(LocalDateTime.now());
        } else {
            course.setStatus(CourseStatus.DRAFT.getCode());
            course.setAuditMessage(request.getComment());
        }
        course.setUpdatedAt(LocalDateTime.now());
        courseMapper.updateById(course);
        
        return audit;
    }

    @Override
    public Course offline(Long courseId) {
        Course course = courseMapper.selectById(courseId);
        if (course == null) {
            throw new BusinessException(ResultCode.COURSE_NOT_FOUND);
        }
        
        course.setStatus(CourseStatus.OFFLINE.getCode());
        course.setUpdatedAt(LocalDateTime.now());
        courseMapper.updateById(course);
        
        CourseAudit audit = new CourseAudit();
        audit.setCourseId(courseId);
        audit.setAuditType(2);
        audit.setAuditResult(CourseAuditStatus.REJECTED.getCode());
        audit.setAuditComment("课程下架");
        audit.setAuditTime(LocalDateTime.now());
        audit.setCreatedAt(LocalDateTime.now());
        courseAuditMapper.insert(audit);
        
        return course;
    }
}