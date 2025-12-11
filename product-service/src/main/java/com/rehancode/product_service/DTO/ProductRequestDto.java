package com.rehancode.product_service.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductRequestDto {
    @NotBlank(message = "Product name is required")
    private String name;
    @NotBlank(message = "Product description is required")
    private String description;
    @NotNull(message = "Product price is required")
    private Double price;
    @NotNull(message = "Product quantity is required")
    private int quantity;
    @NotBlank(message = "Product category is required")
    private String category;

}
