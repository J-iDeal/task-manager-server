package com.jili.taskmanager.service;

import com.jili.taskmanager.entity.Category;
import com.jili.taskmanager.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    // 新增分类
    public Category createCategory(Category category) {
        category.setCreateTime(LocalDateTime.now());
        return categoryRepository.save(category);
    }

    // 分类列表，只查询未删除
    public List<Category> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .filter(c -> !c.getDeleted())
                .toList();
    }

    // 分类详情，只查询未删除
    public Category getCategoryById(Long id) {
        Category category = categoryRepository.findById(id).orElse(null);
        if (category == null || category.getDeleted()) {
            return null;
        }
        return category;
    }

    // 修改分类
    public Category updateCategory(Category category) {
        Category dbCategory = categoryRepository.findById(category.getId())
                .orElseThrow(() -> new RuntimeException("分类不存在"));

        dbCategory.setName(category.getName());
        dbCategory.setDescription(category.getDescription());

        return categoryRepository.save(dbCategory);
    }

    // 删除分类（真实删除）
    // public void deleteCategory(Long id) {
    //     categoryRepository.deleteById(id);
    // }
    // 删除分类（逻辑删除）
    public void deleteCategory(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("分类不存在"));
        category.setDeleted(true); // 标记为已删除
        categoryRepository.save(category);
    }
}