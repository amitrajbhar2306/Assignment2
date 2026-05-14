package com.example.Assignment2.service;

import com.example.Assignment2.entity.Product;
import com.example.Assignment2.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(
            ProductRepository repository
    ) {
        this.repository = repository;
    }

    public Product addProduct(
            Product product
    ) {
        return repository.save(product);
    }

    public List<Product> getProducts() {
        return repository.findAll();
    }


    public Product getProduct(Long id) {
        return repository.findById(id)
                .orElseThrow();
    }
}
