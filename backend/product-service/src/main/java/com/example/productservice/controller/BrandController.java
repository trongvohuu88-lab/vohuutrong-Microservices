
package com.example.productservice.controller;

import com.example.productservice.entity.Brand;
import com.example.productservice.service.BrandService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/brands")
public class BrandController {

    private final BrandService service;

    public BrandController(BrandService service) {
        this.service = service;
    }

    // GET: Lấy tất cả Brand
    @GetMapping
    public ResponseEntity<List<Brand>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // GET: Tìm Brand theo ID
    @GetMapping("/{id}")
    public ResponseEntity<Brand> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // POST: Thêm Brand
    @PostMapping
    public ResponseEntity<Brand> create(@RequestBody Brand brand) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(brand));
    }

    // PUT: Cập nhật Brand
    @PutMapping("/{id}")
    public ResponseEntity<Brand> update(
            @PathVariable Long id,
            @RequestBody Brand brand) {
        return ResponseEntity.ok(service.update(id, brand));
    }

    // DELETE: Xóa Brand
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
