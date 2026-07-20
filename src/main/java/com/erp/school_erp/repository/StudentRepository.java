package com.erp.school_erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.erp.school_erp.entity.Student;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

	List<Student> findByStudentName(String studentName);
	List<Student> findByParentParentId(Long parentId);
}