package com.example.notification.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.notification.entity.Notification;
import com.example.notification.entity.ReminderTask;
import com.example.notification.mapper.NotificationMapper;
import com.example.notification.mapper.ReminderTaskMapper;
import com.example.notification.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationServiceImpl implements NotificationService {

    @Autowired
    private NotificationMapper notificationMapper;
    
    @Autowired
    private ReminderTaskMapper reminderTaskMapper;

    @Override
    public Notification create(Long userId, Integer type, String title, String content, String link) {
        Notification notification = new Notification();
        notification.setUserId(userId);
        notification.setType(type);
        notification.setTitle(title);
        notification.setContent(content);
        notification.setLink(link);
        notification.setStatus(0);
        notification.setCreatedAt(LocalDateTime.now());
        notificationMapper.insert(notification);
        return notification;
    }

    @Override
    public void markAsRead(Long notificationId) {
        Notification notification = notificationMapper.selectById(notificationId);
        if (notification != null) {
            notification.setStatus(1);
            notification.setReadAt(LocalDateTime.now());
            notificationMapper.updateById(notification);
        }
    }

    @Override
    public void markAllAsRead(Long userId) {
        List<Notification> notifications = notificationMapper.findByUserId(new Page<>(), userId).getRecords();
        for (Notification notification : notifications) {
            if (notification.getStatus() == 0) {
                notification.setStatus(1);
                notification.setReadAt(LocalDateTime.now());
                notificationMapper.updateById(notification);
            }
        }
    }

    @Override
    public IPage<Notification> findByUserId(Long userId, int page, int size) {
        return notificationMapper.findByUserId(new Page<>(page, size), userId);
    }

    @Override
    public int countUnread(Long userId) {
        return notificationMapper.countUnread(userId);
    }

    @Override
    public ReminderTask createReminder(ReminderTask task) {
        task.setStatus(0);
        task.setCreatedAt(LocalDateTime.now());
        reminderTaskMapper.insert(task);
        return task;
    }

    @Override
    @Scheduled(fixedRate = 60000)
    public void executePendingReminders() {
        List<ReminderTask> tasks = reminderTaskMapper.findPendingTasks(LocalDateTime.now());
        for (ReminderTask task : tasks) {
            create(task.getUserId(), task.getTaskType(), buildTitle(task), buildContent(task), "");
            task.setStatus(1);
            task.setExecutedAt(LocalDateTime.now());
            reminderTaskMapper.updateById(task);
        }
    }

    private String buildTitle(ReminderTask task) {
        String[] titles = {"课程学习提醒", "作业提交预警", "审批待办", "课程更新通知", "答疑回复提醒", "订单支付提醒"};
        return titles[task.getTaskType()] != null ? titles[task.getTaskType()] : "系统提醒";
    }

    private String buildContent(ReminderTask task) {
        return "您有一项待办事项：" + task.getTargetName();
    }

    @Override
    public List<ReminderTask> findUserReminders(Long userId) {
        return reminderTaskMapper.findByUserId(userId);
    }

    @Override
    public void sendLearningReminder(Long userId, Long courseId, String courseName) {
        create(userId, 0, "课程学习提醒", "您有课程待学习：" + courseName, "/courses/" + courseId);
    }

    @Override
    public void sendHomeworkReminder(Long userId, Long homeworkId, String homeworkName) {
        create(userId, 1, "作业提交预警", "您有作业即将截止：" + homeworkName, "/homework/" + homeworkId);
    }

    @Override
    public void sendApprovalReminder(Long userId, String approvalType) {
        create(userId, 2, "审批待办", "您有审批待处理：" + approvalType, "/approvals");
    }

    @Override
    public void sendCourseUpdateReminder(Long userId, Long courseId, String courseName) {
        create(userId, 3, "课程更新通知", "课程已更新：" + courseName, "/courses/" + courseId);
    }

    @Override
    public void sendAnswerReminder(Long userId, Long questionId) {
        create(userId, 4, "答疑回复提醒", "您的问题已有新回复", "/qa/questions/" + questionId);
    }

    @Override
    public void sendPaymentReminder(Long userId, Long orderId) {
        create(userId, 5, "订单支付提醒", "您有订单待支付", "/orders/" + orderId);
    }
}