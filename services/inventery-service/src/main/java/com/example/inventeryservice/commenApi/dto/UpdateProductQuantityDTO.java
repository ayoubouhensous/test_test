package com.example.inventeryservice.commenApi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class UpdateProductQuantityDTO {
    private String productId;
    private int quantity;
}