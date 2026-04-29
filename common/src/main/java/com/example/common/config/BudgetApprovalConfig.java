package com.example.common.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Data
@Configuration
@ConfigurationProperties(prefix = "budget.approval")
public class BudgetApprovalConfig {
    
    private Map<String, ApprovalRule> rules = new HashMap<>();
    
    private int defaultLevel = 1;
    
    private int highAmountThreshold = 10000;
    
    private int criticalAmountThreshold = 50000;
    
    @Data
    public static class ApprovalRule {
        private int level;
        private String description;
        private String approverRole;
    }
    
    public ApprovalRule getRule(String category) {
        return rules.getOrDefault(category, getDefaultRule());
    }
    
    private ApprovalRule getDefaultRule() {
        ApprovalRule rule = new ApprovalRule();
        rule.setLevel(defaultLevel);
        rule.setDescription("默认审批规则");
        rule.setApproverRole("manager");
        return rule;
    }
    
    public int determineApprovalLevel(double amount) {
        if (amount >= criticalAmountThreshold) {
            return 3;
        } else if (amount >= highAmountThreshold) {
            return 2;
        }
        return 1;
    }
}