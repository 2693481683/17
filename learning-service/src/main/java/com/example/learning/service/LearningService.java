package com.example.learning.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.learning.entity.CourseLesson;
import com.example.learning.entity.LearningProgress;
import com.example.learning.entity.UserCourse;

import java.util.List;
import java.util.Map;

public interface LearningService {
    UserCourse enroll(Long userId, Long courseId);
    LearningProgress updateProgress(Long userId, Long courseId, Long lessonId, Integer progress);
    UserCourse getUserCourse(Long userId, Long courseId);
    IPage<UserCourse> getUserCourses(Long userId, int page, int size);
    List<LearningProgress> getLearningProgress(Long userId, Long courseId);
    List<CourseLesson> getCourseLessons(Long courseId);
    Map<String, Object> getLearningStats(Long userId);
}