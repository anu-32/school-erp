package com.erp.school_erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.erp.school_erp.entity.Timetable;

public interface TimetableRepository extends JpaRepository<Timetable, Long> {

}