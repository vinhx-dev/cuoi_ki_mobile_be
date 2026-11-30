package com.example.ecom.backend.controller.product;

import com.example.ecom.backend.dto.product.request.ProductRequest;
import com.example.ecom.backend.dto.product.response.ProductDetailResponse;
import com.example.ecom.backend.dto.product.response.ProductResponse;
import com.example.ecom.backend.dto.product.response.ProductSummaryResponse;
import com.example.ecom.backend.service.product.ProductService;
import com.example.ecom.backend.dto.common.ApiResponse;
import com.example.ecom.backend.exception.ApiException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** GET: người dùng đã đăng nhập; POST: ROLE_ADMIN (cấu hình ở SecurityConfig). */
@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<ProductSummaryResponse>>> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String categoryId) {
        return ResponseEntity.ok(ApiResponse.ok(productService.search(keyword, parseCategoryId(categoryId))));
    }

    private static Long parseCategoryId(String raw) {
        if (raw == null || raw.isBlank() || "null".equalsIgnoreCase(raw.trim())) {
            return null;
        }
        try {
            return Long.valueOf(raw.trim());
        } catch (NumberFormatException e) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Id danh mục không hợp lệ");
        }
    }

    @GetMapping("/details/{id:\\d{1,18}}")
    public ResponseEntity<ApiResponse<ProductDetailResponse>> detail(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(productService.getDetail(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponse>> create(@Valid @RequestBody ProductRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Thêm sản phẩm thành công", productService.create(request)));
    }

    @PostMapping("/{id:\\d{1,18}}/update")
    public ResponseEntity<ApiResponse<ProductResponse>> update(@PathVariable Long id,
                                                             @Valid @RequestBody ProductRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Cập nhật sản phẩm thành công", productService.update(id, request)));
    }

    @PostMapping("/{id:\\d{1,18}}/delete")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.ok(ApiResponse.ok("Xóa sản phẩm thành công", null));
    }
}
