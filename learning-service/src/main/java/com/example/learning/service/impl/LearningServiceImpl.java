package com.example.learning.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.learning.entity.CourseLesson;
import com.example.learning.entity.LearningProgress;
import com.example.learning.entity.UserCourse;
import com.example.learning.mapper.CourseLessonMapper;
import com.example.learning.mapper.LearningProgressMapper;
import com.example.learning.mapper.UserCourseMapper;
import com.example.learning.service.LearningService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class LearningServiceImpl implements LearningService {

    @Autowired
    private UserCourseMapper userCourseMapper;
    
    @Autowired
    private LearningProgressMapper learningProgressMapper;
    
    @Autowired
    private CourseLessonMapper courseLessonMapper;

    @Override
    public UserCourse enroll(Long userId, Long courseId) {
        UserCourse existing = userCourseMapper.findByUserAndCourse(userId, courseId);
        if (existing != null) {
            return existing;
        }
        
        UserCourse userCourse = new UserCourse();
        userCourse.setUserId(userId);
        userCourse.setCourseId(courseId);
        userCourse.setProgress(0);
        userCourse.setStatus(1);
        userCourse.setEnrolledAt(LocalDateTime.now());
        userCourse.setCreatedAt(LocalDateTime.now());
        userCourse.setUpdatedAt(LocalDateTime.now());
        userCourseMapper.insert(userCourse);
        
        return userCourse;
    }

    @Override
    public LearningProgress updateProgress(Long userId, Long courseId, Long lessonId, Integer progress) {
        LearningProgress existing = learningProgressMapper.findByUserAndLesson(userId, lessonId);
        
        if (existing != null) {
            existing.setProgress(progress);
            existing.setLastLearningTime(LocalDateTime.now());
            existing.setUpdatedAt(LocalDateTime.now());
            learningProgressMapper.updateById(existing);
            updateCourseProgress(userId, courseId);
            return existing;
        }
        
        LearningProgress newProgress = new LearningProgress();
        newProgress.setUserId(userId);
        newProgress.setCourseId(courseId);
        newProgress.setLessonId(lessonId);
        newProgress.setProgress(progress);
        newProgress.setLastLearningTime(LocalDateTime.now());
        newProgress.setCreatedAt(LocalDateTime.now());
        newProgress.setUpdatedAt(LocalDateTime.now());
        learningProgressMapper.insert(newProgress);
        
        updateCourseProgress(userId, courseId);
        return newProgress;
    }

    private void updateCourseProgress(Long userId, Long courseId) {
        List<CourseLesson> lessons = courseLessonMapper.findByCourseId(courseId);
        List<LearningProgress> progresses = learningProgressMapper.findByUserAndCourse(userId, courseId);
        
        int totalLessons = lessons.size();
        int completedLessons = (int) progresses.stream().filter(p -> p.getProgress() >= 100).count();
        
        int progress = totalLessons > 0 ? (completedLessons * 100) / totalLessons : 0;
        
        UserCourse userCourse = userCourseMapper.findByUserAndCourse(userId, courseId);
        if (userCourse != null) {
            userCourse.setProgress(progress);
            if (progress >= 100 && userCourse.getCompletedAt() == null) {
                userCourse.setCompletedAt(LocalDateTime.now());
            }
            userCourse.setUpdatedAt(LocalDateTime.now());
            userCourseMapper.updateById(userCourse);
        }
    }

    @Override
    public UserCourse getUserCourse(Long userId, Long courseId) {
        return userCourseMapper.findByUserAndCourse(userId, courseId);
    }

    @Override
    public IPage<UserCourse> getUserCourses(Long userId, int page, int size) {
        return userCourseMapper.findByUserId(new Page<>(page, size), userId);
    }

    @Override
    public List<LearningProgress> getLearningProgress(Long userId, Long courseId) {
        return learningProgressMapper.findByUserAndCourse(userId, courseId);
    }

    @Override
    public List<CourseLesson> getCourseLessons(Long courseId) {
        return courseLessonMapper.findByCourseId(courseId);
    }

    @Override
    public Map<String, Object> getLearningStats(Long userId) {
        List<UserCourse> userCourses = userCourseMapper.selectList(null);
        long totalEnrolled = userCourses.size();
        long completed = userCourses.stream().filter(uc -> uc.getProgress() >= 100).count();
        long inProgress = userCourses.stream().filter(uc -> uc.getProgress() > 0 && uc.getProgress() < 100).count();
        
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalEnrolled", totalEnrolled);
        stats.put("completed", completed);
        stats.put("inProgress", inProgress);
        
        return stats;
    }
}