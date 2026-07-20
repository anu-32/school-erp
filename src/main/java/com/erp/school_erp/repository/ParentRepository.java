package com.erp.school_erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.school_erp.entity.Parent;

public interface ParentRepository extends JpaRepository<Parent, Long> {

	Parent findByEmail(String email);
}