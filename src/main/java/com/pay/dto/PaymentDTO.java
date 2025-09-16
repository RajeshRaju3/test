package com.pay.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.pay.entity.PaymentMethod;
import com.pay.entity.PaymentStatus;

public class PaymentDTO {
    public Long id;
    public String transactionId;
    public Long orderId;
    public Long userId;
    public BigDecimal amount;
    public PaymentMethod paymentMethod;
    public PaymentStatus status;
    public String gatewayTransactionId;
    public String failureReason;
    public LocalDateTime createdAt;
    public LocalDateTime processedAt;
}
