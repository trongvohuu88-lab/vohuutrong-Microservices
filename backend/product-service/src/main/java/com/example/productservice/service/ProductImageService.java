
package com.example.productservice.service;

import com.example.productservice.entity.ProductImage;
import com.example.productservice.repository.ProductImageRepository;
import com.example.productservice.repository.ProductRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductImageService {

    private final ProductImageRepository repository;
    private final ProductRepository productRepository;

    public ProductImageService(
            ProductImageRepository repository,
            ProductRepository productRepository) {
        this.repository = repository;
        this.productRepository = productRepository;
    }

    // Lấy danh sách ProductImage
    public List<ProductImage> getAll() {
        return repository.findAll();
    }

    // Tìm ProductImage theo ID
    public ProductImage getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Không tìm thấy hình ảnh có ID: " + id));
    }

    // Thêm ProductImage
    public ProductImage create(ProductImage image) {
        validateImage(image);
        image.setId(null);
        return repository.save(image);
    }

    // Cập nhật ProductImage
    public ProductImage update(Long id, ProductImage image) {
        ProductImage existing = getById(id);

        validateImage(image);

        existing.setImageUrl(image.getImageUrl());
        existing.setProduct(image.getProduct());

        return repository.save(existing);
    }

    // Kiểm tra dữ liệu hình ảnh
    private void validateImage(ProductImage image) {
        if (image.getImageUrl() == null ||
                image.getImageUrl().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Đường dẫn hình ảnh không được để trống");
        }

        if (image.getProduct() == null ||
                image.getProduct().getId() == null ||
                !productRepository.existsById(
                        image.getProduct().getId())) {
            throw new IllegalArgumentException(
                    "Sản phẩm không tồn tại");
        }
    }

    // Xóa ProductImage
    public void delete(Long id) {
        ProductImage image = getById(id);
        repository.delete(image);
    }
}
