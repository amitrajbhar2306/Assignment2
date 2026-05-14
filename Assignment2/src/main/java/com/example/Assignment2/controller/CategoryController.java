package com.example.Assignment2.controller;

import com.example.Assignment2.entity.Category;
import com.example.Assignment2.service.CategoryService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService service;

    public CategoryController(CategoryService service) {
        this.service = service;
    }

//    @PostMapping
//    public Category addCategory(@RequestBody Category category) {
//        return service.addCategory(category);
//    }

    @PreAuthorize("hasAuthority('SUPER_ADMIN')")
    @PostMapping
    public Category addCategory(@RequestBody Category category) {

        return service.addCategory(category);
    }

    @GetMapping
    public List<Category> getCategories() {
        return service.getCategories();
    }
}