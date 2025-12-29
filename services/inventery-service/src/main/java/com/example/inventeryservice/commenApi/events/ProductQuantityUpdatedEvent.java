package com.example.inventeryservice.commenApi.events;

import lombok.Getter;

public class ProductQuantityUpdatedEvent extends BaseEvent<String> {
    @Getter private int quantity;

    public ProductQuantityUpdatedEvent(String id, int quantity) {
        super(id);
        this.quantity = quantity;
    }
}