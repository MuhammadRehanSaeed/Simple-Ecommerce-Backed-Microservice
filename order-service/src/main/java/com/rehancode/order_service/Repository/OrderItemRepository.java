package com.rehancode.order_service.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rehancode.order_service.Entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

}
