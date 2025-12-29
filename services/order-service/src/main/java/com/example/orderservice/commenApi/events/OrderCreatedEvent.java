package com.example.orderservice.commenApi.events;

import com.example.orderservice.commenApi.enums.OrderStatus;
import lombok.Getter;
import java.util.List;
import lombok.Getter;

public class OrderCreatedEvent extends BaseEvent<String> {
    @Getter private String customerId;
    @Getter private String deliveryAddress;
    @Getter private List<OrderItemEvent> orderItems;
    @Getter private OrderStatus status;

    public OrderCreatedEvent(String id, String customerId, String deliveryAddress,
                             List<OrderItemEvent> orderItems, OrderStatus status) {
        super(id);
        this.customerId = customerId;
        this.deliveryAddress = deliveryAddress;
        this.orderItems = orderItems;
        this.status = status;
    }

    @Getter
    public static class OrderItemEvent {
        private String productId;
        private int quantity;
        private double unitPrice;
        private double discount;

        public OrderItemEvent(String productId, int quantity, double unitPrice, double discount) {
            this.productId = productId;
            this.quantity = quantity;
            this.unitPrice = unitPrice;
            this.discount = discount;
        }
    }
}