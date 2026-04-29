package com.example.order.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.common.response.ApiResponse;
import com.example.order.dto.OrderCreateRequest;
import com.example.order.dto.OrderPayRequest;
import com.example.order.entity.Order;
import com.example.order.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<ApiResponse<Order>> create(@Valid @RequestBody OrderCreateRequest request) {
        return ResponseEntity.ok(ApiResponse.success(orderService.create(request)));
    }

    @PostMapping("/{id}/pay")
    public ResponseEntity<ApiResponse<Order>> pay(@PathVariable Long id, @Valid @RequestBody OrderPayRequest request) {
        return ResponseEntity.ok(ApiResponse.success(orderService.pay(id, request)));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<ApiResponse<Order>> cancel(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(orderService.cancel(id)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Order>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(orderService.findById(id)));
    }

    @GetMapping("/order-no/{orderNo}")
    public ResponseEntity<ApiResponse<Order>> getByOrderNo(@PathVariable String orderNo) {
        return ResponseEntity.ok(ApiResponse.success(orderService.findByOrderNo(orderNo)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<IPage<Order>>> list(
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long courseId,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        IPage<Order> result;
        if (userId != null) {
            result = orderService.findByUserId(userId, page, size);
        } else if (courseId != null) {
            result = orderService.findByCourseId(courseId, page, size);
        } else {
            result = new Page<>();
        }
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}