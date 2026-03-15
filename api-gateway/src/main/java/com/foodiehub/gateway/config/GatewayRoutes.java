package com.foodiehub.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayRoutes {
    @Bean
    public RouteLocator customRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
            .route("auth-service", r -> r.path("/auth/**").uri("lb://auth-service"))
            .route("user-service", r -> r.path("/users/**").uri("lb://user-service"))
            .route("product-service", r -> r.path("/products/**").uri("lb://product-service"))
            .route("order-service", r -> r.path("/orders/**").filters(f -> f.circuitBreaker(c -> c.setName("orderCircuitBreaker").setFallbackUri("forward:/fallback/orders"))).uri("lb://order-service"))
            .route("payment-service", r -> r.path("/payments/**").uri("lb://payment-service"))
            .route("notification-service", r -> r.path("/notifications/**").uri("lb://notification-service"))
            .build();
    }
}
