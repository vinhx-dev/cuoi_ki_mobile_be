package com.example.ecom.backend.controller.product;

import com.example.ecom.backend.dto.product.request.ProductRequest;
import com.example.ecom.backend.dto.product.response.ProductDetailResponse;
import com.example.ecom.backend.dto.product.response.ProductResponse;
import com.example.ecom.backend.dto.product.response.ProductSummaryResponse;
import com.example.ecom.backend.service.product.ProductService;
import com.example.ecom.backend.dto.common.ApiResponse;
import com.example.ecom.backend.security.CurrentUser;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** GET: người dùng đã đăng nhập; POST/PUT/DELETE: ROLE_ADMIN (cấu hình ở SecurityConfig). */
@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    /** Trang chủ: danh sách gợi ý theo người dùng (không phân trang). */
    @GetMapping("/home")
    public ResponseEntity<ApiResponse<List<ProductSummaryResponse>>> home(@AuthenticationPrincipal Jwt jwt) {
        return ResponseEntity.ok(ApiResponse.ok(productService.getHome(CurrentUser.id(jwt))));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<ProductSummaryResponse>>> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Long categoryId) {
        return ResponseEntity.ok(ApiResponse.ok(productService.search(keyword, categoryId)));
    }

    @GetMapping("/{id:\\d{1,18}}")
    public ResponseEntity<ApiResponse<ProductDetailResponse>> detail(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(productService.getDetail(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponse>> create(@Valid @RequestBody ProductRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Thêm sản phẩm thành công", productService.create(request)));
    }

    @PutMapping("/{id:\\d{1,18}}")
    public ResponseEntity<ApiResponse<ProductResponse>> update(@PathVariable Long id,
                                                             @Valid @RequestBody ProductRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Cập nhật sản phẩm thành công", productService.update(id, request)));
    }

    @DeleteMapping("/{id:\\d{1,18}}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.ok(ApiResponse.ok("Xóa sản phẩm thành công", null));
    }
}
