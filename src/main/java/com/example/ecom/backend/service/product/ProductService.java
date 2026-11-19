package com.example.ecom.backend.service.product;

import com.example.ecom.backend.dto.product.request.ProductRequest;
import com.example.ecom.backend.dto.product.response.ProductDetailResponse;
import com.example.ecom.backend.dto.product.response.ProductResponse;
import com.example.ecom.backend.dto.product.response.ProductSummaryResponse;

import java.util.List;

public interface ProductService {

    // Người dùng
    List<ProductSummaryResponse> getHome(Long userId);

    List<ProductSummaryResponse> search(String keyword, Long categoryId);

    ProductDetailResponse getDetail(Long id);

    // Admin
    List<ProductResponse> getAll();

    ProductResponse getById(Long id);

    ProductResponse create(ProductRequest request);

    ProductResponse update(Long id, ProductRequest request);

    void delete(Long id);
}
