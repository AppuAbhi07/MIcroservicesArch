package com.foodiehub.order.client;

import com.foodiehub.order.dto.PaymentRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@FeignClient(name = "payment-service")
public interface PaymentClient {
	@PostMapping("/payments/process")
	Map<String, Object> processPayment(@RequestBody PaymentRequest request);
}
