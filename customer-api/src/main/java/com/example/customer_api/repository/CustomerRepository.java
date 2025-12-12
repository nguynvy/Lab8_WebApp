package com.example.customer_api.repository;

import com.example.customer_api.entity.Customer;
import com.example.customer_api.entity.CustomerStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    
    // --- 1. CÁC HÀM CƠ BẢN (PART A) ---
    
    // Tìm theo Code
    Optional<Customer> findByCustomerCode(String customerCode);
    
    // Tìm theo Email
    Optional<Customer> findByEmail(String email);
    
    // Kiểm tra tồn tại
    boolean existsByCustomerCode(String customerCode);
    boolean existsByEmail(String email);
    
    
    // --- 2. CÁC HÀM NÂNG CAO (PART B - HOMEWORK) ---

    // Lọc theo trạng thái (Dùng Enum CustomerStatus cho chuẩn xác)
    List<Customer> findByStatus(CustomerStatus status);
    
    // Tìm kiếm chung (Search Keyword) - Tìm trong Tên, Email hoặc Code
    @Query("SELECT c FROM Customer c WHERE " +
           "LOWER(c.fullName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(c.email) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(c.customerCode) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Customer> searchCustomers(@Param("keyword") String keyword);

    // Tìm kiếm nâng cao đa tiêu chí (Exercise 5.3)
    // Nếu tham số nào null thì bỏ qua điều kiện đó
    @Query("SELECT c FROM Customer c WHERE " +
           "(:name IS NULL OR :name = '' OR LOWER(c.fullName) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
           "(:email IS NULL OR :email = '' OR LOWER(c.email) LIKE LOWER(CONCAT('%', :email, '%'))) AND " +
           "(:status IS NULL OR c.status = :status)")
    List<Customer> advancedSearch(@Param("name") String name, 
                                  @Param("email") String email, 
                                  @Param("status") CustomerStatus status);
}