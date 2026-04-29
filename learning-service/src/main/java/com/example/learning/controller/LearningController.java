package com.example.learning.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.learning.entity.CourseLesson;
import com.example.learning.entity.LearningProgress;
import com.example.learning.entity.UserCourse;
import com.example.learning.service.LearningService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/learning")
public class LearningController {

    @Autowired
    private LearningService learningService;

    @PostMapping("/enroll")
    public ResponseEntity<UserCourse> enroll(@RequestBody Map<String, Long> request) {
        Long userId = request.get("userId");
        Long courseId = request.get("courseId");
        return ResponseEntity.ok(learningService.enroll(userId, courseId));
    }

    @PostMapping("/progress")
    public ResponseEntity<LearningProgress> updateProgress(@RequestBody Map<String, Object> request) {
        Long userId = Long.parseLong(request.get("userId").toString());
        Long courseId = Long.parseLong(request.get("courseId").toString());
        Long lessonId = Long.parseLong(request.get("lessonId").toString());
        Integer progress = (Integer) request.get("progress");
        return ResponseEntity.ok(learningService.updateProgress(userId, courseId, lessonId, progress));
    }

    @GetMapping("/user/{userId}/courses")
    public ResponseEntity<IPage<UserCourse>> getUserCourses(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(learningService.getUserCourses(userId, page, size));
    }

    @GetMapping("/user/{userId}/course/{courseId}")
    public ResponseEntity<UserCourse> getUserCourse(@PathVariable Long userId, @PathVariable Long courseId) {
        return ResponseEntity.ok(learningService.getUserCourse(userId, courseId));
    }

    @GetMapping("/user/{userId}/course/{courseId}/progress")
    public ResponseEntity<List<LearningProgress>> getLearningProgress(@PathVariable Long userId, @PathVariable Long courseId) {
        return ResponseEntity.ok(learningService.getLearningProgress(userId, courseId));
    }

    @GetMapping("/course/{courseId}/lessons")
    public ResponseEntity<List<CourseLesson>> getCourseLessons(@PathVariable Long courseId) {
        return ResponseEntity.ok(learningService.getCourseLessons(courseId));
    }

    @GetMapping("/stats/{userId}")
    public ResponseEntity<Map<String, Object>> getLearningStats(@PathVariable Long userId) {
        return ResponseEntity.ok(learningService.getLearningStats(userId));
    }
}