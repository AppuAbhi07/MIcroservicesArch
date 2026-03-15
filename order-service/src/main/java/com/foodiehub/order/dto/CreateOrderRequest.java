package com.foodiehub.order.dto;

public record CreateOrderRequest(Long productId, Integer quantity, boolean paymentFail, int paymentDelayInSeconds) {
}
