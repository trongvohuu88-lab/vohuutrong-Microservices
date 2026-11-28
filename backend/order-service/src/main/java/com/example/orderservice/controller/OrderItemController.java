package com.example.orderservice.controller;

import com.example.orderservice.entity.OrderItem;
import com.example.orderservice.service.OrderItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order-items")
public class OrderItemController {

    private final OrderItemService service;

    public OrderItemController(OrderItemService service) {
        this.service = service;
    }

    // GET: Lấy tất cả OrderItem
    @GetMapping
    public ResponseEntity<List<OrderItem>> getAll() {
        return ResponseEntity.ok(service.getAllOrderItems());
    }

    // GET: Tìm OrderItem theo ID
    @GetMapping("/{id}")
    public ResponseEntity<OrderItem> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getOrderItemById(id));
    }

    // POST: Thêm OrderItem
    @PostMapping
    public ResponseEntity<OrderItem> create(@RequestBody OrderItem orderItem) {
        return ResponseEntity.ok(service.saveOrderItem(orderItem));
    }

    // PUT: Cập nhật OrderItem
    @PutMapping("/{id}")
    public ResponseEntity<OrderItem> update(
            @PathVariable Long id,
            @RequestBody OrderItem orderItem) {
        return ResponseEntity.ok(service.updateOrderItem(id, orderItem));
    }

    // DELETE: Xóa OrderItem
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteOrderItem(id);
        return ResponseEntity.noContent().build();
    }
}