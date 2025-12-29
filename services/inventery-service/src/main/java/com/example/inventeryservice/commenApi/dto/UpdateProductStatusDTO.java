package com.example.inventeryservice.commenApi.dto;


import com.example.inventeryservice.commenApi.enums.ProductStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class UpdateProductStatusDTO {
    private String productId;
    private ProductStatus status;
}