package com.example.order.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.order.entity.Order;
import com.example.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<Order> create(@RequestBody Map<String, Long> request) {
        Long userId = request.get("userId");
        Long courseId = request.get("courseId");
        return ResponseEntity.ok(orderService.create(userId, courseId));
    }

    @PostMapping("/{id}/pay")
    public ResponseEntity<Order> pay(@PathVariable Long id, @RequestBody Map<String, Object> request) {
        String payNo = (String) request.get("payNo");
        Integer payType = (Integer) request.get("payType");
        return ResponseEntity.ok(orderService.pay(id, payNo, payType));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<Order> cancel(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.cancel(id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getById(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.findById(id));
    }

    @GetMapping("/order-no/{orderNo}")
    public ResponseEntity<Order> getByOrderNo(@PathVariable String orderNo) {
        return ResponseEntity.ok(orderService.findByOrderNo(orderNo));
    }

    @GetMapping
    public ResponseEntity<IPage<Order>> list(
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
        return ResponseEntity.ok(result);
    }
}