package com.example.orderservice.commenApi.commands;

import com.example.orderservice.commenApi.enums.OrderStatus;
import com.example.orderservice.commenApi.events.BaseEvent;
import lombok.Getter;

public class OrderStatusUpdatedEvent extends BaseEvent<String> {
    @Getter
    private OrderStatus status;

    public OrderStatusUpdatedEvent(String id, OrderStatus status) {
        super(id);
        this.status = status;
    }
}