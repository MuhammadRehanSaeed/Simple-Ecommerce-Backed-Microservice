package com.rehancode.product_service.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rehancode.product_service.DTO.ProductRequestDto;
import com.rehancode.product_service.DTO.ProductResponseDto;
import com.rehancode.product_service.Exceptions.ApiResponse;
import com.rehancode.product_service.Exceptions.ResourceNotFoundException;
import com.rehancode.product_service.Service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Create a new product
    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponseDto>> createProduct( @Valid @RequestBody ProductRequestDto requestDto) {
        ApiResponse<ProductResponseDto> response = productService.createProduct(requestDto);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }

    // Get product by ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponseDto>> getProductById(@PathVariable Long id) {
        ApiResponse<ProductResponseDto> response = productService.getProductById(id);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }

    // Get all products
    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductResponseDto>>> getAllProducts() {
        ApiResponse<List<ProductResponseDto>> response = productService.getAllProducts();
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }

    // Get products by category
    @GetMapping("/category/{category}")
    public ResponseEntity<ApiResponse<List<ProductResponseDto>>> getProductsByCategory(@PathVariable String category) {
        ApiResponse<List<ProductResponseDto>> response = productService.getProductsByCategory(category);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }

    // Get products by name (search)
    @GetMapping("/search/{name}")
    public ResponseEntity<ApiResponse<List<ProductResponseDto>>> getProductsByName(@PathVariable String name) {
        ApiResponse<List<ProductResponseDto>> response = productService.getProductsByName(name);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }
    @PostMapping("/{id}/reduce-stock")
public ResponseEntity<ApiResponse<ProductResponseDto>> reduceStock(
        @PathVariable Long id,
        @RequestParam int quantity) {

    try {
        ApiResponse<ProductResponseDto> response = productService.reduceStock(id, quantity);
        return ResponseEntity.ok(response); // 200 OK
    } catch (ResourceNotFoundException ex) {
        // If product not found or insufficient stock
        ApiResponse<ProductResponseDto> errorResponse =
                new ApiResponse<>(404, false, ex.getMessage(), null);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    } 
}

}
