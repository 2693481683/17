package com.example.order.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.enums.CourseStatus;
import com.example.common.enums.OrderStatus;
import com.example.common.enums.ResultCode;
import com.example.common.exception.BusinessException;
import com.example.common.utils.CommonUtils;
import com.example.order.dto.OrderCreateRequest;
import com.example.order.dto.OrderPayRequest;
import com.example.order.entity.Order;
import com.example.order.feign.CourseFeignClient;
import com.example.order.mapper.OrderMapper;
import com.example.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;
    
    @Autowired
    private CourseFeignClient courseFeignClient;

    @Override
    public Order create(OrderCreateRequest request) {
        Map<String, Object> course = courseFeignClient.getCourseById(request.getCourseId());
        if (course == null) {
            throw new BusinessException(ResultCode.COURSE_NOT_FOUND);
        }
        
        Integer status = (Integer) course.get("status");
        if (status != CourseStatus.PUBLISHED.getCode()) {
            throw new BusinessException(ResultCode.COURSE_NOT_PUBLISHED);
        }
        
        BigDecimal price = (BigDecimal) course.get("price");
        
        Order order = new Order();
        order.setOrderNo(CommonUtils.generateOrderNo());
        order.setUserId(request.getUserId());
        order.setCourseId(request.getCourseId());
        order.setTotalAmount(price);
        order.setStatus(OrderStatus.PENDING.getCode());
        order.setCreatedAt(LocalDateTime.now());
        order.setUpdatedAt(LocalDateTime.now());
        orderMapper.insert(order);
        
        return order;
    }

    @Override
    public Order pay(Long orderId, OrderPayRequest request) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            throw new BusinessException(ResultCode.ORDER_NOT_FOUND);
        }
        if (order.getStatus() != OrderStatus.PENDING.getCode()) {
            throw new BusinessException(ResultCode.ORDER_STATUS_ERROR, "订单状态不正确，当前状态：" + OrderStatus.fromCode(order.getStatus()).getDescription());
        }
        
        order.setStatus(OrderStatus.PAID.getCode());
        order.setPayType(request.getPayType());
        order.setPayNo(request.getPayNo());
        order.setPayTime(LocalDateTime.now());
        order.setUpdatedAt(LocalDateTime.now());
        orderMapper.updateById(order);
        
        return order;
    }

    @Override
    public Order cancel(Long orderId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            throw new BusinessException(ResultCode.ORDER_NOT_FOUND);
        }
        if (order.getStatus() != OrderStatus.PENDING.getCode()) {
            throw new BusinessException(ResultCode.ORDER_STATUS_ERROR, "订单状态不正确，当前状态：" + OrderStatus.fromCode(order.getStatus()).getDescription());
        }
        
        order.setStatus(OrderStatus.CANCELLED.getCode());
        order.setUpdatedAt(LocalDateTime.now());
        orderMapper.updateById(order);
        
        return order;
    }

    @Override
    public Order findById(Long id) {
        Order order = orderMapper.selectById(id);
        if (order == null) {
            throw new BusinessException(ResultCode.ORDER_NOT_FOUND);
        }
        return order;
    }

    @Override
    public Order findByOrderNo(String orderNo) {
        Order order = orderMapper.findByOrderNo(orderNo);
        if (order == null) {
            throw new BusinessException(ResultCode.ORDER_NOT_FOUND);
        }
        return order;
    }

    @Override
    public IPage<Order> findByUserId(Long userId, int page, int size) {
        Page<Order> pageObj = new Page<>(page, size);
        pageObj.setDesc("created_at");
        return orderMapper.findByUserId(pageObj, userId);
    }

    @Override
    public IPage<Order> findByCourseId(Long courseId, int page, int size) {
        Page<Order> pageObj = new Page<>(page, size);
        pageObj.setDesc("created_at");
        return orderMapper.findByCourseId(pageObj, courseId);
    }
}