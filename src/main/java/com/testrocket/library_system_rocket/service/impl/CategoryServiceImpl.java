package com.testrocket.library_system_rocket.service.impl;

import com.testrocket.library_system_rocket.persistance.model.Book;
import com.testrocket.library_system_rocket.persistance.model.Category;
import com.testrocket.library_system_rocket.persistance.repository.ICategoryRepository;
import com.testrocket.library_system_rocket.service.ICategoryService;
import com.testrocket.library_system_rocket.web.dto.request.CategoryRequest;
import com.testrocket.library_system_rocket.web.dto.response.CategoryResponse;
import com.testrocket.library_system_rocket.web.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements ICategoryService {
    @Autowired
    private ICategoryRepository categoryRepository;

    @Override
    public int create(CategoryRequest categoryRequest) {
        return categoryRepository.save(toCategory(categoryRequest));
    }

    @Override
    public CategoryResponse getById(Long categoryId) {
        Category category = categoryRepository.findById(categoryId);
        if (category == null) {
            throw ResourceNotFoundException.book(categoryId);
        }

        return toResponse(category);
    }

    @Override
    public List<CategoryResponse> getAll() {
        List<Category> categories = categoryRepository.findAll();
        return categories.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long categoryId) {
        Category category = categoryRepository.findById(categoryId);
        if (category == null) {
            throw ResourceNotFoundException.book(categoryId);
        }
        categoryRepository.deleteById(categoryId);
    }

    @Override
    public boolean existsById(Long categoryId) {
        return categoryRepository.existsById(categoryId);
    }

    private CategoryResponse toResponse(Category category){
        return CategoryResponse.builder()
                .categoryId(category.getCategoryId())
                .name(category.getName())
                .description(category.getDescription())
                .build();
    }

    private Category toCategory(CategoryRequest categoryRequest){
       Category category = new Category();
        category.setName(categoryRequest.getName());
        category.setDescription(categoryRequest.getDescription());
        return category;
    }
}
