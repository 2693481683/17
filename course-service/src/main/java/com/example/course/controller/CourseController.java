package com.example.course.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.course.entity.Course;
import com.example.course.entity.CourseAudit;
import com.example.course.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @PostMapping
    public ResponseEntity<Course> create(@RequestBody Course course) {
        return ResponseEntity.ok(courseService.create(course));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> update(@PathVariable Long id, @RequestBody Course course) {
        course.setId(id);
        return ResponseEntity.ok(courseService.update(course));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        courseService.delete(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getById(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.findById(id));
    }

    @GetMapping
    public ResponseEntity<IPage<Course>> list(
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
        return ResponseEntity.ok(result);
    }

    @PostMapping("/{id}/audit")
    public ResponseEntity<CourseAudit> audit(
            @PathVariable Long id,
            @RequestBody Map<String, Object> auditRequest) {
        Long auditorId = Long.parseLong(auditRequest.get("auditorId").toString());
        Integer result = (Integer) auditRequest.get("result");
        String comment = (String) auditRequest.get("comment");
        return ResponseEntity.ok(courseService.audit(id, auditorId, result, comment));
    }

    @PostMapping("/{id}/offline")
    public ResponseEntity<Course> offline(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.offline(id));
    }
}