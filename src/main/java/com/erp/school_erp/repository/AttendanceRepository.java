package com.erp.school_erp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.erp.school_erp.entity.Attendance;

public interface AttendanceRepository
        extends JpaRepository<Attendance, Long> {
	List<Attendance> findByStudentStudentId(Long studentId);
	long countByStatus(String status);
}