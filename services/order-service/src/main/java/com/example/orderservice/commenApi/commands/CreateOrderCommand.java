package com.example.orderservice.commenApi.commands;


import lombok.Getter;
import java.util.List;

public class CreateOrderCommand extends BaseCommand<String> {
    @Getter private String customerId;
    @Getter private String deliveryAddress;
    @Getter private List<OrderItemDTO> orderItems;

    public CreateOrderCommand(String id, String customerId, String deliveryAddress, List<OrderItemDTO> orderItems) {
        super(id);
        this.customerId = customerId;
        this.deliveryAddress = deliveryAddress;
        this.orderItems = orderItems;
    }

    @Getter
    public static class OrderItemDTO {
        private String productId;
        private int quantity;
        private double unitPrice;
        private double discount;

        public OrderItemDTO(String productId, int quantity, double unitPrice, double discount) {
            this.productId = productId;
            this.quantity = quantity;
            this.unitPrice = unitPrice;
            this.discount = discount;
        }
    }
}