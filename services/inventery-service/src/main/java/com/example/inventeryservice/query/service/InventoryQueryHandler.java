package com.example.inventeryservice.query.service;


import com.example.inventeryservice.query.entities.Category;
import com.example.inventeryservice.query.entities.Product;
import com.example.inventeryservice.query.queries.*;
import com.example.inventeryservice.query.repo.CategoryRepository;
import com.example.inventeryservice.query.repo.ProductRepository;
import lombok.AllArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class InventoryQueryHandler {

    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    // ========== PRODUCT QUERIES ==========

    @QueryHandler
    public List<Product> on(GetAllProductsQuery query) {
        return productRepository.findAll();
    }

    @QueryHandler
    public Product on(GetProductByIdQuery query) {
        return productRepository.findById(query.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @QueryHandler
    public List<Product> on(GetProductsByCategoryQuery query) {
        return productRepository.findByCategoryId(query.getCategoryId());
    }

    // ========== CATEGORY QUERIES ==========

    @QueryHandler
    public List<Category> on(GetAllCategoriesQuery query) {
        return categoryRepository.findAll();
    }

    @QueryHandler
    public Category on(GetCategoryByIdQuery query) {
        return categoryRepository.findById(query.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
    }
}