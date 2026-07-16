package com.erp.school_erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.erp.school_erp.entity.Assignment;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {

}