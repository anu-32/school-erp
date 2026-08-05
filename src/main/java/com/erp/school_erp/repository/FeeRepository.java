package com.erp.school_erp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.erp.school_erp.entity.Fee;

public interface FeeRepository extends JpaRepository<Fee, Long> {
    List<Fee> findByStudentStudentId(Long studentId);
    long countByPaymentStatus(String paymentStatus);
    
    List<Fee> findByPaymentStatus(String paymentStatus);
}
