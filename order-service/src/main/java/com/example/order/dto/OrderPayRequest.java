package com.example.order.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderPayRequest {
    
    @NotBlank(message = "支付单号不能为空")
    private String payNo;
    
    @NotNull(message = "支付类型不能为空")
    @Min(value = 1, message = "支付类型必须为1-3")
    @Max(value = 3, message = "支付类型必须为1-3")
    private Integer payType;
}