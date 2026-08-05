package com.erp.school_erp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.school_erp.entity.School;

public interface SchoolRepository extends JpaRepository<School, Long> {

    List<School> findByStatus(String status);

    boolean existsBySchoolName(String schoolName);

}