package com.example.orderservice.query.service;

import com.example.orderservice.query.entities.Order;
import com.example.orderservice.query.queries.GetAllOrdersQuery;
import com.example.orderservice.query.queries.GetOrderByIdQuery;
import com.example.orderservice.query.queries.GetOrdersByCustomerQuery;
import com.example.orderservice.query.repo.OrderRepository;
import lombok.AllArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class OrderQueryHandlerService {

    private OrderRepository orderRepository;

    @QueryHandler
    public List<Order> on(GetAllOrdersQuery query) {
        return orderRepository.findAll();
    }

    @QueryHandler
    public Optional<Order> on(GetOrderByIdQuery query) {
        return orderRepository.findById(query.getOrderId());
    }

    @QueryHandler
    public List<Order> on(GetOrdersByCustomerQuery query) {
        return orderRepository.findByCustomerId(query.getCustomerId());
    }
}