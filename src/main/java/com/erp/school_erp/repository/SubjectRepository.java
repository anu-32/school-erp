package com.erp.school_erp.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.school_erp.entity.Subject;

public interface SubjectRepository extends JpaRepository<Subject, Long>{
	List<Subject> findBySubjectName(String subjectName);
	List<Subject> findByTeacherTeacherId(Long teacherId);
	List<Subject> findByClassRoomClassId(Long classId);
}
