package com.example.inventeryservice.query.service;

import com.example.inventeryservice.commenApi.events.*;
import com.example.inventeryservice.query.entities.Category;
import com.example.inventeryservice.query.entities.Product;
import com.example.inventeryservice.query.repo.CategoryRepository;
import com.example.inventeryservice.query.repo.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@Slf4j
public class InventoryEventHandlerService {

    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    public InventoryEventHandlerService(ProductRepository productRepository,
                                        CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    // ========== PRODUCT EVENTS ==========

    @EventHandler
    public void on(ProductCreatedEvent event, EventMessage<ProductCreatedEvent> eventMessage) {
        log.info("**********************");
        log.info("ProductCreatedEvent received");

        Category category = categoryRepository.findById(event.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Product product = Product.builder()
                .id(event.getId())
                .name(event.getName())
                .price(event.getPrice())
                .quantity(event.getQuantity())
                //.status(event.getStatus())
                .category(category)
                .createdAt(eventMessage.getTimestamp())
                .build();

        productRepository.save(product);
        log.info("Product created: {}", product.getId());
    }

    @EventHandler
    public void on(ProductQuantityUpdatedEvent event) {
        log.info("**********************");
        log.info("ProductQuantityUpdatedEvent received");

        Product product = productRepository.findById(event.getId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setQuantity(event.getQuantity());
        productRepository.save(product);
        log.info("Product quantity updated: {}", product.getId());
    }

    @EventHandler
    public void on(ProductStatusUpdatedEvent event) {
        log.info("**********************");
        log.info("ProductStatusUpdatedEvent received");

        Product product = productRepository.findById(event.getId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

      //  product.setStatus(event.getStatus());
        productRepository.save(product);
        log.info("Product status updated: {}", product.getId());
    }

    // ========== CATEGORY EVENTS ==========

    @EventHandler
    public void on(CategoryCreatedEvent event, EventMessage<CategoryCreatedEvent> eventMessage) {
        log.info("**********************");
        log.info("CategoryCreatedEvent received");

        Category category = Category.builder()
                .id(event.getId())
                .name(event.getName())
                .description(event.getDescription())
                .createdAt(eventMessage.getTimestamp())
                .build();

        categoryRepository.save(category);
        log.info("Category created: {}", category.getId());
    }

    @EventHandler
    public void on(CategoryUpdatedEvent event) {
        log.info("**********************");
        log.info("CategoryUpdatedEvent received");

        Category category = categoryRepository.findById(event.getId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        category.setName(event.getName());
        category.setDescription(event.getDescription());
        categoryRepository.save(category);
        log.info("Category updated: {}", category.getId());
    }
}