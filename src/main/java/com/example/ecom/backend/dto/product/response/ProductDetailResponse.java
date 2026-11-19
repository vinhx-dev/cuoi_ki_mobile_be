package com.example.ecom.backend.dto.product.response;

import com.example.ecom.backend.entity.category.Category;
import com.example.ecom.backend.entity.product.Product;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/** Chi tiết sản phẩm cho người dùng (không có forAI). */
public record ProductDetailResponse(
        Long id,
        String name,
        BigDecimal price,
        String description,
        Integer quantity,
        Integer soldCount,
        String image,
        List<String> size,
        Long categoryId,
        String categoryName,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static ProductDetailResponse fromEntity(Product p) {
        Category c = p.getCategory();
        return new ProductDetailResponse(
                p.getId(), p.getName(), p.getPrice(), p.getDescription(), p.getQuantity(), p.getSoldCount(),
                p.getImage(), p.getSize() == null ? List.of() : p.getSize(),
                c == null ? null : c.getId(), c == null ? null : c.getName(),
                p.getCreatedAt(), p.getUpdatedAt());
    }
}
