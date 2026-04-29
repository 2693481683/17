package com.example.order.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.order.entity.Order;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface OrderMapper extends BaseMapper<Order> {
    IPage<Order> findByUserId(Page<Order> page, @Param("userId") Long userId);
    IPage<Order> findByCourseId(Page<Order> page, @Param("courseId") Long courseId);
    Order findByOrderNo(@Param("orderNo") String orderNo);
}