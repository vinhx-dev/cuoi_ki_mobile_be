package com.example.ecom.backend.service.admin;

import com.example.ecom.backend.dto.admin.response.CategoryStatResponse;
import com.example.ecom.backend.dto.admin.response.DashboardResponse;
import com.example.ecom.backend.dto.admin.response.TopProductResponse;

import java.util.List;

public interface AdminStatsService {
    DashboardResponse dashboard();
    List<TopProductResponse> topProducts(int limit);
    List<TopProductResponse> lowStock(int threshold);
    List<CategoryStatResponse> categories();
}
