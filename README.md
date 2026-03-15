# FoodieHub Microservices with Spring Boot + H2

A complete teaching project for Spring Boot Microservices using one business flow: **login -> browse products -> place order -> payment -> notification**

## Modules
- config-server
- eureka-server
- api-gateway
- auth-service
- user-service
- product-service
- order-service
- payment-service
- notification-service

## Concepts covered
- Eureka Service Discovery
- Spring Cloud Config Server
- API Gateway
- JWT Authentication
- H2 Database per service
- OpenFeign
- Resilience4j Circuit Breaker + Fallback
- In-memory Rate Limiting at Gateway
- Zipkin tracing support
- Swagger / OpenAPI
- Actuator

## Default demo users
- abhi / abhi123
- admin / admin123

## Run order
1. Start Zipkin: `docker compose up -d`
2. Start `eureka-server`
3. Start `config-server`
4. Start `auth-service`
5. Start `user-service`
6. Start `product-service`
7. Start `payment-service`
8. Start `notification-service`
9. Start `order-service`
10. Start `api-gateway`

## Sample flow
### Login
POST `http://localhost:8080/auth/login`
```json
{
  "username": "abhi",
  "password": "abhi123"
}
```

### Fetch products
GET `http://localhost:8080/products` with `Authorization: Bearer <token>`

### Place order
POST `http://localhost:8080/orders`
```json
{
  "productId": 1,
  "quantity": 2,
  "paymentFail": false,
  "paymentDelayInSeconds": 0
}
```

### Fallback demo
```json
{
  "productId": 1,
  "quantity": 1,
  "paymentFail": true,
  "paymentDelayInSeconds": 0
}
```

### Timeout-like demo
```json
{
  "productId": 1,
  "quantity": 1,
  "paymentFail": false,
  "paymentDelayInSeconds": 5
}
```

## Notes
- Hystrix is deprecated, so this project implements Resilience4j.
- Gateway rate limiting uses Bucket4j in-memory to keep classroom setup simple.
- Every service uses H2 for local teaching demos.


## STS / Eclipse import note
You can import each folder like `config-server`, `eureka-server`, `api-gateway`, `auth-service`, `user-service`, `product-service`, `payment-service`, `notification-service`, and `order-service` as separate existing Maven projects in STS. Lombok has been removed completely, so no Lombok plugin is required.
