package com.erp.school_erp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.school_erp.entity.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Long>  {
	List<Teacher> findByTeacherName(String teacherName);
}