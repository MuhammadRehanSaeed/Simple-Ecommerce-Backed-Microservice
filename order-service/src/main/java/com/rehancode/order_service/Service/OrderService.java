package com.rehancode.order_service.Service;

import com.rehancode.order_service.Entity.OrderEntity;
import com.rehancode.order_service.Entity.OrderItem;
import com.rehancode.order_service.DTO.OrderRequest;
import com.rehancode.order_service.DTO.OrderItemRequest;
import com.rehancode.order_service.DTO.UserDto;
import com.rehancode.order_service.DTO.ProductsDto;
import com.rehancode.order_service.Exceptions.ResourceNotFoundException;
import com.rehancode.order_service.Exceptions.ApiResponse;
import com.rehancode.order_service.Repository.OrderRepository;
import com.rehancode.order_service.Clients.UserClient;
import com.rehancode.order_service.Clients.ProductClient;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserClient userClient;
    private final ProductClient productClient;

    public OrderService(OrderRepository orderRepository, UserClient userClient, ProductClient productClient) {
        this.orderRepository = orderRepository;
        this.userClient = userClient;
        this.productClient = productClient;
    }

    // ✅ Place a new order
    public OrderEntity placeOrder(OrderRequest request) {

        // 1. Validate User
        ApiResponse<UserDto> userResponse = userClient.getUserById(request.getUserId());
        UserDto user = userResponse.getData();
        if (user == null) {
            throw new ResourceNotFoundException("User not found with id: " + request.getUserId());
        }

        double totalAmount = 0;
        List<OrderItem> orderItems = new ArrayList<>();

        // 2. Check inventory and prepare order items
        for (OrderItemRequest item : request.getItems()) {
            ApiResponse<ProductsDto> productResponse = productClient.getProductById(item.getProductId());
            ProductsDto product = productResponse.getData();

            if (product == null) {
                throw new ResourceNotFoundException("Product not found with id: " + item.getProductId());
            }

            if (product.getQuantity() < item.getQuantity()) {
                throw new RuntimeException(product.getName() + " is OUT OF STOCK");
            }

            OrderItem orderItem = new OrderItem();
            orderItem.setProductId(product.getId());
            orderItem.setProductName(product.getName());
            orderItem.setPrice(product.getPrice());
            orderItem.setQuantity(item.getQuantity());

            totalAmount += product.getPrice() * item.getQuantity();
            orderItems.add(orderItem);
        }

        // 3. Save order
        OrderEntity order = new OrderEntity();
        order.setUserId((long) user.getId());
        order.setTotal_amount(totalAmount);
        order.setOrder_status("CREATED");
        order.setOrderItems(orderItems);
        orderItems.forEach(i -> i.setOrder(order));

        OrderEntity savedOrder = orderRepository.save(order);

        // 4. Reduce stock via Product Service
        for (OrderItemRequest item : request.getItems()) {
            productClient.reduceStock(item.getProductId(), item.getQuantity());
        }

        return savedOrder;
    }

    // ✅ Get all orders
    public List<OrderEntity> getAllOrders() {
        return orderRepository.findAll();
    }

    // ✅ Get order by ID
    public OrderEntity getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }
}
