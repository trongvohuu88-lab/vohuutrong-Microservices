package com.example.orderservice.service;

import com.example.orderservice.entity.OrderItem;
import com.example.orderservice.repository.OrderItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderItemService {

    private final OrderItemRepository orderItemRepository;

    public OrderItemService(OrderItemRepository orderItemRepository) {
        this.orderItemRepository = orderItemRepository;
    }

    // CREATE
    public OrderItem saveOrderItem(OrderItem orderItem) {
        return orderItemRepository.save(orderItem);
    }

    // READ ALL
    public List<OrderItem> getAllOrderItems() {
        return orderItemRepository.findAll();
    }

    // READ BY ID
    public OrderItem getOrderItemById(Long id) {
        return orderItemRepository.findById(id)
                .orElse(null);
    }

    // READ BY ORDER ID
    public List<OrderItem> getOrderItemsByOrderId(Long orderId) {
        return orderItemRepository.findByOrderId(orderId);
    }

    // UPDATE
    public OrderItem updateOrderItem(Long id, OrderItem orderItem) {
        OrderItem existingItem = orderItemRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("OrderItem not found"));

        existingItem.setQuantity(orderItem.getQuantity());
        existingItem.setPrice(orderItem.getPrice());

        return orderItemRepository.save(existingItem);
    }

    // DELETE
    public void deleteOrderItem(Long id) {
        orderItemRepository.deleteById(id);
    }
}