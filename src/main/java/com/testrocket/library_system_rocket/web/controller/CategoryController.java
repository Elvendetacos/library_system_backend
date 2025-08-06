package com.testrocket.library_system_rocket.web.controller;

import com.testrocket.library_system_rocket.service.ICategoryService;
import com.testrocket.library_system_rocket.web.dto.request.CategoryRequest;
import com.testrocket.library_system_rocket.web.dto.response.CategoryResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private ICategoryService categoryService;

    @PostMapping("/")
    public int createCategory(@RequestBody CategoryRequest categoryRequest) {
        return categoryService.create(categoryRequest);
    }

    @GetMapping("/{categoryId}")
    public CategoryResponse getCategoryById(@PathVariable Long categoryId) {
        return categoryService.getById(categoryId);
    }

    @GetMapping("/all")
    public List<CategoryResponse> getAllCategories() {
        return categoryService.getAll();
    }

    @DeleteMapping("/delete/{categoryId}")
    public void deleteCategory(@PathVariable Long categoryId) {
        categoryService.delete(categoryId);
    }

    @GetMapping("/exists/{categoryId}")
    public boolean categoryExists(@PathVariable Long categoryId) {
        return categoryService.existsById(categoryId);
    }
}