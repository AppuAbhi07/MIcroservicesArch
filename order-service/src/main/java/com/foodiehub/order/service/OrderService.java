package com.foodiehub.order.service;

import com.foodiehub.order.client.NotificationClient;
import com.foodiehub.order.client.PaymentClient;
import com.foodiehub.order.client.ProductClient;
import com.foodiehub.order.dto.CreateOrderRequest;
import com.foodiehub.order.dto.PaymentRequest;
import com.foodiehub.order.dto.ProductResponse;
import com.foodiehub.order.entity.CustomerOrder;
import com.foodiehub.order.repository.CustomerOrderRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {
    private final CustomerOrderRepository repository;
    private final ProductClient productClient;
    private final PaymentClient paymentClient;
    private final NotificationClient notificationClient;

    public OrderService(CustomerOrderRepository repository, ProductClient productClient, PaymentClient paymentClient, NotificationClient notificationClient) {
        this.repository = repository;
        this.productClient = productClient;
        this.paymentClient = paymentClient;
        this.notificationClient = notificationClient;
    }

    @Transactional
    @CircuitBreaker(name = "paymentService", fallbackMethod = "paymentFallback")
    public Map<String, Object> placeOrder(String username, CreateOrderRequest request) {
        ProductResponse product = productClient.getProductById(request.productId());
        if (product.stock() < request.quantity()) {
            throw new RuntimeException("Not enough stock available");
        }

        BigDecimal totalAmount = product.price().multiply(BigDecimal.valueOf(request.quantity()));

        CustomerOrder order = new CustomerOrder();
        order.setUsername(username);
        order.setProductId(request.productId());
        order.setQuantity(request.quantity());
        order.setTotalAmount(totalAmount);
        order.setStatus("CREATED");
        CustomerOrder savedOrder = repository.save(order);

        productClient.reduceStock(request.productId(), request.quantity());
        Map<String, Object> paymentResponse = paymentClient.processPayment(
                new PaymentRequest(savedOrder.getId(), totalAmount, request.paymentFail(), request.paymentDelayInSeconds())
        );

        savedOrder.setStatus("CONFIRMED");
        repository.save(savedOrder);

        notificationClient.sendNotification(Map.of(
                "username", username,
                "message", "Your order " + savedOrder.getId() + " has been placed successfully"
        ));

        return Map.of(
                "orderId", savedOrder.getId(),
                "username", savedOrder.getUsername(),
                "productId", savedOrder.getProductId(),
                "quantity", savedOrder.getQuantity(),
                "totalAmount", savedOrder.getTotalAmount(),
                "payment", paymentResponse,
                "status", savedOrder.getStatus()
        );
    }

    public Map<String, Object> paymentFallback(String username, CreateOrderRequest request, Throwable throwable) {
        CustomerOrder order = new CustomerOrder();
        order.setUsername(username);
        order.setProductId(request.productId());
        order.setQuantity(request.quantity());
        order.setTotalAmount(BigDecimal.ZERO);
        order.setStatus("PAYMENT_PENDING");
        CustomerOrder saved = repository.save(order);

        return Map.of(
                "orderId", saved.getId(),
                "status", saved.getStatus(),
                "message", "Payment service is unavailable. Fallback executed.",
                "reason", throwable.getMessage()
        );
    }

    public List<CustomerOrder> getOrdersByUser(String username) {
        return repository.findByUsername(username);
    }
}
