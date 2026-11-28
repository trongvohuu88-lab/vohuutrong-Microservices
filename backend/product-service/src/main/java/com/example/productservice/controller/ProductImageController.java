package com.example.productservice.controller;

import com.example.productservice.entity.ProductImage;
import com.example.productservice.service.ProductImageService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product-images")

public class ProductImageController {

    private final ProductImageService service;

    public ProductImageController(ProductImageService service) {
        this.service = service;
    }

    // GET: Lấy tất cả ProductImage
    @GetMapping
    public ResponseEntity<List<ProductImage>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // GET: Tìm ProductImage theo ID
    @GetMapping("/{id}")
    public ResponseEntity<ProductImage> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // POST: Thêm ProductImage
    @PostMapping
    public ResponseEntity<ProductImage> create(@RequestBody ProductImage productImage) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(productImage));
    }

    // DELETE: Xóa ProductImage
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}