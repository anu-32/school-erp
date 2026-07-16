package com.erp.school_erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
	import com.erp.school_erp.entity.School;

	public interface SchoolRepository extends JpaRepository<School, Long> {

	}

