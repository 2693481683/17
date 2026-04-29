package com.example.common.enums;

import lombok.Getter;

@Getter
public enum BudgetType {
    
    YEARLY(1, "年度预算"),
    MONTHLY(2, "月度预算");
    
    private final int code;
    private final String description;
    
    BudgetType(int code, String description) {
        this.code = code;
        this.description = description;
    }
    
    public static BudgetType fromCode(int code) {
        for (BudgetType type : values()) {
            if (type.code == code) {
                return type;
            }
        }
        throw new IllegalArgumentException("未知预算类型码: " + code);
    }
}