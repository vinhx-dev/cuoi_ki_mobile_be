package com.example.ecom.backend.service.recommendation;

import com.example.ecom.backend.dto.product.response.ProductSummaryResponse;

import java.util.List;
import java.util.Optional;

/** Gọi microservice gợi ý sản phẩm cho trang chủ. */
public interface RecommendationClient {

    /** Optional.empty() khi chưa cấu hình URL hoặc service lỗi, để bên gọi dùng dữ liệu dự phòng. */
    Optional<List<ProductSummaryResponse>> getHomeProducts(Long userId);
}
