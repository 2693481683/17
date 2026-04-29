package com.example.common.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Data
@Configuration
@ConfigurationProperties(prefix = "notification")
public class NotificationConfig {
    
    private Map<Integer, String> titles = new HashMap<>();
    
    private Map<Integer, String> templates = new HashMap<>();
    
    private Reminder reminder = new Reminder();
    
    @Data
    public static class Reminder {
        private int learningReminderDays = 3;
        private int homeworkWarningHours = 24;
        private int approvalReminderHours = 12;
    }
    
    public String getTitle(Integer type) {
        return titles.getOrDefault(type, "系统通知");
    }
    
    public String getTemplate(Integer type) {
        return templates.getOrDefault(type, "您有新的通知");
    }
}