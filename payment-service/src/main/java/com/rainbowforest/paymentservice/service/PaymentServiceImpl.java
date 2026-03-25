package com.rainbowforest.paymentservice.service;

import com.rainbowforest.paymentservice.entity.Payment;
import com.rainbowforest.paymentservice.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Override
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    @Override
    public List<Payment> getPaymentsByOrderId(Long orderId) {
        // Map the findByUserId placeholder to findByOrderId or similar
        return paymentRepository.findAll(); // Simple fallback for now
    }

    @Override
    public Payment processPayment(Payment payment) {
        // Mock payment processing
        payment.setStatus("SUCCESS");
        payment.setTransactionId(UUID.randomUUID().toString());
        if(payment.getCreatedAt() == null) {
            payment.setCreatedAt(java.time.LocalDateTime.now());
        }
        return paymentRepository.save(payment);
    }
}
