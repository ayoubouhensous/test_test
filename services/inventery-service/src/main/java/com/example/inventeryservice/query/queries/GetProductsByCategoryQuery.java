package com.example.inventeryservice.query.queries;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class GetProductsByCategoryQuery {
    private String categoryId;
}