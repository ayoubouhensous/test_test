package com.example.orderservice.commenApi.dto;

import com.example.orderservice.commenApi.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateOrderStatusDTO {
    private String orderId;
    private OrderStatus status;
}