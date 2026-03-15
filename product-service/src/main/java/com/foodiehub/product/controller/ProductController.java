package com.foodiehub.product.controller;

import com.foodiehub.product.entity.Product;
import com.foodiehub.product.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductRepository repository;

    public ProductController(ProductRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Product> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @PutMapping("/{id}/reduce-stock")
    public Map<String, Object> reduceStock(@PathVariable Long id, @RequestParam Integer quantity) {
        Product p = repository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
        if (p.getStock() < quantity) {
            throw new RuntimeException("Insufficient stock");
        }
        p.setStock(p.getStock() - quantity);
        repository.save(p);
        return Map.of("message", "Stock updated", "remainingStock", p.getStock());
    }
}
