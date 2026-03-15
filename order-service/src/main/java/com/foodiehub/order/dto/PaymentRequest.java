package com.foodiehub.order.dto; import java.math.BigDecimal; public record PaymentRequest(Long orderId, BigDecimal amount, boolean fail, int delayInSeconds) {}
