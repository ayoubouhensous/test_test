package com.example.orderservice.query.queries;

import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetOrderByIdQuery {
    private String orderId;
}