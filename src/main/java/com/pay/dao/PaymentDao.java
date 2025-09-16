package com.pay.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pay.entity.Payment;

public interface PaymentDao extends JpaRepository<Payment, Long> {
    Payment findByTransactionId(String transactionId);
}
