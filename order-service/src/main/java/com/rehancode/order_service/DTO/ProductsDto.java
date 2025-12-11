package com.rehancode.order_service.DTO;

import lombok.Data;

@Data
public class ProductsDto {
    private Long id;
    private String name;
    private Double price;
    private int quantity;

}