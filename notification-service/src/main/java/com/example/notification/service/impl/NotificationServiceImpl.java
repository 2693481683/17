package com.example.notification.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.config.NotificationConfig;
import com.example.common.enums.NotificationType;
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
    
    @Autowired
    private NotificationConfig notificationConfig;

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
        if (notification != null && notification.getStatus() == 0) {
            notification.setStatus(1);
            notification.setReadAt(LocalDateTime.now());
            notificationMapper.updateById(notification);
        }
    }

    @Override
    public void markAllAsRead(Long userId) {
        Page<Notification> page = new Page<>(1, 1000);
        List<Notification> notifications = notificationMapper.findByUserId(page, userId).getRecords();
        for (Notification notification : notifications) {
            if (notification.getStatus() == 0) {
                notification.setStatus(1);
                notification.setReadAt(LocalDateTime.now());
            }
        }
        if (!notifications.isEmpty()) {
            notificationMapper.updateBatchById(notifications);
        }
    }

    @Override
    public IPage<Notification> findByUserId(Long userId, int page, int size) {
        Page<Notification> pageObj = new Page<>(page, size);
        pageObj.setDesc("created_at");
        return notificationMapper.findByUserId(pageObj, userId);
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
    @Scheduled(fixedRateString = "${notification.reminder.interval-ms:60000}")
    public void executePendingReminders() {
        List<ReminderTask> tasks = reminderTaskMapper.findPendingTasks(LocalDateTime.now());
        for (ReminderTask task : tasks) {
            String title = notificationConfig.getTitle(task.getTaskType());
            String content = buildContent(task);
            create(task.getUserId(), task.getTaskType(), title, content, "");
            
            task.setStatus(1);
            task.setExecutedAt(LocalDateTime.now());
        }
        if (!tasks.isEmpty()) {
            reminderTaskMapper.updateBatchById(tasks);
        }
    }

    private String buildContent(ReminderTask task) {
        String template = notificationConfig.getTemplate(task.getTaskType());
        return template.replace("${targetName}", task.getTargetName());
    }

    @Override
    public List<ReminderTask> findUserReminders(Long userId) {
        return reminderTaskMapper.findByUserId(userId);
    }

    @Override
    public void sendLearningReminder(Long userId, Long courseId, String courseName) {
        String title = notificationConfig.getTitle(NotificationType.LEARNING_REMINDER.getCode());
        String content = String.format("您有课程待学习：%s", courseName);
        create(userId, NotificationType.LEARNING_REMINDER.getCode(), title, content, "/courses/" + courseId);
    }

    @Override
    public void sendHomeworkReminder(Long userId, Long homeworkId, String homeworkName) {
        String title = notificationConfig.getTitle(NotificationType.HOMEWORK_REMINDER.getCode());
        String content = String.format("您有作业即将截止：%s", homeworkName);
        create(userId, NotificationType.HOMEWORK_REMINDER.getCode(), title, content, "/homework/" + homeworkId);
    }

    @Override
    public void sendApprovalReminder(Long userId, String approvalType) {
        String title = notificationConfig.getTitle(NotificationType.APPROVAL_REMINDER.getCode());
        String content = String.format("您有审批待处理：%s", approvalType);
        create(userId, NotificationType.APPROVAL_REMINDER.getCode(), title, content, "/approvals");
    }

    @Override
    public void sendCourseUpdateReminder(Long userId, Long courseId, String courseName) {
        String title = notificationConfig.getTitle(NotificationType.COURSE_UPDATE.getCode());
        String content = String.format("课程已更新：%s", courseName);
        create(userId, NotificationType.COURSE_UPDATE.getCode(), title, content, "/courses/" + courseId);
    }

    @Override
    public void sendAnswerReminder(Long userId, Long questionId) {
        String title = notificationConfig.getTitle(NotificationType.ANSWER_REMINDER.getCode());
        String content = "您的问题已有新回复";
        create(userId, NotificationType.ANSWER_REMINDER.getCode(), title, content, "/qa/questions/" + questionId);
    }

    @Override
    public void sendPaymentReminder(Long userId, Long orderId) {
        String title = notificationConfig.getTitle(NotificationType.PAYMENT_REMINDER.getCode());
        String content = "您有订单待支付";
        create(userId, NotificationType.PAYMENT_REMINDER.getCode(), title, content, "/orders/" + orderId);
    }
}