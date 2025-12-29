package com.example.orderservice.query.controllers;

import com.example.orderservice.query.entities.Order;
import com.example.orderservice.query.queries.GetAllOrdersQuery;
import com.example.orderservice.query.queries.GetOrderByIdQuery;
import com.example.orderservice.query.queries.GetOrdersByCustomerQuery;
import lombok.AllArgsConstructor;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/orders")
@AllArgsConstructor
public class OrderQueryController {
    private QueryGateway queryGateway;

    @GetMapping("/list")
    public CompletableFuture<List<Order>> getAllOrders() {
        return queryGateway.query(
                new GetAllOrdersQuery(),
                ResponseTypes.multipleInstancesOf(Order.class)
        );
    }

    @GetMapping("/{orderId}")
    public CompletableFuture<ResponseEntity<Order>> getOrderById(@PathVariable String orderId) {
        return queryGateway.query(
                new GetOrderByIdQuery(orderId),
                ResponseTypes.optionalInstanceOf(Order.class)
        ).thenApply(optionalOrder ->
                optionalOrder.map(ResponseEntity::ok)
                        .orElse(ResponseEntity.notFound().build())
        );
    }

    @GetMapping("/customer/{customerId}")
    public CompletableFuture<List<Order>> getOrdersByCustomer(@PathVariable String customerId) {
        return queryGateway.query(
                new GetOrdersByCustomerQuery(customerId),
                ResponseTypes.multipleInstancesOf(Order.class)
        );
    }
}
