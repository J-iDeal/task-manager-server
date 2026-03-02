package com.jili.taskmanager.controller;

import com.jili.taskmanager.entity.Category;
import com.jili.taskmanager.service.CategoryService;
import com.jili.taskmanager.common.ResponseResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // 新增分类
    @PostMapping("/create")
    public ResponseResult<Category> createCategory(@RequestBody Category category) {
        Category c = categoryService.createCategory(category);
        return ResponseResult.success(c, "分类创建成功");
    }

    // 分类列表
    @GetMapping("/list")
    public ResponseResult<List<Category>> getAllCategories() {
        List<Category> list = categoryService.getAllCategories();
        return ResponseResult.success(list);
    }

    // 分类详情
    @GetMapping("/{id}")
    public ResponseResult<Category> getCategoryById(@PathVariable Long id) {
        Category c = categoryService.getCategoryById(id);
        if (c == null) {
            return ResponseResult.fail("分类不存在");
        }
        return ResponseResult.success(c);
    }

    // 修改分类
    @PostMapping("/update")
    public ResponseResult<Category> updateCategory(@RequestBody Category category) {
        Category c = categoryService.updateCategory(category);
        return ResponseResult.success(c, "分类修改成功");
    }

    // 删除分类（逻辑删除）
    @PostMapping("/delete/{id}")
    public ResponseResult<String> deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return ResponseResult.success(null, "删除成功");
    }
}