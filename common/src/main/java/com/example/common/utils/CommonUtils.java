package com.example.common.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class CommonUtils {
    
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
    
    public static String generateOrderNo() {
        return "ORD" + LocalDateTime.now().format(DATE_FORMATTER) + 
               UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
    
    public static String generateReportNo() {
        return "RPT" + LocalDateTime.now().format(DATE_FORMATTER) + 
               UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    }
    
    public static String generateToken() {
        return UUID.randomUUID().toString().replace("-", "");
    }
    
    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
    
    public static boolean isNotEmpty(String str) {
        return !isEmpty(str);
    }
    
    public static boolean isNull(Object obj) {
        return obj == null;
    }
    
    public static boolean isNotNull(Object obj) {
        return !isNull(obj);
    }
    
    public static String truncate(String str, int maxLength) {
        if (str == null) {
            return null;
        }
        return str.length() > maxLength ? str.substring(0, maxLength) : str;
    }
}