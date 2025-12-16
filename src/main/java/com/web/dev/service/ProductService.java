package com.web.dev.service;

import com.web.dev.entity.Product;  // важливо: тепер з entity, а не model
import com.web.dev.repository.ProductRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repository;  // тепер JpaRepository

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    @PostConstruct
    public void initData() {
        if (repository.count() == 0) {  // count() — метод з JpaRepository
            Product p1 = new Product();
            p1.setName("Laptop");
            p1.setPrice(1200.0);
            create(p1);

            Product p2 = new Product();
            p2.setName("Phone");
            p2.setPrice(800.0);
            create(p2);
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
        if (repository.existsById(id)) {
            product.setId(id);
            return Optional.of(repository.save(product));
        }
        return Optional.empty();
    }

    public boolean delete(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}