package com.example.ecom.backend.repository.order;

import com.example.ecom.backend.entity.order.Order;
import com.example.ecom.backend.entity.order.OrderStatus;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findAllByUserIdOrderByIdDesc(Long userId);

    List<Order> findAllByUserIdAndStatusOrderByIdDesc(Long userId, OrderStatus status);

    Optional<Order> findByIdAndUserId(Long id, Long userId);

    /** Admin: lọc theo trạng thái / người dùng (tham số null = bỏ qua), kèm thông tin người đặt. */
    @Query("""
            select o from Order o join fetch o.user u
            where (:status is null or o.status = :status)
              and (:userId is null or u.id = :userId)
            order by o.id desc""")
    List<Order> searchForAdmin(@Param("status") OrderStatus status, @Param("userId") Long userId);

    @EntityGraph(attributePaths = "user")
    Optional<Order> findWithUserById(Long id);

    long countByStatus(OrderStatus status);

    @Query("select coalesce(sum(o.totalPrice), 0) from Order o where o.status = :status")
    BigDecimal sumTotalByStatus(@Param("status") OrderStatus status);

    @Query("""
            select coalesce(sum(o.totalPrice), 0) from Order o
            where o.status = com.example.ecom.backend.entity.order.OrderStatus.DELIVERED
              and o.deliveredAt >= :from and o.deliveredAt < :to""")
    BigDecimal sumRevenueBetween(@Param("from") LocalDateTime from, @Param("to") LocalDateTime to);

    long countByUserIdAndStatus(Long userId, OrderStatus status);

    @Query("select coalesce(sum(o.totalPrice), 0) from Order o where o.user.id = :userId and o.status = :status")
    BigDecimal sumTotalByUserAndStatus(@Param("userId") Long userId, @Param("status") OrderStatus status);
}
