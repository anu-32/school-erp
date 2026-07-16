package com.erp.school_erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.erp.school_erp.entity.Attendance;

public interface AttendanceRepository
        extends JpaRepository<Attendance, Long> {
}