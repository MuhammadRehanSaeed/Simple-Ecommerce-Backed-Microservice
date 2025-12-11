package com.rehancode.order_service.DTO;
import lombok.Data;

@Data
public class OrderItemRequest {
    private Long productId;
    private int quantity;
}
