package com.foodiehub.payment.controller;

import com.foodiehub.payment.dto.PaymentRequest;
import com.foodiehub.payment.entity.Payment;
import com.foodiehub.payment.repository.PaymentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/payments")
public class PaymentController {
    private final PaymentRepository repository;

    public PaymentController(PaymentRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/process")
    public Map<String, Object> processPayment(@RequestBody PaymentRequest request) throws InterruptedException {
        if (request.delayInSeconds() > 0) {
            Thread.sleep(request.delayInSeconds() * 1000L);
        }
        if (request.fail()) {
            throw new RuntimeException("Payment service intentionally failed for resilience demo");
        }
        Payment p = new Payment();
        p.setOrderId(request.orderId());
        p.setAmount(request.amount());
        p.setStatus("SUCCESS");
        Payment saved = repository.save(p);
        return Map.of("paymentId", saved.getId(), "orderId", saved.getOrderId(), "status", saved.getStatus());
    }
}
