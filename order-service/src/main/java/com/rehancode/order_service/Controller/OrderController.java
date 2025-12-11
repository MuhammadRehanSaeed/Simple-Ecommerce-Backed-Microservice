package com.rehancode.order_service.Controller;

import com.rehancode.order_service.DTO.OrderRequest;
import com.rehancode.order_service.Entity.OrderEntity;
import com.rehancode.order_service.Exceptions.ApiResponse;
import com.rehancode.order_service.Service.OrderService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // ✅ Place a new order
    @PostMapping
    public ResponseEntity<ApiResponse<OrderEntity>> placeOrder(@Valid @RequestBody OrderRequest request) {
        try {
            OrderEntity order = orderService.placeOrder(request);
            ApiResponse<OrderEntity> response = new ApiResponse<>(201, true, "Order placed successfully", order);
            return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
        } catch (RuntimeException ex) {
            ApiResponse<OrderEntity> errorResponse = new ApiResponse<>(400, false, ex.getMessage(), null);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }
    }

    // ✅ Get all orders
    @GetMapping
    public ResponseEntity<ApiResponse<List<OrderEntity>>> getAllOrders() {
        List<OrderEntity> orders = orderService.getAllOrders();
        ApiResponse<List<OrderEntity>> response = new ApiResponse<>(200, true, "Orders retrieved successfully", orders);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }

    // ✅ Get order by ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<OrderEntity>> getOrderById(@PathVariable Long id) {
        try {
            OrderEntity order = orderService.getOrderById(id);
            ApiResponse<OrderEntity> response = new ApiResponse<>(200, true, "Order retrieved successfully", order);
            return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
        } catch (RuntimeException ex) {
            ApiResponse<OrderEntity> errorResponse = new ApiResponse<>(404, false, ex.getMessage(), null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
        }
    }
}
