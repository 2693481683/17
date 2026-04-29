package com.example.notification.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.notification.entity.ReminderTask;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface ReminderTaskMapper extends BaseMapper<ReminderTask> {
    List<ReminderTask> findPendingTasks(@Param("now") LocalDateTime now);
    List<ReminderTask> findByUserId(@Param("userId") Long userId);
}