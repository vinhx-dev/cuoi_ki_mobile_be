package com.example.ecom.backend.service.category;

import com.example.ecom.backend.dto.category.request.CategoryRequest;
import com.example.ecom.backend.dto.category.response.CategoryResponse;

import java.util.List;

public interface CategoryService {
    List<CategoryResponse> getAll();
    CategoryResponse getById(Long id);
    CategoryResponse create(CategoryRequest request);
    CategoryResponse update(Long id, CategoryRequest request);
    void delete(Long id);
}
