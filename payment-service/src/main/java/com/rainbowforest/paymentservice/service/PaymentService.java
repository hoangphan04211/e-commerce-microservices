package com.rainbowforest.paymentservice.service;

import com.rainbowforest.paymentservice.entity.Payment;
import java.util.List;

public interface PaymentService {
    public List<Payment> getAllPayments();
    public List<Payment> getPaymentsByOrderId(Long orderId);
    public Payment processPayment(Payment payment);
}
