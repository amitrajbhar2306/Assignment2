package com.example.Assignment2.controller;

import com.example.Assignment2.entity.Product;
import com.example.Assignment2.service.ProductService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

//    @PostMapping
//    public Product addProduct(@RequestBody Product product) {
//        return service.addProduct(product);
//    }

    @PreAuthorize("hasAnyRole('ADMIN','SUPER_ADMIN')")    @PostMapping
    public Product addProduct(@RequestBody Product product) {

        return service.addProduct(product);
    }

    @GetMapping
    public List<Product> getProducts() {
        return service.getProducts();
    }

    @GetMapping("/{id}")
    public Product getProduct(
            @PathVariable Long id
    ) {
        return service.getProduct(id);
    }
}
