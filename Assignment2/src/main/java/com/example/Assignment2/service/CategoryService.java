package com.example.Assignment2.service;

import com.example.Assignment2.entity.Category;
import com.example.Assignment2.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository repository;

    public CategoryService(CategoryRepository repository) {
        this.repository = repository;
    }

    public Category addCategory(Category category) {
        return repository.save(category);
    }

    public List<Category> getCategories() {
        return repository.findAll();
    }
}
