package com.example.ecom.backend.dto.product.response;

import com.example.ecom.backend.entity.product.Product;

import java.math.BigDecimal;

/** Dạng rút gọn cho trang chủ và tìm kiếm: id, tên, giá, ảnh. */
public record ProductSummaryResponse(Long id, String name, BigDecimal price, String image) {
    public static ProductSummaryResponse fromEntity(Product p) {
        return new ProductSummaryResponse(p.getId(), p.getName(), p.getPrice(), p.getImage());
    }
}
