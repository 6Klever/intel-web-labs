package com.web.dev.service;

import com.web.dev.model.Product;
import com.web.dev.repository.ProductRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    @PostConstruct
    public void initData() {
        if (repository.findAll().isEmpty()) {
            create(new Product(null, "Laptop", 1200.0));
            create(new Product(null, "Phone", 800.0));
        }
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Optional<Product> findById(Long id) {
        return repository.findById(id);
    }

    public Product create(Product product) {
        return repository.save(product);
    }

    public Optional<Product> update(Long id, Product product) {
        int updated = repository.update(id, product);
        return updated > 0 ? repository.findById(id) : Optional.empty();
    }

    public boolean delete(Long id) {
        return repository.deleteById(id) > 0;
    }
}