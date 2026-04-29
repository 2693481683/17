package com.example.notification.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.notification.entity.Notification;
import com.example.notification.entity.ReminderTask;
import com.example.notification.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @GetMapping("/user/{userId}")
    public ResponseEntity<IPage<Notification>> getUserNotifications(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(notificationService.findByUserId(userId, page, size));
    }

    @GetMapping("/user/{userId}/unread-count")
    public ResponseEntity<Integer> getUnreadCount(@PathVariable Long userId) {
        return ResponseEntity.ok(notificationService.countUnread(userId));
    }

    @PutMapping("/{id}/read")
    public ResponseEntity<Void> markAsRead(@PathVariable Long id) {
        notificationService.markAsRead(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/user/{userId}/read-all")
    public ResponseEntity<Void> markAllAsRead(@PathVariable Long userId) {
        notificationService.markAllAsRead(userId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/reminder")
    public ResponseEntity<ReminderTask> createReminder(@RequestBody ReminderTask task) {
        return ResponseEntity.ok(notificationService.createReminder(task));
    }

    @GetMapping("/user/{userId}/reminders")
    public ResponseEntity<List<ReminderTask>> getUserReminders(@PathVariable Long userId) {
        return ResponseEntity.ok(notificationService.findUserReminders(userId));
    }

    @PostMapping("/learning-reminder")
    public ResponseEntity<Void> sendLearningReminder(@RequestBody Map<String, Object> request) {
        Long userId = Long.parseLong(request.get("userId").toString());
        Long courseId = Long.parseLong(request.get("courseId").toString());
        String courseName = (String) request.get("courseName");
        notificationService.sendLearningReminder(userId, courseId, courseName);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/homework-reminder")
    public ResponseEntity<Void> sendHomeworkReminder(@RequestBody Map<String, Object> request) {
        Long userId = Long.parseLong(request.get("userId").toString());
        Long homeworkId = Long.parseLong(request.get("homeworkId").toString());
        String homeworkName = (String) request.get("homeworkName");
        notificationService.sendHomeworkReminder(userId, homeworkId, homeworkName);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/approval-reminder")
    public ResponseEntity<Void> sendApprovalReminder(@RequestBody Map<String, Object> request) {
        Long userId = Long.parseLong(request.get("userId").toString());
        String approvalType = (String) request.get("approvalType");
        notificationService.sendApprovalReminder(userId, approvalType);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/course-update-reminder")
    public ResponseEntity<Void> sendCourseUpdateReminder(@RequestBody Map<String, Object> request) {
        Long userId = Long.parseLong(request.get("userId").toString());
        Long courseId = Long.parseLong(request.get("courseId").toString());
        String courseName = (String) request.get("courseName");
        notificationService.sendCourseUpdateReminder(userId, courseId, courseName);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/answer-reminder")
    public ResponseEntity<Void> sendAnswerReminder(@RequestBody Map<String, Object> request) {
        Long userId = Long.parseLong(request.get("userId").toString());
        Long questionId = Long.parseLong(request.get("questionId").toString());
        notificationService.sendAnswerReminder(userId, questionId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/payment-reminder")
    public ResponseEntity<Void> sendPaymentReminder(@RequestBody Map<String, Object> request) {
        Long userId = Long.parseLong(request.get("userId").toString());
        Long orderId = Long.parseLong(request.get("orderId").toString());
        notificationService.sendPaymentReminder(userId, orderId);
        return ResponseEntity.ok().build();
    }
}