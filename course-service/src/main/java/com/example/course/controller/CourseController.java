package com.example.course.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.course.dto.CourseAuditRequest;
import com.example.course.dto.CourseCreateRequest;
import com.example.course.entity.Course;
import com.example.course.entity.CourseAudit;
import com.example.course.service.CourseService;
import com.example.common.response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @PostMapping
    public ResponseEntity<ApiResponse<Course>> create(@Valid @RequestBody CourseCreateRequest request) {
        return ResponseEntity.ok(ApiResponse.success(courseService.create(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> update(@PathVariable Long id, @RequestBody Course course) {
        course.setId(id);
        return ResponseEntity.ok(ApiResponse.success(courseService.update(course)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        courseService.delete(id);
        return ResponseEntity.ok(ApiResponse.success());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(courseService.findById(id)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<IPage<Course>>> list(
            @RequestParam(defaultValue = "0") Integer status,
            @RequestParam(defaultValue = "0") Long categoryId,
            @RequestParam(defaultValue = "0") Long teacherId,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        IPage<Course> result;
        if (categoryId != 0) {
            result = courseService.findByCategory(categoryId, page, size);
        } else if (teacherId != 0) {
            result = courseService.findByTeacher(teacherId, page, size);
        } else {
            result = courseService.findByStatus(status, page, size);
        }
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @PostMapping("/{id}/audit")
    public ResponseEntity<ApiResponse<CourseAudit>> audit(
            @PathVariable Long id,
            @Valid @RequestBody CourseAuditRequest request) {
        return ResponseEntity.ok(ApiResponse.success(courseService.audit(id, request)));
    }

    @PostMapping("/{id}/offline")
    public ResponseEntity<ApiResponse<Course>> offline(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(courseService.offline(id)));
    }
}