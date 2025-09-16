package com.pay.service;

import java.util.List;

import com.pay.dto.PaymentDTO;

public interface PaymentService {
	 public PaymentDTO createPayment(PaymentDTO dto);
	 public PaymentDTO getPaymentById(Long id);
	 public List<PaymentDTO> getAllPayments();
	 public PaymentDTO updatePayment(Long id, PaymentDTO dto);
	 public boolean deletePayment(Long id);
}
