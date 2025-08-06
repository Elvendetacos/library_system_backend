package com.testrocket.library_system_rocket.service;

import com.testrocket.library_system_rocket.web.dto.request.CategoryRequest;
import com.testrocket.library_system_rocket.web.dto.response.CategoryResponse;

import java.util.List;

public interface ICategoryService {
    int create(CategoryRequest categoryRequest);
    CategoryResponse getById(Long categoryId);
    List<CategoryResponse> getAll();
    void delete(Long categoryId);
    boolean existsById(Long categoryId);
}
