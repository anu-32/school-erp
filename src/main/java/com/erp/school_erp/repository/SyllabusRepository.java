package com.erp.school_erp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.school_erp.entity.Syllabus;

public interface SyllabusRepository extends JpaRepository<Syllabus,Long> {

	List<Syllabus> findByClassRoomClassId(Long classId);
}
