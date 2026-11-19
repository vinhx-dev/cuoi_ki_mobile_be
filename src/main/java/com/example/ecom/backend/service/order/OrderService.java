package com.example.ecom.backend.service.order;

import com.example.ecom.backend.dto.order.request.CheckoutCartRequest;
import com.example.ecom.backend.dto.order.request.CreateOrderRequest;
import com.example.ecom.backend.dto.admin.response.AdminOrderResponse;
import com.example.ecom.backend.dto.order.response.OrderResponse;
import com.example.ecom.backend.entity.order.OrderStatus;

import java.util.List;

public interface OrderService {

    // Người dùng
    OrderResponse create(Long userId, CreateOrderRequest request);

    List<OrderResponse> checkoutCart(Long userId, CheckoutCartRequest request);

    List<OrderResponse> getMyOrders(Long userId, OrderStatus status);

    OrderResponse getMyOrder(Long userId, Long orderId);

    OrderResponse cancel(Long userId, Long orderId);

    // Admin
    List<AdminOrderResponse> getAll(OrderStatus status, Long userId);

    AdminOrderResponse getById(Long orderId);

    AdminOrderResponse updateStatus(Long orderId, OrderStatus status);
}
