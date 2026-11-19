package com.example.ecom.backend.controller.admin;

import com.example.ecom.backend.dto.admin.request.UpdateUserStatusRequest;
import com.example.ecom.backend.dto.admin.response.*;
import com.example.ecom.backend.dto.common.ApiResponse;
import com.example.ecom.backend.dto.order.request.UpdateOrderStatusRequest;
import com.example.ecom.backend.dto.product.response.ProductResponse;
import com.example.ecom.backend.dto.user.response.UserResponse;
import com.example.ecom.backend.entity.order.OrderStatus;
import com.example.ecom.backend.entity.user.UserStatus;
import com.example.ecom.backend.security.CurrentUser;
import com.example.ecom.backend.service.admin.AdminStatsService;
import com.example.ecom.backend.service.admin.AdminUserService;
import com.example.ecom.backend.service.order.OrderService;
import com.example.ecom.backend.service.product.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Mọi API /admin/** cần ROLE_ADMIN. */
@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final ProductService productService;
    private final OrderService orderService;
    private final AdminStatsService statsService;
    private final AdminUserService adminUserService;

    // ---------- Thống kê ----------

    @GetMapping("/stats/dashboard")
    public ResponseEntity<ApiResponse<DashboardResponse>> dashboard() {
        return ResponseEntity.ok(ApiResponse.ok(statsService.dashboard()));
    }

    @GetMapping("/stats/top-products")
    public ResponseEntity<ApiResponse<List<TopProductResponse>>> topProducts(
            @RequestParam(defaultValue = "10") int limit) {
        return ResponseEntity.ok(ApiResponse.ok(statsService.topProducts(limit)));
    }

    @GetMapping("/stats/categories")
    public ResponseEntity<ApiResponse<List<CategoryStatResponse>>> categoryStats() {
        return ResponseEntity.ok(ApiResponse.ok(statsService.categories()));
    }

    // ---------- Sản phẩm ----------

    /** Danh sách sản phẩm đầy đủ (kể cả forAI). */
    @GetMapping("/products")
    public ResponseEntity<ApiResponse<List<ProductResponse>>> products() {
        return ResponseEntity.ok(ApiResponse.ok(productService.getAll()));
    }

    @GetMapping("/products/{id:\\d{1,18}}")
    public ResponseEntity<ApiResponse<ProductResponse>> product(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(productService.getById(id)));
    }

    /** Sản phẩm sắp hết hàng (số lượng <= threshold). */
    @GetMapping("/products/low-stock")
    public ResponseEntity<ApiResponse<List<TopProductResponse>>> lowStock(
            @RequestParam(defaultValue = "5") int threshold) {
        return ResponseEntity.ok(ApiResponse.ok(statsService.lowStock(threshold)));
    }

    // ---------- Đơn hàng ----------

    @GetMapping("/orders")
    public ResponseEntity<ApiResponse<List<AdminOrderResponse>>> orders(
            @RequestParam(required = false) OrderStatus status,
            @RequestParam(required = false) Long userId) {
        return ResponseEntity.ok(ApiResponse.ok(orderService.getAll(status, userId)));
    }

    @GetMapping("/orders/{id:\\d{1,18}}")
    public ResponseEntity<ApiResponse<AdminOrderResponse>> order(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(orderService.getById(id)));
    }

    /** PENDING -> SHIPPING -> DELIVERED; hủy được khi chưa giao. */
    @PatchMapping("/orders/{id:\\d{1,18}}/status")
    public ResponseEntity<ApiResponse<AdminOrderResponse>> updateOrderStatus(@PathVariable Long id,
                                                                           @Valid @RequestBody UpdateOrderStatusRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Cập nhật trạng thái đơn hàng thành công",
                orderService.updateStatus(id, request.status())));
    }

    // ---------- Người dùng ----------

    @GetMapping("/users")
    public ResponseEntity<ApiResponse<List<UserResponse>>> users(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) UserStatus status) {
        return ResponseEntity.ok(ApiResponse.ok(adminUserService.search(keyword, status)));
    }

    /** Thông tin + thống kê mua sắm của 1 người dùng. */
    @GetMapping("/users/{id:\\d{1,18}}")
    public ResponseEntity<ApiResponse<AdminUserDetailResponse>> user(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(adminUserService.getDetail(id)));
    }

    /** Khóa (BLOCKED) / mở khóa (ACTIVE) tài khoản. */
    @PatchMapping("/users/{id:\\d{1,18}}/status")
    public ResponseEntity<ApiResponse<UserResponse>> updateUserStatus(@AuthenticationPrincipal Jwt jwt,
                                                                    @PathVariable Long id,
                                                                    @Valid @RequestBody UpdateUserStatusRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Cập nhật trạng thái người dùng thành công",
                adminUserService.updateStatus(CurrentUser.id(jwt), id, request.status())));
    }
}
