package com.foodiehub.order.controller;

import com.foodiehub.order.dto.CreateOrderRequest;
import com.foodiehub.order.entity.CustomerOrder;
import com.foodiehub.order.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public Map<String, Object> placeOrder(@RequestHeader("X-Auth-User") String username,
                                          @RequestBody CreateOrderRequest request) {
        return orderService.placeOrder(username, request);
    }

    @GetMapping("/my")
    public List<CustomerOrder> myOrders(@RequestHeader("X-Auth-User") String username) {
        return orderService.getOrdersByUser(username);
    }
}
