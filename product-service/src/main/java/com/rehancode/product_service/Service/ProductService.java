package com.rehancode.product_service.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.rehancode.product_service.DTO.ProductRequestDto;
import com.rehancode.product_service.DTO.ProductResponseDto;
import com.rehancode.product_service.Entity.ProductEntity;
import com.rehancode.product_service.Exceptions.ApiResponse;
import com.rehancode.product_service.Exceptions.ResourceNotFoundException;
import com.rehancode.product_service.Repository.ProductRepository;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ProductResponseDto convertToDto(ProductEntity productEntity) {
        ProductResponseDto productResponseDto = new ProductResponseDto();
        productResponseDto.setId(productEntity.getId());
        productResponseDto.setName(productEntity.getName());
        productResponseDto.setDescription(productEntity.getDescription());
        productResponseDto.setPrice(productEntity.getPrice());
        productResponseDto.setQuantity(productEntity.getQuantity());
        productResponseDto.setCategory(productEntity.getCategory());
        return productResponseDto;
    }
    public ProductEntity convertToEntity(ProductRequestDto productRequestDto) {
        ProductEntity productEntity = new ProductEntity();
        productEntity.setName(productRequestDto.getName());
        productEntity.setDescription(productRequestDto.getDescription());
        productEntity.setPrice(productRequestDto.getPrice());
        productEntity.setQuantity(productRequestDto.getQuantity());
        productEntity.setCategory(productRequestDto.getCategory());
        return productEntity;
    }
   public ApiResponse<ProductResponseDto> createProduct(ProductRequestDto productRequestDto) {
        ProductEntity productEntity = convertToEntity(productRequestDto);
        productRepository.save(productEntity);
        ProductResponseDto productResponseDto = convertToDto(productEntity);
        return new ApiResponse<>(201, true, "Product created successfully", productResponseDto);
    }
    public ApiResponse<ProductResponseDto> getProductById(Long id) {
          ProductEntity productEntity = productRepository.findById(id)
                 .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
          ProductResponseDto productResponseDto = convertToDto(productEntity);
          return new ApiResponse<>(200, true, "Product retrieved successfully", productResponseDto);
     }
     public ApiResponse<List<ProductResponseDto>> getAllProducts() {
         List<ProductEntity> productEntities = productRepository.findAll();
         List<ProductResponseDto> productResponseDtos = productEntities.stream()
                 .map(this::convertToDto)
                 .collect(Collectors.toList());
         return new ApiResponse<>(200, true, "Products retrieved successfully", productResponseDtos);
     }

// Get products by category
public ApiResponse<List<ProductResponseDto>> getProductsByCategory(String category) {
    List<ProductResponseDto> dtos = productRepository.findByCategory(category)
            .stream().map(this::convertToDto).collect(Collectors.toList());

    if (dtos.isEmpty()) {
        return new ApiResponse<>(404, false, "No products found in category: " + category, null);
    }

    return new ApiResponse<>(200, true, "Products retrieved successfully", dtos);
}

// Get products by name (search)
public ApiResponse<List<ProductResponseDto>> getProductsByName(String name) {
    List<ProductResponseDto> dtos = productRepository.findByNameContainingIgnoreCase(name)
            .stream().map(this::convertToDto).collect(Collectors.toList());

    if (dtos.isEmpty()) {
        return new ApiResponse<>(404, false, "No products found with name: " + name, null);
    }

    return new ApiResponse<>(200, true, "Products retrieved successfully", dtos);
}
public ApiResponse<ProductResponseDto> reduceStock(Long productId, int quantity) {
    ProductEntity product = productRepository.findById(productId)
            .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + productId));

    if (product.getQuantity() < quantity) {
        throw new ResourceNotFoundException(product.getName() + " is out of stock");
    }

    product.setQuantity(product.getQuantity() - quantity);
    productRepository.save(product);

    ProductResponseDto dto = convertToDto(product);
    return new ApiResponse<>(200, true, "Stock reduced successfully", dto);
}



}
