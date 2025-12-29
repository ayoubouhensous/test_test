package com.example.orderservice.commands.aggregates;


import com.example.orderservice.commenApi.commands.CancelOrderCommand;
import com.example.orderservice.commenApi.commands.CreateOrderCommand;
import com.example.orderservice.commenApi.commands.UpdateOrderStatusCommand;
import com.example.orderservice.commenApi.enums.OrderStatus;
import com.example.orderservice.commenApi.events.OrderCanceledEvent;
import com.example.orderservice.commenApi.events.OrderCreatedEvent;
import com.example.orderservice.commenApi.events.OrderStatusUpdatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.util.List;
import java.util.stream.Collectors;

@Aggregate
public class OrderAggregate {

    @AggregateIdentifier
    private String orderId;
    private String customerId;
    private String deliveryAddress;
    private OrderStatus status;
    private List<OrderItem> orderItems;

    public OrderAggregate() {
        // Required by Axon
    }

    @CommandHandler
    public OrderAggregate(CreateOrderCommand command) {
        // Validation
        if (command.getOrderItems() == null || command.getOrderItems().isEmpty()) {
            throw new RuntimeException("Order must contain at least one item");
        }
        if (command.getCustomerId() == null || command.getCustomerId().isEmpty()) {
            throw new RuntimeException("Customer ID is required");
        }

        // Convert DTOs to Events
        List<OrderCreatedEvent.OrderItemEvent> eventItems = command.getOrderItems().stream()
                .map(item -> new OrderCreatedEvent.OrderItemEvent(
                        item.getProductId(),
                        item.getQuantity(),
                        item.getUnitPrice(),
                        item.getDiscount()
                ))
                .collect(Collectors.toList());

        // Apply event
        AggregateLifecycle.apply(new OrderCreatedEvent(
                command.getId(),
                command.getCustomerId(),
                command.getDeliveryAddress(),
                eventItems,
                OrderStatus.CREATED
        ));
    }

    @EventSourcingHandler
    public void on(OrderCreatedEvent event) {
        this.orderId = event.getId();
        this.customerId = event.getCustomerId();
        this.deliveryAddress = event.getDeliveryAddress();
        this.status = event.getStatus();
        this.orderItems = event.getOrderItems().stream()
                .map(item -> new OrderItem(
                        item.getProductId(),
                        item.getQuantity(),
                        item.getUnitPrice(),
                        item.getDiscount()
                ))
                .collect(Collectors.toList());
    }

    @CommandHandler
    public void handle(UpdateOrderStatusCommand command) {
        // Validation
        if (this.status == OrderStatus.CANCELED) {
            throw new RuntimeException("Cannot update status of a canceled order");
        }
        if (this.status == OrderStatus.DELIVERED) {
            throw new RuntimeException("Cannot update status of a delivered order");
        }

        // Apply event
        AggregateLifecycle.apply(new OrderStatusUpdatedEvent(
                command.getId(),
                command.getStatus()
        ));
    }

    @EventSourcingHandler
    public void on(OrderStatusUpdatedEvent event) {
        this.status = event.getStatus();
    }

    @CommandHandler
    public void handle(CancelOrderCommand command) {
        // Validation
        if (this.status == OrderStatus.CANCELED) {
            throw new RuntimeException("Order is already canceled");
        }
        if (this.status == OrderStatus.DELIVERED) {
            throw new RuntimeException("Cannot cancel a delivered order");
        }

        // Apply event
        AggregateLifecycle.apply(new OrderCanceledEvent(
                command.getId(),
                command.getReason()
        ));
    }

    @EventSourcingHandler
    public void on(OrderCanceledEvent event) {
        this.status = OrderStatus.CANCELED;
    }

    // Inner class for order items
    private static class OrderItem {
        private String productId;
        private int quantity;
        private double unitPrice;
        private double discount;

        public OrderItem(String productId, int quantity, double unitPrice, double discount) {
            this.productId = productId;
            this.quantity = quantity;
            this.unitPrice = unitPrice;
            this.discount = discount;
        }
    }
}