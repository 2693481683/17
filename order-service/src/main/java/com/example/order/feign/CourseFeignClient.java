package com.example.order.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.math.BigDecimal;
import java.util.Map;

@FeignClient(name = "course-service")
public interface CourseFeignClient {
    @GetMapping("/courses/{id}")
    Map<String, Object> getCourseById(@PathVariable Long id);
    
    @GetMapping("/courses/{id}/price")
    BigDecimal getCoursePrice(@PathVariable Long id);
}