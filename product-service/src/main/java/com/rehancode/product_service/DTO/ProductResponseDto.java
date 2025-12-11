package com.rehancode.product_service.DTO;

import lombok.Data;

@Data
public class ProductResponseDto {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private int quantity;
    private String category;
}
