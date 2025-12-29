package com.example.orderservice.commenApi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateOrderDTO {
    private String customerId;
    private String deliveryAddress;
    private List<OrderItemDTO> orderItems;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class OrderItemDTO {
        private String productId;
        private int quantity;
        private double unitPrice;
        private double discount;
    }
}