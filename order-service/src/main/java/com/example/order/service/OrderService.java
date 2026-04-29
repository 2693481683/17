package com.example.order.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.order.entity.Order;

public interface OrderService {
    Order create(Long userId, Long courseId);
    Order pay(Long orderId, String payNo, Integer payType);
    Order cancel(Long orderId);
    Order findById(Long id);
    Order findByOrderNo(String orderNo);
    IPage<Order> findByUserId(Long userId, int page, int size);
    IPage<Order> findByCourseId(Long courseId, int page, int size);
}