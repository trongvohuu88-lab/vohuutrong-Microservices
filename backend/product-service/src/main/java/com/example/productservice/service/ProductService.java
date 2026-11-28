
package com.example.productservice.service;

import com.example.productservice.entity.Product;
import com.example.productservice.repository.ProductRepository;
import com.example.productservice.repository.CategoryRepository;
import com.example.productservice.repository.BrandRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;
    private final CategoryRepository categoryRepository;
    private final BrandRepository brandRepository;

    public ProductService(
            ProductRepository repository,
            CategoryRepository categoryRepository,
            BrandRepository brandRepository) {
        this.repository = repository;
        this.categoryRepository = categoryRepository;
        this.brandRepository = brandRepository;
    }

    // Lấy danh sách Product
    public List<Product> getAll() {
        return repository.findAll();
    }

    // Tìm Product theo ID
    public Product getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Không tìm thấy Product có ID: " + id));
    }

    // Thêm Product
    public Product create(Product product) {
        validateProduct(product);
        product.setId(null);
        return repository.save(product);
    }

    // Cập nhật Product
    public Product update(Long id, Product product) {
        Product existing = getById(id);

        validateProduct(product);

        existing.setName(product.getName());
        existing.setDescription(product.getDescription());
        existing.setPrice(product.getPrice());
        existing.setQuantity(product.getQuantity());
        existing.setCategory(product.getCategory());
        existing.setBrand(product.getBrand());

        return repository.save(existing);
    }

    // Kiểm tra dữ liệu Product
    private void validateProduct(Product product) {
        if (product.getName() == null ||
                product.getName().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Tên sản phẩm không được để trống");
        }

        if (product.getPrice() == null ||
                product.getPrice().signum() < 0) {
            throw new IllegalArgumentException(
                    "Giá sản phẩm không hợp lệ");
        }

        if (product.getQuantity() == null ||
                product.getQuantity() < 0) {
            throw new IllegalArgumentException(
                    "Số lượng sản phẩm không hợp lệ");
        }

        if (product.getCategory() == null ||
                product.getCategory().getId() == null ||
                !categoryRepository.existsById(
                        product.getCategory().getId())) {
            throw new IllegalArgumentException(
                    "Danh mục không tồn tại");
        }

        if (product.getBrand() == null ||
                product.getBrand().getId() == null ||
                !brandRepository.existsById(
                        product.getBrand().getId())) {
            throw new IllegalArgumentException(
                    "Thương hiệu không tồn tại");
        }
    }

    // Xóa Product
    public void delete(Long id) {
        Product product = getById(id);
        repository.delete(product);
    }
}
