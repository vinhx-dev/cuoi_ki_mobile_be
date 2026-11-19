package com.example.ecom.backend.repository.user;

import com.example.ecom.backend.entity.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Spring Data JPA tự sinh code triển khai lúc chạy:
 * save, findById, findAll, deleteById... có sẵn từ JpaRepository;
 * các hàm bên dưới được sinh SQL dựa theo tên hàm.
 * Email truyền vào phải được chuẩn hóa (trim + lowercase) ở service.
 */
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    long countByStatus(com.example.ecom.backend.entity.user.UserStatus status);

    long countByCreatedAtGreaterThanEqual(java.time.LocalDateTime from);

    /** Admin: tìm theo email/họ tên/SĐT, lọc trạng thái (null = bỏ qua). */
    @org.springframework.data.jpa.repository.Query("""
            select u from User u
            where (:status is null or u.status = :status)
              and (:keyword = '' or lower(u.email) like concat('%', :keyword, '%')
                   or lower(u.fullName) like concat('%', :keyword, '%')
                   or u.phone like concat('%', :keyword, '%'))
            order by u.id desc""")
    java.util.List<User> searchForAdmin(@org.springframework.data.repository.query.Param("keyword") String keyword,
                                        @org.springframework.data.repository.query.Param("status") com.example.ecom.backend.entity.user.UserStatus status);
}
