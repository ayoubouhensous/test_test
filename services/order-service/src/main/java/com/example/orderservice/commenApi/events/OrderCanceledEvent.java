package com.example.orderservice.commenApi.events;

import lombok.Getter;

public class OrderCanceledEvent extends BaseEvent<String> {
    @Getter private String reason;

    public OrderCanceledEvent(String id, String reason) {
        super(id);
        this.reason = reason;
    }
}