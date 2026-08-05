package com.erp.school_erp.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erp.school_erp.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Exact search
    List<Student> findByStudentName(String studentName);

    // Search with pagination
    Page<Student> findByStudentNameContainingIgnoreCase(
            String studentName,
            Pageable pageable);

    // Get students by parent
    List<Student> findByParentParentId(Long parentId);
    
    List<Student> findByClassRoomClassId(Long classId);

}