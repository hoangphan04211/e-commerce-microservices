package com.rainbowforest.paymentservice.controller;

import com.rainbowforest.paymentservice.entity.Payment;
import com.rainbowforest.paymentservice.http.header.HeaderGenerator;
import com.rainbowforest.paymentservice.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;
    
    @Autowired
    private HeaderGenerator headerGenerator;

    @GetMapping
    public ResponseEntity<List<Payment>> getAllPayments(){
        List<Payment> payments =  paymentService.getAllPayments();
        return new ResponseEntity<List<Payment>>(
                payments,
                headerGenerator.getHeadersForSuccessGetMethod(),
                HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Payment> processPayment(@RequestBody Payment payment, HttpServletRequest request){
        Payment newPayment = paymentService.processPayment(payment);
        return new ResponseEntity<Payment>(
                newPayment,
                headerGenerator.getHeadersForSuccessPostMethod(request, newPayment.getId()),
                HttpStatus.CREATED);
    }
}
