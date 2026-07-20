package com.erp.school_erp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.erp.school_erp.entity.Timetable;

public interface TimetableRepository extends JpaRepository<Timetable, Long> {
	List<Timetable> findByClassRoomClassId(Long classId);
}