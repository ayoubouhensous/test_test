package com.example.inventeryservice.query.controllers;


import java.util.List;
import java.util.concurrent.CompletableFuture;

import com.example.inventeryservice.query.entities.Category;
import com.example.inventeryservice.query.queries.GetAllCategoriesQuery;
import com.example.inventeryservice.query.queries.GetCategoryByIdQuery;
import lombok.AllArgsConstructor;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/query/categories")
@AllArgsConstructor
public class CategoryQueryController {

    private QueryGateway queryGateway;

    @GetMapping("/list")
    public CompletableFuture<List<Category>> getAllCategories() {
        return queryGateway.query(
                new GetAllCategoriesQuery(),
                ResponseTypes.multipleInstancesOf(Category.class)
        );
    }

    @GetMapping("/{categoryId}")
    public CompletableFuture<Category> getCategoryById(@PathVariable String categoryId) {
        return queryGateway.query(
                new GetCategoryByIdQuery(categoryId),
                ResponseTypes.instanceOf(Category.class)
        );
    }
}