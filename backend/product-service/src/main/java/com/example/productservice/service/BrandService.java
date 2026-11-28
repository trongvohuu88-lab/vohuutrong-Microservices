
package com.example.productservice.service;

import com.example.productservice.entity.Brand;
import com.example.productservice.repository.BrandRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BrandService {

    private final BrandRepository repository;

    public BrandService(BrandRepository repository) {
        this.repository = repository;
    }

    // Lấy danh sách Brand
    public List<Brand> getAll() {
        return repository.findAll();
    }

    // Tìm Brand theo ID
    public Brand getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Không tìm thấy Brand có ID: " + id));
    }

    // Thêm Brand
    public Brand create(Brand brand) {
        if (brand.getName() == null ||
                brand.getName().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Tên thương hiệu không được để trống");
        }

        brand.setId(null);
        return repository.save(brand);
    }

    // Cập nhật Brand
    public Brand update(Long id, Brand brand) {
        Brand existing = getById(id);

        if (brand.getName() == null ||
                brand.getName().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Tên thương hiệu không được để trống");
        }

        existing.setName(brand.getName());
        existing.setDescription(brand.getDescription());

        return repository.save(existing);
    }

    // Xóa Brand
    public void delete(Long id) {
        Brand brand = getById(id);
        repository.delete(brand);
    }
}
