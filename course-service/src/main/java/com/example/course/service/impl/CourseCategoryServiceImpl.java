package com.example.course.service.impl;

import com.example.course.entity.CourseCategory;
import com.example.course.mapper.CourseCategoryMapper;
import com.example.course.service.CourseCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CourseCategoryServiceImpl implements CourseCategoryService {

    @Autowired
    private CourseCategoryMapper categoryMapper;

    @Override
    public CourseCategory create(CourseCategory category) {
        category.setStatus(1);
        category.setCreatedAt(LocalDateTime.now());
        category.setUpdatedAt(LocalDateTime.now());
        categoryMapper.insert(category);
        return category;
    }

    @Override
    public CourseCategory update(CourseCategory category) {
        category.setUpdatedAt(LocalDateTime.now());
        categoryMapper.updateById(category);
        return category;
    }

    @Override
    public void delete(Long id) {
        categoryMapper.deleteById(id);
    }

    @Override
    public CourseCategory findById(Long id) {
        return categoryMapper.selectById(id);
    }

    @Override
    public List<CourseCategory> findAllActive() {
        return categoryMapper.findAllActive();
    }

    @Override
    public List<CourseCategory> findByParentId(Integer parentId) {
        return categoryMapper.findByParentId(parentId);
    }
}