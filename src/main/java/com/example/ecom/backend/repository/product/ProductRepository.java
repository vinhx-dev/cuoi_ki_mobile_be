package com.example.ecom.backend.repository.product;

import com.example.ecom.backend.entity.product.Product;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findAllByOrderByIdDesc();

    /** Dự phòng cho trang chủ khi service gợi ý không phản hồi. */
    List<Product> findAllByOrderBySoldCountDescIdDesc();

    List<Product> findByNameContainingIgnoreCaseOrderByIdDesc(String keyword);

    List<Product> findByCategoryIdAndNameContainingIgnoreCaseOrderByIdDesc(Long categoryId, String keyword);

    /** Khóa dòng khi trừ/hoàn kho để tránh bán quá số lượng khi mua đồng thời. */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select p from Product p where p.id = :id")
    Optional<Product> findByIdForUpdate(@Param("id") Long id);

    List<Product> findByQuantityLessThanEqualOrderByQuantityAsc(int threshold);

    List<Product> findTop50ByOrderBySoldCountDescIdDesc();

    long countByQuantity(int quantity);

    long countByCategoryId(Long categoryId);

    @Modifying
    @Query("update Product p set p.category = null where p.category.id = :categoryId")
    int clearCategory(@Param("categoryId") Long categoryId);
}
