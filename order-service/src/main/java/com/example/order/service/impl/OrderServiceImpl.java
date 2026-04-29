package com.example.order.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.order.entity.Order;
import com.example.order.feign.CourseFeignClient;
import com.example.order.mapper.OrderMapper;
import com.example.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;
    
    @Autowired
    private CourseFeignClient courseFeignClient;

    @Override
    public Order create(Long userId, Long courseId) {
        Map<String, Object> course = courseFeignClient.getCourseById(courseId);
        if (course == null) {
            throw new RuntimeException("课程不存在");
        }
        
        Integer status = (Integer) course.get("status");
        if (status != 1) {
            throw new RuntimeException("课程未上架");
        }
        
        BigDecimal price = (BigDecimal) course.get("price");
        
        Order order = new Order();
        order.setOrderNo(generateOrderNo());
        order.setUserId(userId);
        order.setCourseId(courseId);
        order.setTotalAmount(price);
        order.setStatus(0);
        order.setCreatedAt(LocalDateTime.now());
        order.setUpdatedAt(LocalDateTime.now());
        orderMapper.insert(order);
        
        return order;
    }

    @Override
    public Order pay(Long orderId, String payNo, Integer payType) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        if (order.getStatus() != 0) {
            throw new RuntimeException("订单状态不正确");
        }
        
        order.setStatus(1);
        order.setPayType(payType);
        order.setPayNo(payNo);
        order.setPayTime(LocalDateTime.now());
        order.setUpdatedAt(LocalDateTime.now());
        orderMapper.updateById(order);
        
        return order;
    }

    @Override
    public Order cancel(Long orderId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        if (order.getStatus() != 0) {
            throw new RuntimeException("订单状态不正确");
        }
        
        order.setStatus(2);
        order.setUpdatedAt(LocalDateTime.now());
        orderMapper.updateById(order);
        
        return order;
    }

    @Override
    public Order findById(Long id) {
        return orderMapper.selectById(id);
    }

    @Override
    public Order findByOrderNo(String orderNo) {
        return orderMapper.findByOrderNo(orderNo);
    }

    @Override
    public IPage<Order> findByUserId(Long userId, int page, int size) {
        return orderMapper.findByUserId(new Page<>(page, size), userId);
    }

    @Override
    public IPage<Order> findByCourseId(Long courseId, int page, int size) {
        return orderMapper.findByCourseId(new Page<>(page, size), courseId);
    }

    private String generateOrderNo() {
        return "ORD" + System.currentTimeMillis() + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}