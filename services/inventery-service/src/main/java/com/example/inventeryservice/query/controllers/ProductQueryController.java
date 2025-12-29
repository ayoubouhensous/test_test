package com.example.inventeryservice.query.controllers;


import com.example.inventeryservice.query.entities.Product;
import com.example.inventeryservice.query.queries.GetAllProductsQuery;
import com.example.inventeryservice.query.queries.GetProductByIdQuery;
import com.example.inventeryservice.query.queries.GetProductsByCategoryQuery;
import lombok.AllArgsConstructor;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/products")
@AllArgsConstructor
public class ProductQueryController {

    private QueryGateway queryGateway;

    @GetMapping("/list")
    public CompletableFuture<List<Product>> getAllProducts() {
        return queryGateway.query(
                new GetAllProductsQuery(),
                ResponseTypes.multipleInstancesOf(Product.class)
        );
    }

    @GetMapping("/{productId}")
    public CompletableFuture<Product> getProductById(@PathVariable String productId) {
        return queryGateway.query(
                new GetProductByIdQuery(productId),
                ResponseTypes.instanceOf(Product.class)
        );
    }

    @GetMapping("/category/{categoryId}")
    public CompletableFuture<List<Product>> getProductsByCategory(@PathVariable String categoryId) {
        return queryGateway.query(
                new GetProductsByCategoryQuery(categoryId),
                ResponseTypes.multipleInstancesOf(Product.class)
        );
    }
}