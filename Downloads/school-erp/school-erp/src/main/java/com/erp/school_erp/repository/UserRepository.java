package com.erp.school_erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.erp.school_erp.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	User findByUsername(String username);

}