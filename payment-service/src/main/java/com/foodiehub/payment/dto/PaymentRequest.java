package com.foodiehub.payment.dto; import java.math.BigDecimal; public record PaymentRequest(Long orderId, BigDecimal amount, boolean fail, int delayInSeconds) {}
