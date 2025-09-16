package com.pay.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pay.dao.PaymentDao;
import com.pay.dto.PaymentDTO;
import com.pay.entity.Payment;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentDao paymentRepository;

    public PaymentDTO createPayment(PaymentDTO dto) {
        Payment payment = new Payment(
                dto.transactionId,
                dto.orderId,
                dto.userId,
                dto.amount,
                dto.paymentMethod
        );
        return toDTO(paymentRepository.save(payment));
    }

    public PaymentDTO getPaymentById(Long id) {
        Optional<Payment> payment = paymentRepository.findById(id);
        return payment.map(this::toDTO).orElse(null);
    }

    public List<PaymentDTO> getAllPayments() {
        return paymentRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public PaymentDTO updatePayment(Long id, PaymentDTO dto) {
        return paymentRepository.findById(id)
                .map(payment -> {
                    payment.setAmount(dto.amount);
                    payment.setPaymentMethod(dto.paymentMethod);
                    return toDTO(paymentRepository.save(payment));
                })
                .orElse(null);
    }

    public boolean deletePayment(Long id) {
        if (paymentRepository.existsById(id)) {
            paymentRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private PaymentDTO toDTO(Payment payment) {
        PaymentDTO dto = new PaymentDTO();
        dto.id = payment.getId();
        dto.transactionId = payment.getTransactionId();
        dto.orderId = payment.getOrderId();
        dto.userId = payment.getUserId();
        dto.amount = payment.getAmount();
        dto.paymentMethod = payment.getPaymentMethod();
        dto.status = payment.getStatus();
        dto.gatewayTransactionId = payment.getGatewayTransactionId();
        dto.failureReason = payment.getFailureReason();
        dto.createdAt = payment.getCreatedAt();
        dto.processedAt = payment.getProcessedAt();
        return dto;
    }
}

