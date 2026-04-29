package com.example.course.controller;

import com.example.course.entity.CourseCategory;
import com.example.course.service.CourseCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CourseCategoryController {

    @Autowired
    private CourseCategoryService categoryService;

    @PostMapping
    public ResponseEntity<CourseCategory> create(@RequestBody CourseCategory category) {
        return ResponseEntity.ok(categoryService.create(category));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseCategory> update(@PathVariable Long id, @RequestBody CourseCategory category) {
        category.setId(id);
        return ResponseEntity.ok(categoryService.update(category));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        categoryService.delete(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseCategory> getById(@PathVariable Long id) {
        return ResponseEntity.ok(categoryService.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<CourseCategory>> list(
            @RequestParam(required = false) Integer parentId) {
        List<CourseCategory> result;
        if (parentId != null) {
            result = categoryService.findByParentId(parentId);
        } else {
            result = categoryService.findAllActive();
        }
        return ResponseEntity.ok(result);
    }
}