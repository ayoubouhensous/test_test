package com.example.inventeryservice.commenApi.events;


import com.example.inventeryservice.commenApi.enums.ProductStatus;
import lombok.Getter;

public class ProductStatusUpdatedEvent extends BaseEvent<String> {
    @Getter
    private ProductStatus status;

    public ProductStatusUpdatedEvent(String id, ProductStatus status) {
        super(id);
        this.status = status;
    }
}