package com.rehancode.order_service.Clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.rehancode.order_service.DTO.ProductsDto;
import com.rehancode.order_service.Exceptions.ApiResponse;

// @FeignClient(name = "product-service")
// public interface ProductClient {
//         @GetMapping("/products/{id}")
//         public ProductsDto getProductById(@PathVariable Long id);
//     @PostMapping("/products/{id}/reduce-stock")
//    public void reduceStock(@PathVariable Long id, @RequestParam int quantity);

// }

@FeignClient(name = "product-service")
public interface ProductClient {

    @GetMapping("/products/{id}")
    ApiResponse<ProductsDto> getProductById(@PathVariable Long id);

    @PostMapping("/products/{id}/reduce-stock")
    void reduceStock(@PathVariable Long id, @RequestParam int quantity);
}
