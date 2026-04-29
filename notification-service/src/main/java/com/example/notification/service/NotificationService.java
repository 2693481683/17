package com.example.notification.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.notification.entity.Notification;
import com.example.notification.entity.ReminderTask;

import java.util.List;
import java.util.Map;

public interface NotificationService {
    Notification create(Long userId, Integer type, String title, String content, String link);
    void markAsRead(Long notificationId);
    void markAllAsRead(Long userId);
    IPage<Notification> findByUserId(Long userId, int page, int size);
    int countUnread(Long userId);
    ReminderTask createReminder(ReminderTask task);
    void executePendingReminders();
    List<ReminderTask> findUserReminders(Long userId);
    void sendLearningReminder(Long userId, Long courseId, String courseName);
    void sendHomeworkReminder(Long userId, Long homeworkId, String homeworkName);
    void sendApprovalReminder(Long userId, String approvalType);
    void sendCourseUpdateReminder(Long userId, Long courseId, String courseName);
    void sendAnswerReminder(Long userId, Long questionId);
    void sendPaymentReminder(Long userId, Long orderId);
}