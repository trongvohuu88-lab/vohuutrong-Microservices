
package com.example.productservice.service;

import com.example.productservice.entity.Category;
import com.example.productservice.repository.CategoryRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository repository;

    // Dependency Injection
    public CategoryService(CategoryRepository repository) {
        this.repository = repository;
    }

    // Lấy danh sách Category
    public List<Category> getAll() {
        return repository.findAll();
    }

    // Tìm Category theo ID
    public Category getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Không tìm thấy Category có ID: " + id));
    }

    // Thêm Category
    public Category create(Category category) {
        if (category.getName() == null ||
                category.getName().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Tên danh mục không được để trống");
        }

        category.setId(null);
        return repository.save(category);
    }

    // Cập nhật Category
    public Category update(Long id, Category category) {
        Category existing = getById(id);

        if (category.getName() == null ||
                category.getName().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Tên danh mục không được để trống");
        }

        existing.setName(category.getName());
        existing.setDescription(category.getDescription());

        return repository.save(existing);
    }

    // Xóa Category
    public void delete(Long id) {
        Category category = getById(id);
        repository.delete(category);
    }
}
