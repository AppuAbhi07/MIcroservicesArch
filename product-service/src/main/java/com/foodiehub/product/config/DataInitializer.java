package com.foodiehub.product.config;

import com.foodiehub.product.entity.Product;
import com.foodiehub.product.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {
    private final ProductRepository repository;

    public DataInitializer(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() == 0) {
            Product p1 = new Product();
            p1.setName("Veg Burger");
            p1.setPrice(new BigDecimal("120.00"));
            p1.setStock(50);
            p1.setCategory("FAST_FOOD");
            repository.save(p1);

            Product p2 = new Product();
            p2.setName("Pizza Margherita");
            p2.setPrice(new BigDecimal("250.00"));
            p2.setStock(30);
            p2.setCategory("PIZZA");
            repository.save(p2);

            Product p3 = new Product();
            p3.setName("Cold Coffee");
            p3.setPrice(new BigDecimal("90.00"));
            p3.setStock(40);
            p3.setCategory("BEVERAGE");
            repository.save(p3);
        }
    }
}
