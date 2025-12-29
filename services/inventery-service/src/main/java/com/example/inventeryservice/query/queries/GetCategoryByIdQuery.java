package com.example.inventeryservice.query.queries;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class GetCategoryByIdQuery {
    private String categoryId;
}